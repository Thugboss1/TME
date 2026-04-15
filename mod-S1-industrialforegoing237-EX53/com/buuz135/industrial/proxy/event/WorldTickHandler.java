// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.buuz135.industrial.tile.world.TreeFluidExtractorTile;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class WorldTickHandler
{
    private int tick;
    
    public WorldTickHandler() {
        this.tick = 0;
    }
    
    @SubscribeEvent
    public void onWorldTick(final TickEvent.WorldTickEvent event) {
        if (event.type == TickEvent.Type.WORLD && this.tick >= 40) {
            TreeFluidExtractorTile.WoodLodProgress.woodLodProgressList.stream().filter(woodLodProgress -> woodLodProgress.getProgress() >= 0).forEach(woodLodProgress -> woodLodProgress.getWorld().func_175715_c(woodLodProgress.getBreakID(), woodLodProgress.getBlockPos(), woodLodProgress.getProgress() - 1));
            this.tick = 0;
        }
        ++this.tick;
    }
}
