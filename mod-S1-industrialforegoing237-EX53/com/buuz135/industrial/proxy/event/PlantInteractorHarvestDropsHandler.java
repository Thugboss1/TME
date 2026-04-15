// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.event;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import com.buuz135.industrial.utils.BlockUtils;
import com.buuz135.industrial.tile.agriculture.PlantInteractorTile;
import net.minecraftforge.event.world.BlockEvent;

public class PlantInteractorHarvestDropsHandler
{
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onHarvest(final BlockEvent.HarvestDropsEvent event) {
        for (final PlantInteractorTile tile : PlantInteractorTile.WORKING_TILES) {
            if (tile.func_145831_w().equals(event.getWorld()) && BlockUtils.getBlockPosInAABB(tile.getWorkingArea()).contains(event.getPos())) {
                tile.harvestDrops(event);
            }
        }
    }
}
