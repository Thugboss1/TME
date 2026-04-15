// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;

public class XPCaptureHandler
{
    static XPCaptureHandler INSTANCE;
    static ThreadLocal<Integer> capturing;
    
    public static void startCapturing() {
        if (XPCaptureHandler.capturing.get() != null) {
            throw new IllegalStateException();
        }
        XPCaptureHandler.capturing.set(0);
    }
    
    public static int stopCapturing() {
        final Integer list = XPCaptureHandler.capturing.get();
        if (list == null) {
            throw new IllegalStateException();
        }
        XPCaptureHandler.capturing.set(null);
        return list;
    }
    
    @SubscribeEvent
    public void onItemJoin(final EntityJoinWorldEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof EntityXPOrb) {
            final Integer curXP = XPCaptureHandler.capturing.get();
            if (curXP == null) {
                return;
            }
            final int xpValue = ((EntityXPOrb)entity).field_70530_e;
            XPCaptureHandler.capturing.set(curXP + xpValue);
            event.setCanceled(true);
        }
    }
    
    static {
        XPCaptureHandler.INSTANCE = new XPCaptureHandler();
        XPCaptureHandler.capturing = new ThreadLocal<Integer>();
        MinecraftForge.EVENT_BUS.register((Object)XPCaptureHandler.INSTANCE);
    }
}
