// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class MCTimer
{
    public static int clientTimer;
    public static int frameTimer;
    public static float renderTimer;
    public static float renderPartialTickTime;
    public static int serverTimer;
    public static float deltaTime;
    private static long lastServerTickTime;
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void serverTick(final TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        ++MCTimer.serverTimer;
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void clientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            ++MCTimer.clientTimer;
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void renderTick(final TickEvent.RenderTickEvent event) {
        MCTimer.renderPartialTickTime = event.renderTickTime;
        MCTimer.renderTimer = MCTimer.clientTimer + MCTimer.renderPartialTickTime;
        if (event.phase == TickEvent.Phase.START) {
            ++MCTimer.frameTimer;
        }
    }
    
    static {
        MCTimer.deltaTime = 1.0f;
        MCTimer.lastServerTickTime = -1L;
        MinecraftForge.EVENT_BUS.register((Object)new MCTimer());
    }
}
