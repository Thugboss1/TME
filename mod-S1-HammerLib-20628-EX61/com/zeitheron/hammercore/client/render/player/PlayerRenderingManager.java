// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.player;

import java.util.HashMap;
import net.minecraftforge.client.event.RenderPlayerEvent;
import java.util.Map;

public class PlayerRenderingManager
{
    private static final IPlayerModel EMPTY;
    private static final Map<String, IPlayerModel> RENDERS;
    
    public static void bind(final IPlayerModel type, final String username) {
        PlayerRenderingManager.RENDERS.put(username, PlayerRenderingManager.RENDERS.getOrDefault(username, type).and(type));
    }
    
    public static IPlayerModel get(final String username) {
        return PlayerRenderingManager.RENDERS.getOrDefault(username, PlayerRenderingManager.EMPTY);
    }
    
    static {
        EMPTY = (player -> {});
        RENDERS = new HashMap<String, IPlayerModel>();
    }
}
