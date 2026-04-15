// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.api.farming.IFarmableInfo;
import forestry.core.utils.BlockUtil;
import net.minecraft.entity.player.EntityPlayer;
import forestry.farming.logic.crops.CropDestroy;
import forestry.api.farming.ICrop;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class FarmableVanillaMushroom extends FarmableBase
{
    private final Block hugeMushroomBlock;
    
    public FarmableVanillaMushroom(final ItemStack mushroom, final IBlockState plantedMushroom, final Block hugeMushroomBlock) {
        super(mushroom, plantedMushroom, hugeMushroomBlock.func_176223_P(), false);
        this.hugeMushroomBlock = hugeMushroomBlock;
    }
    
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        if (blockState.func_177230_c() != this.hugeMushroomBlock) {
            return null;
        }
        return new CropDestroy(world, blockState, pos, null);
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        return this.plantedState.func_177230_c().func_176196_c(world, pos) && BlockUtil.setBlockWithPlaceSound(world, pos, this.plantedState);
    }
    
    @Override
    public void addInformation(final IFarmableInfo info) {
        info.addProducts(this.germling);
    }
}
