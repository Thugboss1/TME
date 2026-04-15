// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib;

import net.minecraft.world.World;

public interface FTBLibGameRules
{
    public static final String DISABLE_TEAM_CREATION = "ftblib:disable_team_creation";
    public static final String DISABLE_TEAM_JOINING = "ftblib:disable_team_joining";
    
    default boolean canCreateTeam(final World world) {
        return !FTBLibConfig.teams.disable_teams && !world.func_82736_K().func_82766_b("ftblib:disable_team_creation");
    }
    
    default boolean canJoinTeam(final World world) {
        return !FTBLibConfig.teams.disable_teams && !world.func_82736_K().func_82766_b("ftblib:disable_team_joining");
    }
}
