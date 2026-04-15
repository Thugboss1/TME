// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.smeltery.CastingRecipe;

public class CastingRecipeTweaker extends CastingRecipe
{
    public CastingRecipeTweaker(final ItemStack output, final RecipeMatch cast, final Fluid fluid, final int amount) {
        super(output, cast, fluid, amount);
    }
    
    public CastingRecipeTweaker(final ItemStack output, final RecipeMatch cast, final Fluid fluid, final int amount, final int time) {
        super(output, cast, fluid, amount, time);
    }
    
    public CastingRecipeTweaker(final ItemStack output, final Fluid fluid, final int amount, final int time) {
        super(output, fluid, amount, time);
    }
    
    public CastingRecipeTweaker(final ItemStack output, final RecipeMatch cast, final Fluid fluid, final int amount, final boolean consumesCast, final boolean switchOutputs) {
        super(output, cast, fluid, amount, consumesCast, switchOutputs);
    }
    
    public CastingRecipeTweaker(final ItemStack output, final RecipeMatch cast, final FluidStack fluid, final boolean consumesCast, final boolean switchOutputs) {
        super(output, cast, fluid, consumesCast, switchOutputs);
    }
    
    public CastingRecipeTweaker(final ItemStack output, final RecipeMatch cast, final FluidStack fluid, final int time, final boolean consumesCast, final boolean switchOutputs) {
        super(output, cast, fluid, time, consumesCast, switchOutputs);
    }
}
