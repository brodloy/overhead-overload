package com.overheadoverload;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.Perspective;
import net.runelite.api.Player;
import net.runelite.api.Point;
import net.runelite.api.coords.LocalPoint;
import net.runelite.client.ui.FontManager;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayPriority;
import net.runelite.client.ui.overlay.OverlayUtil;

public class OverheadOverloadOverlay extends Overlay
{
	/** The BREW cue lands this many ticks before the overload refresh. */
	private static final int BREW_OFFSET = 1;

	private final Client client;
	private final OverheadOverloadConfig config;
	private final OverheadOverloadPlugin plugin;

	@Inject
	private OverheadOverloadOverlay(Client client, OverheadOverloadConfig config, OverheadOverloadPlugin plugin)
	{
		this.client = client;
		this.config = config;
		this.plugin = plugin;
		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.UNDER_WIDGETS);
		setPriority(OverlayPriority.MED);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		final int ticksUntilRefresh = plugin.getTicksUntilRefresh();
		if (ticksUntilRefresh < 0)
		{
			return null;
		}

		final String text;
		final Color color;

		if (ticksUntilRefresh == BREW_OFFSET)
		{
			// The brew cue tick: one tick before the overload refresh.
			text = config.brewText();
			color = config.brewColor();
		}
		else
		{
			final int number = ticksUntilRefresh - BREW_OFFSET;
			if (!config.showCountdownNumbers() || number < 1 || number > config.countdownLength())
			{
				return null;
			}
			text = String.valueOf(number);
			color = config.countdownColor();
		}

		final Player local = client.getLocalPlayer();
		if (local == null)
		{
			return null;
		}

		final LocalPoint localLocation = local.getLocalLocation();
		if (localLocation == null)
		{
			return null;
		}

		final int height = local.getLogicalHeight() + config.heightOffset();
		final Point anchor = Perspective.localToCanvas(client, localLocation, client.getPlane(), height);
		if (anchor == null)
		{
			return null;
		}

		final int style = config.boldFont() ? Font.BOLD : Font.PLAIN;
		graphics.setFont(new Font(FontManager.getRunescapeFont().getName(), style, config.fontSize()));

		// Centre the text horizontally over the player.
		final FontMetrics metrics = graphics.getFontMetrics();
		final Point textLocation = new Point(anchor.getX() - metrics.stringWidth(text) / 2, anchor.getY());
		OverlayUtil.renderTextLocation(graphics, textLocation, text, color);

		return null;
	}
}
