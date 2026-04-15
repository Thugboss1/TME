// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.NonNullList;
import forestry.core.utils.ItemStackUtil;
import net.minecraftforge.fluids.FluidUtil;
import forestry.api.recipes.ISqueezerRecipe;
import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;

public class SqueezerContainerRecipe implements ISqueezerContainerRecipe
{
    private final ItemStack emptyContainer;
    private final int processingTime;
    private final ItemStack remnants;
    private final float remnantsChance;
    
    public SqueezerContainerRecipe(final ItemStack emptyContainer, final int processingTime, final ItemStack remnants, final float remnantsChance) {
        Preconditions.checkNotNull((Object)emptyContainer);
        Preconditions.checkArgument(!emptyContainer.func_190926_b());
        Preconditions.checkNotNull((Object)remnants);
        this.emptyContainer = emptyContainer;
        this.processingTime = processingTime;
        this.remnants = remnants;
        this.remnantsChance = remnantsChance;
    }
    
    @Override
    public ItemStack getEmptyContainer() {
        return this.emptyContainer;
    }
    
    @Override
    public int getProcessingTime() {
        return this.processingTime;
    }
    
    @Override
    public ItemStack getRemnants() {
        return this.remnants;
    }
    
    @Override
    public float getRemnantsChance() {
        return this.remnantsChance;
    }
    
    @Nullable
    @Override
    public ISqueezerRecipe getSqueezerRecipe(final ItemStack filledContainer) {
        if (filledContainer.func_190926_b()) {
            return null;
        }
        final FluidStack fluidOutput = FluidUtil.getFluidContained(filledContainer);
        if (fluidOutput == null) {
            return null;
        }
        final ItemStack filledContainerCopy = ItemStackUtil.createCopyWithCount(filledContainer, 1);
        final NonNullList<ItemStack> input = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        input.add((Object)filledContainerCopy);
        return new SqueezerRecipe(this.processingTime, input, fluidOutput, this.remnants, this.remnantsChance);
    }
}
