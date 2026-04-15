// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import net.minecraft.block.Block;
import forestry.core.utils.BlockUtil;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;

public class CropBasicAgriCraft extends Crop
{
    private final IBlockState blockState;
    
    public CropBasicAgriCraft(final World world, final IBlockState blockState, final BlockPos position) {
        super(world, position);
        this.blockState = blockState;
    }
    
    @Override
    protected boolean isCrop(final World world, final BlockPos pos) {
        return world.func_180495_p(pos) == this.blockState;
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        final Block block = this.blockState.func_177230_c();
        final NonNullList<ItemStack> harvest = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        block.getDrops((NonNullList)harvest, (IBlockAccess)world, pos, this.blockState, 0);
        if (harvest.size() > 1) {
            harvest.remove(1);
        }
        harvest.remove(0);
        final IBlockState oldState = world.func_180495_p(pos);
        BlockUtil.setBlockWithBreakSound(world, pos, block.func_176223_P(), oldState);
        return harvest;
    }
    
    @Override
    public String toString() {
        return String.format("CropBasicAgriCraft [ position: [ %s ]; block: %s ]", this.position.toString(), this.blockState);
    }
}
