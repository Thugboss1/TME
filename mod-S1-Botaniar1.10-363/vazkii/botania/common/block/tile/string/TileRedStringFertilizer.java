// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.string;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.IGrowable;
import net.minecraft.world.World;

public class TileRedStringFertilizer extends TileRedString
{
    public boolean canGrow(final World world, final boolean isClient) {
        final BlockPos binding = this.getBinding();
        final Block block = this.getBlockAtBinding();
        return block instanceof IGrowable && ((IGrowable)block).func_176473_a(world, binding, world.func_180495_p(binding), isClient);
    }
    
    public boolean canUseBonemeal(final World world, final Random rand) {
        final BlockPos binding = this.getBinding();
        final Block block = this.getBlockAtBinding();
        return block instanceof IGrowable && ((IGrowable)block).func_180670_a(world, rand, binding, world.func_180495_p(binding));
    }
    
    public void grow(final World world, final Random rand) {
        final BlockPos binding = this.getBinding();
        final Block block = this.getBlockAtBinding();
        if (block instanceof IGrowable) {
            ((IGrowable)block).func_176474_b(world, rand, binding, world.func_180495_p(binding));
        }
    }
    
    @Override
    public boolean acceptBlock(final BlockPos pos) {
        return this.field_145850_b.func_180495_p(pos).func_177230_c() instanceof IGrowable;
    }
}
