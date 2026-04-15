// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.HashSet;
import io.github.phantamanta44.libnine.tile.L9TileEntity;
import java.util.Set;

public class TileEntityDispatchHandler
{
    private final Set<L9TileEntity> toUpdate;
    
    public TileEntityDispatchHandler() {
        this.toUpdate = new HashSet<L9TileEntity>();
    }
    
    public void queueTileUpdate(final L9TileEntity tile) {
        this.toUpdate.add(tile);
    }
    
    @SubscribeEvent
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        if (!this.toUpdate.isEmpty()) {
            for (final L9TileEntity tile : this.toUpdate) {
                final World world = tile.func_145831_w();
                if (world != null && world.func_175625_s(tile.func_174877_v()) == tile) {
                    tile.dispatchTileUpdate();
                }
            }
            this.toUpdate.clear();
        }
    }
}
