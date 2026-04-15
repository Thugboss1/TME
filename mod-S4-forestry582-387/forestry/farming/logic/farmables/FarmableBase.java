// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.core.utils.BlockUtil;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.farming.IFarmableInfo;
import forestry.farming.logic.crops.CropDestroy;
import forestry.api.farming.ICrop;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmable;

public abstract class FarmableBase implements IFarmable
{
    protected final ItemStack germling;
    protected final IBlockState plantedState;
    protected final IBlockState matureState;
    protected final boolean replant;
    
    public FarmableBase(final ItemStack germling, final IBlockState plantedState, final IBlockState matureState, final boolean replant) {
        this.germling = germling;
        this.plantedState = plantedState;
        this.matureState = matureState;
        this.replant = replant;
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == this.plantedState.func_177230_c() && blockState != this.matureState;
    }
    
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        if (blockState != this.matureState) {
            return null;
        }
        final IBlockState replantState = this.replant ? this.plantedState : null;
        return new CropDestroy(world, blockState, pos, replantState);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return ItemStack.func_179545_c(this.germling, itemstack);
    }
    
    @Override
    public void addInformation(final IFarmableInfo info) {
        info.addGermlings(this.germling);
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        return BlockUtil.setBlockWithPlaceSound(world, pos, this.plantedState);
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        return false;
    }
}
