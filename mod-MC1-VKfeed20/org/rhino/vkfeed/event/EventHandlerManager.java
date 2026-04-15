// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.event;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class EventHandlerManager
{
    public static void registerEventHandler(final Object obj) {
        MinecraftForge.EVENT_BUS.register(obj);
    }
    
    public static void unregisterEventHandler(final Object obj) {
        MinecraftForge.EVENT_BUS.unregister(obj);
    }
}
