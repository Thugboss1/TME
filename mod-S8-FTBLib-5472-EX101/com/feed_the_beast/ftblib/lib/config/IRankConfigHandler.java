// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.MinecraftServer;
import java.util.Collection;

public interface IRankConfigHandler
{
    void registerRankConfig(final RankConfigValueInfo p0);
    
    Collection<RankConfigValueInfo> getRegisteredConfigs();
    
    ConfigValue getConfigValue(final MinecraftServer p0, final GameProfile p1, final String p2);
    
    @Nullable
    RankConfigValueInfo getInfo(final String p0);
}
