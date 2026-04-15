// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import com.google.common.base.Preconditions;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.recipes.ISqueezerRecipe;

public class SqueezerRecipe implements ISqueezerRecipe
{
    private final int processingTime;
    private final NonNullList<ItemStack> resources;
    private final FluidStack fluidOutput;
    private final ItemStack remnants;
    private final float remnantsChance;
    
    public SqueezerRecipe(final int processingTime, final NonNullList<ItemStack> resources, final FluidStack fluidOutput, final ItemStack remnants, final float remnantsChance) {
        Preconditions.checkNotNull((Object)resources);
        Preconditions.checkArgument(!resources.isEmpty());
        Preconditions.checkNotNull((Object)fluidOutput);
        Preconditions.checkNotNull((Object)remnants);
        this.processingTime = processingTime;
        this.resources = resources;
        this.fluidOutput = fluidOutput;
        this.remnants = remnants;
        this.remnantsChance = remnantsChance;
    }
    
    @Override
    public NonNullList<ItemStack> getResources() {
        return this.resources;
    }
    
    @Override
    public ItemStack getRemnants() {
        return this.remnants;
    }
    
    @Override
    public float getRemnantsChance() {
        return this.remnantsChance;
    }
    
    @Override
    public FluidStack getFluidOutput() {
        return this.fluidOutput;
    }
    
    @Override
    public int getProcessingTime() {
        return this.processingTime;
    }
}
