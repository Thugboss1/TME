// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.asm.mobends;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.player.EntityPlayer;

public final class WingsMoBendsHooks
{
    private static String name;
    
    private WingsMoBendsHooks() {
    }
    
    public static boolean onTestPlayerAnimation(final EntityPlayer player, final boolean isElytraFlying) {
        if (isElytraFlying) {
            return true;
        }
        final GetMoBendsPlayerAnimationEvent ev = GetMoBendsPlayerAnimationEvent.create(player);
        MinecraftForge.EVENT_BUS.post((Event)ev);
        return !(WingsMoBendsHooks.name = ev.get()).isEmpty();
    }
    
    public static String getPlayerAnimation() {
        return WingsMoBendsHooks.name.isEmpty() ? "elytra" : WingsMoBendsHooks.name;
    }
    
    static {
        WingsMoBendsHooks.name = "";
    }
}
