// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.api.farming.ICrop;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Optional;
import ic2.api.crops.ICropTile;
import forestry.farming.logic.crops.CropBasicIC2Crop;
import net.minecraft.tileentity.TileEntity;
import forestry.api.farming.IFarmable;

public class FarmableBasicIC2Crop implements IFarmable
{
    @Optional.Method(modid = "ic2")
    public static void babysitCrop(final TileEntity tileEntity) {
        if (CropBasicIC2Crop.isIC2Crop(tileEntity)) {
            final ICropTile crop = (ICropTile)tileEntity;
            if (crop.getStorageWater() <= 200) {
                crop.setStorageWater(200);
            }
            if (crop.getStorageNutrients() <= 100) {
                crop.setStorageNutrients(crop.getStorageNutrients() + 100);
            }
        }
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        final TileEntity crop = world.func_175625_s(pos);
        if (CropBasicIC2Crop.isIC2Crop(crop)) {
            babysitCrop(crop);
            return true;
        }
        return false;
    }
    
    @Nullable
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        final TileEntity crop = world.func_175625_s(pos);
        if (crop == null) {
            return null;
        }
        if (!CropBasicIC2Crop.isIC2Crop(crop)) {
            return null;
        }
        if (!CropBasicIC2Crop.canHarvestCrop(crop)) {
            return null;
        }
        return new CropBasicIC2Crop(world, crop, pos);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return false;
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        return false;
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        return false;
    }
}
