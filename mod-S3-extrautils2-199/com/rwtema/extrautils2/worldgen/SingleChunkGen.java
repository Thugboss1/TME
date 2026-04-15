// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.worldgen;

import net.minecraft.block.Block;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.utils.LogHelper;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;

public abstract class SingleChunkGen
{
    static ThreadLocal<BlockPos.MutableBlockPos> mutableBlockPos;
    static IBlockState air;
    public final int version;
    public final String name;
    
    protected SingleChunkGen(final String name, final int version) {
        this.name = name;
        this.version = version;
    }
    
    public abstract void genChunk(final Chunk p0, final Object p1, final Random p2);
    
    public boolean shouldRegenOldVersion(final int v) {
        return true;
    }
    
    public boolean isAir(final Chunk chunk, final BlockPos pos) {
        return chunk.func_177435_g(pos) == SingleChunkGen.air;
    }
    
    public boolean isAir(final Chunk chunk, final BlockPos pos, final EnumFacing side) {
        return this.isAir(chunk, pos.func_177958_n() + side.func_82601_c(), pos.func_177956_o() + side.func_96559_d(), pos.func_177952_p() + side.func_82599_e());
    }
    
    public boolean isAir(final Chunk chunk, final int dx, final int dy, final int dz) {
        final BlockPos.MutableBlockPos pos = SingleChunkGen.mutableBlockPos.get();
        pos.func_181079_c(dx, dy, dz);
        return this.isAir(chunk, (BlockPos)pos);
    }
    
    public void report(final Chunk chunk, final int dx, final int dy, final int dz) {
        if (!ExtraUtils2.deobf_folder) {
            return;
        }
        LogHelper.debug(this.name + " " + new BlockPos((chunk.field_76635_g << 4) + dx, dy, (chunk.field_76647_h << 4) + dz), new Object[0]);
    }
    
    public void setBlockState(final Chunk chunk, final BlockPos pos, final IBlockState state) {
        if (SingleChunkWorldGenManager.isRetrogen.get()) {
            final int i = pos.func_177958_n() & 0xF;
            final int j = pos.func_177956_o();
            final int k = pos.func_177952_p() & 0xF;
            final int l = k << 4 | i;
            final ExtendedBlockStorage[] storageArrays = chunk.func_76587_i();
            ExtendedBlockStorage extendedblockstorage = storageArrays[j >> 4];
            final Block block = state.func_177230_c();
            if (extendedblockstorage == null) {
                if (block == Blocks.field_150350_a) {
                    return;
                }
                final ExtendedBlockStorage[] array = storageArrays;
                final int n = j >> 4;
                final ExtendedBlockStorage extendedBlockStorage = new ExtendedBlockStorage(j & 0xFFFFFFF0, true);
                array[n] = extendedBlockStorage;
                extendedblockstorage = extendedBlockStorage;
            }
            extendedblockstorage.func_177484_a(i, j & 0xF, k, state);
        }
        else {
            chunk.func_177436_a(pos, state);
        }
    }
    
    static {
        SingleChunkGen.mutableBlockPos = ThreadLocal.withInitial(() -> new BlockPos.MutableBlockPos());
        SingleChunkGen.air = Blocks.field_150350_a.func_176223_P();
    }
}
