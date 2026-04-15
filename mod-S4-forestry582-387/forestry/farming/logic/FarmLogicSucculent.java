// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;

public class FarmLogicSucculent extends FarmLogicSoil
{
    public FarmLogicSucculent(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack(Items.field_151100_aR, 1, 2);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.succulent";
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 10;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return 1;
    }
    
    @Override
    public boolean isAcceptedResource(final ItemStack itemStack) {
        return !this.isManual && super.isAcceptedResource(itemStack);
    }
    
    @Override
    public boolean isAcceptedGermling(final ItemStack itemstack) {
        return !this.isManual && ItemStackUtil.equals((Block)Blocks.field_150434_aF, itemstack);
    }
    
    @Override
    public boolean isAcceptedWindfall(final ItemStack stack) {
        return false;
    }
    
    @Override
    public NonNullList<ItemStack> collect(final World world, final IFarmHousing farmHousing) {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public boolean cultivate(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        return false;
    }
}
