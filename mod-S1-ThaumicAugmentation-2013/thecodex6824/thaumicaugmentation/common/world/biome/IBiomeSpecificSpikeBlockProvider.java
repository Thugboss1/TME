// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.biome;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IBiomeSpecificSpikeBlockProvider
{
    IBlockState getSpikeState(final World p0, final BlockPos p1);
}
