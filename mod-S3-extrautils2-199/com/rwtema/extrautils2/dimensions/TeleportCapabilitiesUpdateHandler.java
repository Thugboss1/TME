// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions;

import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.server.management.PlayerList;
import com.rwtema.extrautils2.power.PowerManager;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class TeleportCapabilitiesUpdateHandler
{
    public static final int MAX_COUNTER = 20;
    static int counter;
    static int timer;
    
    @SubscribeEvent
    public static void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START && TeleportCapabilitiesUpdateHandler.counter < 20) {
            if (TeleportCapabilitiesUpdateHandler.timer >= TeleportCapabilitiesUpdateHandler.counter) {
                TeleportCapabilitiesUpdateHandler.timer = 0;
                ++TeleportCapabilitiesUpdateHandler.counter;
                final PlayerList playerList = FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al();
                for (final EntityPlayerMP player : playerList.func_181057_v()) {
                    player.func_71016_p();
                }
                synchronized (PowerManager.MUTEX) {
                    for (final PowerManager.PowerFreq powerFreq : PowerManager.instance.frequencyHolders.valueCollection()) {
                        powerFreq.dirty = true;
                        powerFreq.quickRefresh();
                    }
                }
            }
            else {
                ++TeleportCapabilitiesUpdateHandler.timer;
            }
        }
    }
    
    @SubscribeEvent
    public static void onClone(final PlayerEvent.Clone clone) {
        setCounter();
    }
    
    @SubscribeEvent
    public static void onClone(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerChangedDimensionEvent event) {
        setCounter();
    }
    
    @SubscribeEvent
    public static void onClone(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerRespawnEvent event) {
        setCounter();
    }
    
    @SubscribeEvent
    public static void onLogin(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent event) {
        setCounter();
    }
    
    private static void setCounter() {
        TeleportCapabilitiesUpdateHandler.counter = 0;
    }
    
    static {
        TeleportCapabilitiesUpdateHandler.counter = 20;
        TeleportCapabilitiesUpdateHandler.timer = 0;
    }
}
