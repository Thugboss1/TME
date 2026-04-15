// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.ore;

import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import com.buuz135.industrial.api.recipe.ore.OreFluidEntryRaw;
import mezz.jei.api.recipe.IRecipeWrapper;

public class OreWasherWrapper implements IRecipeWrapper
{
    private final OreFluidEntryRaw entryRaw;
    
    public OreWasherWrapper(final OreFluidEntryRaw entryRaw) {
        this.entryRaw = entryRaw;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)ItemStackUtils.getOreItems(this.entryRaw.getOre()));
        ingredients.setInput((Class)FluidStack.class, (Object)this.entryRaw.getInput());
        ingredients.setOutput((Class)FluidStack.class, (Object)this.entryRaw.getOutput());
    }
}
