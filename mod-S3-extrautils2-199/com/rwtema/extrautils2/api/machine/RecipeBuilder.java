// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.function.Function;

public interface RecipeBuilder
{
    default RecipeBuilder newbuilder(final Machine machine) {
        final Function<Machine, RecipeBuilder> builder = Builder.builder;
        if (builder == null) {
            throw new RuntimeException("ExtraUtils2 not present and available.");
        }
        return builder.apply(machine);
    }
    
    RecipeBuilder setEnergy(final int p0);
    
    RecipeBuilder setProcessingTime(final int p0);
    
    RecipeBuilder setRFRate(final int p0, final float p1);
    
    RecipeBuilder setItemInput(@Nonnull final MachineSlotItem p0, @Nonnull final ItemStack p1);
    
    RecipeBuilder setItemInput(@Nonnull final MachineSlotItem p0, @Nonnull final ItemStack p1, final int p2);
    
    RecipeBuilder setItemInput(@Nonnull final MachineSlotItem p0, @Nonnull final String p1, final int p2);
    
    RecipeBuilder setItemInput(@Nonnull final MachineSlotItem p0, @Nonnull final List<ItemStack> p1, final int p2);
    
    RecipeBuilder setItemOutput(@Nonnull final MachineSlotItem p0, final ItemStack p1);
    
    RecipeBuilder setItemOutput(final MachineSlotItem p0, final ItemStack p1, final int p2);
    
    RecipeBuilder setItemOutput(@Nonnull final MachineSlotItem p0, final String p1, final int p2);
    
    RecipeBuilder setItemOutput(@Nonnull final MachineSlotItem p0, final List<ItemStack> p1, final int p2);
    
    RecipeBuilder setFluidInputFluidName(@Nonnull final MachineSlotFluid p0, @Nonnull final String p1, final int p2);
    
    RecipeBuilder setFluidInputFluidStack(@Nonnull final MachineSlotFluid p0, @Nonnull final FluidStack p1);
    
    RecipeBuilder setFluidInputFluidStack(@Nonnull final MachineSlotFluid p0, @Nonnull final FluidStack p1, final int p2);
    
    RecipeBuilder setFluidInputFluidNameList(@Nonnull final MachineSlotFluid p0, @Nonnull final List<String> p1, final int p2);
    
    RecipeBuilder setFluidInputFluidStackList(@Nonnull final MachineSlotFluid p0, @Nonnull final List<FluidStack> p1, final int p2);
    
    RecipeBuilder setFluidOutput(@Nonnull final MachineSlotFluid p0, final FluidStack p1);
    
    RecipeBuilder setFluidOutput(@Nonnull final MachineSlotFluid p0, final FluidStack p1, final int p2);
    
    RecipeBuilder setFluidOutput(@Nonnull final MachineSlotFluid p0, final String p1, final int p2);
    
    RecipeBuilder setProbability(@Nonnull final MachineSlot p0, final float p1);
    
    IMachineRecipe build();
    
    @Nonnull
    Machine getMachine();
    
    public static class Builder
    {
        @Nullable
        public static Function<Machine, RecipeBuilder> builder;
        
        static {
            Builder.builder = null;
        }
    }
}
