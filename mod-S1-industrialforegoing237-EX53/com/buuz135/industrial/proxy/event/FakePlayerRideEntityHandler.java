// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.buuz135.industrial.utils.IFFakePlayer;
import net.minecraftforge.event.entity.EntityMountEvent;

public class FakePlayerRideEntityHandler
{
    @SubscribeEvent
    public void onFakePlayerRide(final EntityMountEvent entityMountEvent) {
        if (entityMountEvent.getEntityMounting() instanceof IFFakePlayer) {
            entityMountEvent.setCanceled(true);
        }
    }
}
