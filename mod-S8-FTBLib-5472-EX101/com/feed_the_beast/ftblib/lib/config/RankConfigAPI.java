// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import net.minecraft.entity.player.EntityPlayerMP;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.events.RegisterRankConfigEvent;
import com.feed_the_beast.ftblib.events.RegisterRankConfigHandlerEvent;
import com.feed_the_beast.ftblib.FTBLib;
import com.google.common.base.Preconditions;

public class RankConfigAPI
{
    private static IRankConfigHandler handler;
    
    private static void setHandler(final IRankConfigHandler h) {
        Preconditions.checkNotNull((Object)h, (Object)"Permission handler can't be null!");
        FTBLib.LOGGER.warn("Replacing " + RankConfigAPI.handler.getClass().getName() + " with " + h.getClass().getName());
        RankConfigAPI.handler = h;
    }
    
    public static IRankConfigHandler getHandler() {
        if (RankConfigAPI.handler == null) {
            RankConfigAPI.handler = DefaultRankConfigHandler.INSTANCE;
            new RegisterRankConfigHandlerEvent(RankConfigAPI::setHandler).post();
            new RegisterRankConfigEvent(RankConfigAPI.handler::registerRankConfig).post();
        }
        return RankConfigAPI.handler;
    }
    
    public static ConfigValue get(final MinecraftServer server, final GameProfile profile, final String node) {
        Preconditions.checkNotNull((Object)profile, (Object)"GameProfile can't be null!");
        Preconditions.checkNotNull((Object)node, (Object)"Config node can't be null!");
        return getHandler().getConfigValue(server, profile, node);
    }
    
    public static ConfigValue get(final EntityPlayerMP player, final String node) {
        Preconditions.checkNotNull((Object)player, (Object)"Player can't be null!");
        Preconditions.checkNotNull((Object)node, (Object)"Config node can't be null!");
        return get(player.field_71133_b, player.func_146103_bH(), node);
    }
    
    public static ConfigValue getConfigValue(final String node, final boolean op) {
        final RankConfigValueInfo info = getHandler().getInfo(node);
        return (info == null) ? ConfigNull.INSTANCE : (op ? info.defaultOPValue : info.defaultValue);
    }
    
    static {
        RankConfigAPI.handler = null;
    }
}
