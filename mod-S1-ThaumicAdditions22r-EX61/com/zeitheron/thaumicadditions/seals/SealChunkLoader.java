// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.seals;

import com.zeitheron.thaumicadditions.seals.magic.SealPortal;
import net.minecraft.util.math.ChunkPos;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.ChunkDataEvent;
import com.zeitheron.hammercore.internal.chunk.ChunkloadAPI;
import java.util.ArrayList;
import com.zeitheron.hammercore.annotations.MCFBus;
import com.zeitheron.hammercore.internal.chunk.ChunkPredicate;

@MCFBus
public class SealChunkLoader implements ChunkPredicate.IChunkLoader
{
    public static SealChunkLoader INSTANCE;
    public final ArrayList<ChunkPredicate.LoadableChunk> forced;
    
    public SealChunkLoader() {
        ChunkloadAPI.addChunkLoader((ChunkPredicate.IChunkLoader)(SealChunkLoader.INSTANCE = this));
        this.forced = new ArrayList<ChunkPredicate.LoadableChunk>();
    }
    
    @SubscribeEvent
    public void chunkLoad(final ChunkDataEvent.Load e) {
        if (e.getData().func_74767_n("LostThaum_Chunkloaded")) {
            this.forceChunk(e.getChunk().func_177412_p().field_73011_w.getDimension(), e.getChunk().field_76635_g, e.getChunk().field_76647_h);
        }
    }
    
    @SubscribeEvent
    public void chunkSave(final ChunkDataEvent.Save e) {
        e.getData().func_74757_a("LostThaum_Chunkloaded", this.forced.contains(new ChunkPredicate.LoadableChunk(e.getChunk().func_177412_p().field_73011_w.getDimension(), e.getChunk().field_76635_g, e.getChunk().field_76647_h)));
    }
    
    public void forceChunk(final int dim, final int x, final int z) {
        final ChunkPredicate.LoadableChunk lc = new ChunkPredicate.LoadableChunk(dim, x, z);
        if (!this.forced.contains(lc)) {
            this.forced.add(lc);
        }
    }
    
    public ArrayList<ChunkPredicate.LoadableChunk> getForceLoadedChunks() {
        return this.forced;
    }
    
    public void relaxChunk(final int dim, final int x, final int z) {
        final ChunkPredicate.LoadableChunk lc = new ChunkPredicate.LoadableChunk(dim, x, z);
        if (this.forced.contains(lc)) {
            this.forced.remove(this.forced.indexOf(lc));
        }
    }
    
    @SubscribeEvent
    public void unloadChunk(final ChunkEvent.Unload e) {
        final long pos = ChunkPos.func_77272_a(e.getChunk().field_76635_g, e.getChunk().field_76647_h);
        if (e.getWorld().field_72995_K && SealPortal.CHUNKS.contains(pos)) {
            if (e.isCancelable()) {
                e.setCanceled(true);
            }
            SealPortal.CHUNKS.remove(pos);
        }
    }
}
