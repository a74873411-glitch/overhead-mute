package com.glitched.overheadmute;

import net.runelite.client.config.*;

@ConfigGroup("overheadmute")
public interface OverheadMuteConfig extends Config
{
    @ConfigItem(
            keyName = "hideLocalOverhead",
            name = "Hide local overhead",
            description = "Hide overhead text above your own player."
    )
    default boolean hideLocalOverhead()
    {
        return true;
    }

    @ConfigItem(
            keyName = "hideOtherOverhead",
            name = "Hide other overhead",
            description = "Hide overhead text above other players (not your own)."
    )
    default boolean hideOtherOverhead()
    {
        return false;
    }

    @ConfigItem(
            keyName = "useRegex",
            name = "Filter by regex",
            description = "Hide overhead/chat text matching regex for you and other players."
    )
    default boolean useRegex()
    {
        return true;
    }

    @ConfigItem(
            keyName = "regex",
            name = "Regex",
            description = "One regex per line."
    )
    default String regex()
    {
        return "";
    }
}
