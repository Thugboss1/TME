// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.farming;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.farming.IFarmLogic;

public abstract class FarmLogic implements IFarmLogic
{
    private boolean isManual;
    
    public IFarmLogic setManual(final boolean flag) {
        this.isManual = flag;
        return (IFarmLogic)this;
    }
    
    protected final boolean isAirBlock(final World world, final BlockPos pos) {
        return world.func_175623_d(pos);
    }
    
    protected final IBlockState getBlockState(final World world, final BlockPos pos) {
        return world.func_180495_p(pos);
    }
    
    protected final Block getBlock(final World world, final BlockPos pos) {
        return this.getBlockState(world, pos).func_177230_c();
    }
    
    protected final int getBlockMeta(final World world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        return blockState.func_177230_c().func_176201_c(blockState);
    }
    
    protected final ItemStack getAsItemStack(final World world, final BlockPos position) {
        return new ItemStack(this.getBlock(world, position), 1, this.getBlockMeta(world, position));
    }
    
    protected final boolean isWaterBlock(final World world, final BlockPos pos) {
        return this.getBlock(world, pos) == Blocks.field_150355_j;
    }
    
    protected final void setBlock(final World world, final BlockPos pos, final Block block, final int meta) {
        world.func_180501_a(pos, block.func_176203_a(meta), 2);
    }
    
    public boolean isManual() {
        return this.isManual;
    }
}
