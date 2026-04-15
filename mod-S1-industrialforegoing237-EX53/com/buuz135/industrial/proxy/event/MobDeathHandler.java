// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.event;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.buuz135.industrial.proxy.CommonProxy;
import net.minecraftforge.event.entity.living.LivingDropsEvent;

public class MobDeathHandler
{
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onDeath(final LivingDropsEvent event) {
        if (event.getSource().equals(CommonProxy.custom)) {
            event.getDrops().clear();
        }
    }
}
