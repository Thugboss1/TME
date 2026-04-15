// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.events;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.verdantartifice.thaumicwonders.common.init.InitVoidBeacon;
import thaumcraft.api.aspects.AspectRegistryEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicwonders")
public class AspectEvents
{
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void postAspects(final AspectRegistryEvent event) {
        InitVoidBeacon.init();
    }
}
