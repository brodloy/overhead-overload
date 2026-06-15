package com.overheadoverload;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;

@ConfigGroup(OverheadOverloadConfig.GROUP)
public interface OverheadOverloadConfig extends Config
{
	String GROUP = "overheadoverload";

	@ConfigSection(
		name = "Countdown",
		description = "When and how long the countdown to the brew cue is shown.",
		position = 0
	)
	String countdownSection = "countdownSection";

	@ConfigSection(
		name = "Appearance",
		description = "Colours, font size and positioning of the overhead text.",
		position = 1
	)
	String appearanceSection = "appearanceSection";

	@Range(min = 3, max = 24)
	@ConfigItem(
		keyName = "countdownLength",
		name = "Countdown length",
		description = "How many numbers to show before BREW. E.g. 3 shows '3 2 1 BREW', 5 shows '5 4 3 2 1 BREW'.",
		position = 0,
		section = countdownSection
	)
	default int countdownLength()
	{
		return 3;
	}

	@ConfigItem(
		keyName = "showCountdownNumbers",
		name = "Show countdown numbers",
		description = "Show the ticking numbers leading up to BREW. Turn off to only show the BREW cue.",
		position = 2,
		section = countdownSection
	)
	default boolean showCountdownNumbers()
	{
		return true;
	}

	@ConfigItem(
		keyName = "brewText",
		name = "Brew text",
		description = "The text shown on the brew cue tick.",
		position = 3,
		section = countdownSection
	)
	default String brewText()
	{
		return "BREW";
	}

	@Alpha
	@ConfigItem(
		keyName = "countdownColor",
		name = "Countdown colour",
		description = "Colour of the ticking countdown numbers.",
		position = 0,
		section = appearanceSection
	)
	default Color countdownColor()
	{
		return Color.WHITE;
	}

	@Alpha
	@ConfigItem(
		keyName = "brewColor",
		name = "Brew colour",
		description = "Colour of the BREW cue text.",
		position = 1,
		section = appearanceSection
	)
	default Color brewColor()
	{
		return Color.GREEN;
	}

	@Range(min = 8, max = 60)
	@ConfigItem(
		keyName = "fontSize",
		name = "Font size",
		description = "Size of the overhead text.",
		position = 2,
		section = appearanceSection
	)
	default int fontSize()
	{
		return 16;
	}

	@ConfigItem(
		keyName = "boldFont",
		name = "Bold text",
		description = "Render the overhead text in bold.",
		position = 3,
		section = appearanceSection
	)
	default boolean boldFont()
	{
		return true;
	}

	@Range(min = -100, max = 200)
	@ConfigItem(
		keyName = "heightOffset",
		name = "Height offset",
		description = "Raises or lowers the text above your player. Higher values move it up.",
		position = 4,
		section = appearanceSection
	)
	default int heightOffset()
	{
		return 40;
	}
}
