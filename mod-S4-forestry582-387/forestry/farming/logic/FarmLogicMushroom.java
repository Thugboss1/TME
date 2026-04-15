// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;

public class FarmLogicMushroom extends FarmLogicArboreal
{
    public FarmLogicMushroom(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.shroom";
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack((Block)Blocks.field_150337_Q);
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 20;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return (int)(80.0f * hydrationModifier);
    }
    
    @Override
    public NonNullList<ItemStack> collect(final World world, final IFarmHousing farmHousing) {
        final NonNullList<ItemStack> products = this.produce;
        this.produce = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        return products;
    }
}
