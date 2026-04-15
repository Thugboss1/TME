// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;

public class FarmLogicReeds extends FarmLogicSoil
{
    public FarmLogicReeds(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack(Items.field_151120_aE);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.reed";
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 10;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return (int)(20.0f * hydrationModifier);
    }
    
    @Override
    public boolean isAcceptedResource(final ItemStack itemStack) {
        return !this.isManual && super.isAcceptedResource(itemStack);
    }
    
    @Override
    public boolean isAcceptedGermling(final ItemStack itemstack) {
        return !this.isManual && itemstack.func_77973_b() == Items.field_151120_aE;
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
