// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import java.util.Collection;
import net.minecraftforge.fml.common.Optional;
import ic2.api.crops.ICropTile;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public class CropBasicIC2Crop extends Crop
{
    private final TileEntity tileEntity;
    
    public CropBasicIC2Crop(@Nonnull final World world, @Nonnull final TileEntity tileEntity, @Nonnull final BlockPos position) {
        super(world, position);
        this.tileEntity = tileEntity;
    }
    
    @Override
    protected boolean isCrop(final World world, final BlockPos pos) {
        return canHarvestCrop(this.tileEntity);
    }
    
    @Override
    protected NonNullList<ItemStack> harvestBlock(final World world, final BlockPos pos) {
        return getCropDrops(this.tileEntity);
    }
    
    @Optional.Method(modid = "ic2")
    public static boolean isIC2Crop(final TileEntity tileEntity) {
        return tileEntity instanceof ICropTile;
    }
    
    @Optional.Method(modid = "ic2")
    public static boolean canHarvestCrop(final TileEntity tileEntity) {
        if (isIC2Crop(tileEntity)) {
            final ICropTile crop = (ICropTile)tileEntity;
            return crop.getCrop() != null && crop.getCurrentSize() == crop.getCrop().getOptimalHarvestSize(crop);
        }
        return false;
    }
    
    @Optional.Method(modid = "ic2")
    private static NonNullList<ItemStack> getCropDrops(final TileEntity tileEntity) {
        if (isIC2Crop(tileEntity)) {
            final ICropTile crop = (ICropTile)tileEntity;
            final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            drops.addAll((Collection)crop.performHarvest());
            return drops;
        }
        return null;
    }
}
