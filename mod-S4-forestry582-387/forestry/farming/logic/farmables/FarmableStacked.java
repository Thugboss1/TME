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

public class FarmableStacked implements IFarmable
{
    protected final ItemStack germling;
    protected final Block cropBlock;
    protected final int matureHeight;
    protected final ItemStack fruit;
    
    public FarmableStacked(final ItemStack germling, final Block cropBlock, final int matureHeight) {
        this(germling, germling, cropBlock, matureHeight);
    }
    
    public FarmableStacked(final ItemStack germling, final ItemStack fruit, final Block cropBlock, final int matureHeight) {
        this.germling = germling;
        this.fruit = fruit;
        this.cropBlock = cropBlock;
        this.matureHeight = matureHeight;
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == this.cropBlock;
    }
    
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, IBlockState blockState) {
        final BlockPos cropPos = pos.func_177982_a(0, this.matureHeight - 1, 0);
        blockState = world.func_180495_p(cropPos);
        if (blockState.func_177230_c() != this.cropBlock) {
            return null;
        }
        return new CropDestroy(world, blockState, cropPos, null);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return ItemStack.func_179545_c(this.germling, itemstack);
    }
    
    @Override
    public void addInformation(final IFarmableInfo info) {
        info.addGermlings(this.germling);
        info.addProducts(this.fruit);
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        return BlockUtil.setBlockWithPlaceSound(world, pos, this.cropBlock.func_176223_P());
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        return false;
    }
}
