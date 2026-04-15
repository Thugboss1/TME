// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.init.Items;
import net.minecraft.block.state.IBlockState;
import forestry.core.utils.BlockUtil;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import java.util.Iterator;
import forestry.api.farming.IFarmable;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;

public class FarmLogicCrops extends FarmLogicWatered
{
    public FarmLogicCrops(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
    }
    
    @Override
    public boolean isAcceptedGermling(final ItemStack itemstack) {
        for (final IFarmable germling : this.getFarmables()) {
            if (germling.isGermling(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isAcceptedWindfall(final ItemStack itemstack) {
        for (final IFarmable germling : this.getFarmables()) {
            if (germling.isWindfall(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public NonNullList<ItemStack> collect(final World world, final IFarmHousing farmHousing) {
        final NonNullList<ItemStack> products = this.produce;
        this.produce = this.collectEntityItems(world, farmHousing, false);
        return products;
    }
    
    @Override
    protected boolean maintainCrops(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos, direction, i);
            if (!world.func_175667_e(position)) {
                break;
            }
            final IBlockState state = world.func_180495_p(position);
            if (world.func_175623_d(position) || BlockUtil.isReplaceableBlock(state, world, position)) {
                final IBlockState groundState = world.func_180495_p(position.func_177977_b());
                if (this.isAcceptedSoil(groundState)) {
                    return this.trySetCrop(world, farmHousing, position, direction);
                }
            }
        }
        return false;
    }
    
    private boolean trySetCrop(final World world, final IFarmHousing farmHousing, final BlockPos position, final FarmDirection direction) {
        for (final IFarmable candidate : this.getFarmables()) {
            if (farmHousing.plantGermling(candidate, world, position, direction)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack(Items.field_151015_O);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.crops";
    }
}
