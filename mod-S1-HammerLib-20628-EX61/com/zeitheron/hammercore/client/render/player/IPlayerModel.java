// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.player;

import net.minecraftforge.client.event.RenderPlayerEvent;

public interface IPlayerModel
{
    default IPlayerModel and(final IPlayerModel r) {
        if (r == this) {
            return this;
        }
        return player -> {
            this.render(player);
            r.render(player);
        };
    }
    
    void render(final RenderPlayerEvent p0);
}
