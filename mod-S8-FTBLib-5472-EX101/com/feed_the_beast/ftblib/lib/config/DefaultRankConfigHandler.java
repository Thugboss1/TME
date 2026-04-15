// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import java.util.Collections;
import java.util.HashMap;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.util.ServerUtils;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.MinecraftServer;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Map;

public enum DefaultRankConfigHandler implements IRankConfigHandler
{
    INSTANCE;
    
    private static final Map<String, RankConfigValueInfo> MAP;
    private static Collection<RankConfigValueInfo> VALUES;
    
    @Override
    public void registerRankConfig(final RankConfigValueInfo info) {
        Preconditions.checkNotNull((Object)info, (Object)"RankConfigValueInfo can't be null!");
        Preconditions.checkArgument(!DefaultRankConfigHandler.MAP.containsKey(info.node), (Object)("Duplicate rank config ID found: " + info.node));
        DefaultRankConfigHandler.MAP.put(info.node, info);
    }
    
    @Override
    public Collection<RankConfigValueInfo> getRegisteredConfigs() {
        return DefaultRankConfigHandler.VALUES;
    }
    
    @Override
    public ConfigValue getConfigValue(final MinecraftServer server, final GameProfile profile, final String node) {
        final RankConfigValueInfo info = RankConfigAPI.getHandler().getInfo(node);
        if (info != null) {
            return ServerUtils.isOP(server, profile) ? info.defaultOPValue : info.defaultValue;
        }
        return ConfigNull.INSTANCE;
    }
    
    @Nullable
    @Override
    public RankConfigValueInfo getInfo(final String node) {
        Preconditions.checkNotNull((Object)node, (Object)"Config node can't be null!");
        return DefaultRankConfigHandler.MAP.get(node);
    }
    
    static {
        MAP = new HashMap<String, RankConfigValueInfo>();
        DefaultRankConfigHandler.VALUES = Collections.unmodifiableCollection((Collection<? extends RankConfigValueInfo>)DefaultRankConfigHandler.MAP.values());
    }
}
