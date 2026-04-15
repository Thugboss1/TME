// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;

public interface ChunkGeneratorCompat extends IChunkGenerator
{
    @Nullable
    default BlockPos getStrongholdGen(@Nonnull final World worldIn, @Nonnull final String structureName, @Nonnull final BlockPos position) {
        return null;
    }
    
    @Nullable
    default BlockPos getStrongholdGen(final World worldIn, final String structureName, final BlockPos position, final boolean p_180513_4_) {
        return null;
    }
    
    @Nullable
    default BlockPos func_180513_a(final World worldIn, final String structureName, final BlockPos position, final boolean findUnexplored) {
        return null;
    }
    
    @Nullable
    default BlockPos getNearestStructurePos(final World worldIn, final String structureName, final BlockPos position) {
        return null;
    }
    
    default boolean func_193414_a(final World worldIn, final String structureName, final BlockPos pos) {
        return false;
    }
}
