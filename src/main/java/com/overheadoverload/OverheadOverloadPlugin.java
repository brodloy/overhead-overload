package com.overheadoverload;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.VarbitChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@Slf4j
@PluginDescriptor(
	name = "Overhead Overload",
	description = "Counts down the ticks to your Chambers of Xeric overload refresh and shows a BREW cue above your head.",
	tags = {"cox", "chambers", "xeric", "overload", "brew", "raid", "raids", "tick", "overhead"}
)
public class OverheadOverloadPlugin extends Plugin
{
	/**
	 * Varbit 5418 = COX_OVERLOAD_REFRESHES_REMAINING.
	 * Set to 20 when the Chambers of Xeric overload is drunk and decremented by 1 every
	 * {@link #TICKS_PER_REFRESH} ticks, exactly on the tick that your stats are restored.
	 */
	static final int COX_OVERLOAD_VARBIT = 5418;

	/** The overload re-boosts (and the varbit decrements) every 25 ticks = 15 seconds. */
	static final int TICKS_PER_REFRESH = 25;

	@Inject
	private Client client;

	@Inject
	private OverheadOverloadConfig config;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private OverheadOverloadOverlay overlay;

	/** True while a CoX overload is active. */
	private boolean active;

	/** Last seen value of the overload varbit, used to detect refresh ticks. */
	private int prevCycles;

	/** Ticks elapsed since the last refresh tick (0 on the refresh tick itself). */
	private int ticksSinceRefresh;

	/** Set on the refresh tick so the following GameTick doesn't count it twice. */
	private boolean justRefreshed;

	@Override
	protected void startUp()
	{
		reset();
		overlayManager.add(overlay);
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
		reset();
	}

	@Provides
	OverheadOverloadConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(OverheadOverloadConfig.class);
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		final GameState state = event.getGameState();
		if (state == GameState.LOGGING_IN || state == GameState.HOPPING || state == GameState.LOGIN_SCREEN)
		{
			reset();
		}
	}

	@Subscribe
	public void onVarbitChanged(VarbitChanged event)
	{
		final int val = client.getVarbitValue(COX_OVERLOAD_VARBIT);
		if (val == prevCycles)
		{
			return;
		}

		prevCycles = val;

		if (val > 0)
		{
			// The varbit changed to a positive value: either the overload was just drunk
			// (0 -> 20) or it ticked down by one (a stat refresh). Both happen on the tick
			// the boost is (re)applied, so re-sync the cycle to it.
			active = true;
			ticksSinceRefresh = 0;
			justRefreshed = true;
		}
		else
		{
			// Overload expired or we left the raid.
			active = false;
			justRefreshed = false;
		}
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		if (!active)
		{
			return;
		}

		if (justRefreshed)
		{
			// This is the refresh tick; the varbit change already zeroed the counter.
			justRefreshed = false;
		}
		else
		{
			ticksSinceRefresh++;
		}
	}

	private void reset()
	{
		active = false;
		prevCycles = 0;
		ticksSinceRefresh = 0;
		justRefreshed = false;
	}

	boolean isActive()
	{
		return active;
	}

	/**
	 * Number of ticks until the next overload refresh, where 0 means the refresh is happening
	 * on this tick. Returns -1 when no overload is active.
	 */
	int getTicksUntilRefresh()
	{
		if (!active)
		{
			return -1;
		}

		final int into = ticksSinceRefresh % TICKS_PER_REFRESH;
		return (TICKS_PER_REFRESH - into) % TICKS_PER_REFRESH;
	}
}
