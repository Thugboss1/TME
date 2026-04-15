// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.core.utils.BlockUtil;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.farming.IFarmableInfo;
import forestry.farming.logic.crops.CropDestroy;
import forestry.api.farming.ICrop;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmable;

public class FarmableGourd implements IFarmable
{
    private final ItemStack seed;
    private final Block stem;
    private final Block fruit;
    
    public FarmableGourd(final ItemStack seed, final Block stem, final Block fruit) {
        this.seed = seed;
        this.stem = stem;
        this.fruit = fruit;
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == this.stem;
    }
    
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        if (blockState.func_177230_c() != this.fruit) {
            return null;
        }
        return new CropDestroy(world, blockState, pos, null);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return ItemStack.func_179545_c(itemstack, this.seed);
    }
    
    @Override
    public void addInformation(final IFarmableInfo info) {
        info.addGermlings(this.seed);
        info.addProducts(new ItemStack(this.fruit));
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        return false;
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        return BlockUtil.setBlockWithPlaceSound(world, pos, this.stem.func_176223_P());
    }
}
