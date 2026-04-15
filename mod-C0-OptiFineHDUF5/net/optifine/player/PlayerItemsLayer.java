// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

import java.util.Iterator;
import java.util.Set;
import java.util.Map;

public class PlayerItemsLayer implements ccg
{
    private cct renderPlayer;
    
    public PlayerItemsLayer(final cct renderPlayer) {
        this.renderPlayer = null;
        this.renderPlayer = renderPlayer;
    }
    
    public void a(final vp entityLiving, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ticksExisted, final float headYaw, final float rotationPitch, final float scale) {
        this.renderEquippedItems(entityLiving, scale, partialTicks);
    }
    
    protected void renderEquippedItems(final vp entityLiving, final float scale, final float partialTicks) {
        if (!Config.isShowCapes()) {
            return;
        }
        if (!(entityLiving instanceof bua)) {
            return;
        }
        final bua player = (bua)entityLiving;
        bus.c(1.0f, 1.0f, 1.0f, 1.0f);
        bus.E();
        bus.q();
        final bpx modelBipedMain = (bpx)this.renderPlayer.h();
        PlayerConfigurations.renderPlayerItems(modelBipedMain, player, scale, partialTicks);
        bus.r();
    }
    
    public boolean a() {
        return false;
    }
    
    public static void register(final Map renderPlayerMap) {
        final Set keys = renderPlayerMap.keySet();
        boolean registered = false;
        for (final Object key : keys) {
            final Object renderer = renderPlayerMap.get(key);
            if (renderer instanceof cct) {
                final cct renderPlayer = (cct)renderer;
                renderPlayer.a((ccg)new PlayerItemsLayer(renderPlayer));
                registered = true;
            }
        }
        if (!registered) {
            Config.warn("PlayerItemsLayer not registered");
        }
    }
}
