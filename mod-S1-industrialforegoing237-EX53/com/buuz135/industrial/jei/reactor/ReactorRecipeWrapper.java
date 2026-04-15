// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.reactor;

import java.util.ArrayList;
import java.util.Arrays;
import com.buuz135.industrial.proxy.BlockRegistry;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class ReactorRecipeWrapper implements IRecipeWrapper
{
    private ItemStack stack;
    private Fluid fluid;
    private int amount;
    
    public ReactorRecipeWrapper(final ItemStack stack, final Fluid fluid, final int amount) {
        this.stack = stack;
        this.fluid = fluid;
        this.amount = amount;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)this.stack);
        ingredients.setOutput((Class)FluidStack.class, (Object)new FluidStack(this.fluid, this.amount));
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        if (mouseX >= 18 && mouseX <= 58) {
            return Arrays.asList("Efficiency", " Min: " + BlockRegistry.bioReactorBlock.getBaseAmount() + "mb/item", " Max: " + BlockRegistry.bioReactorBlock.getBaseAmount() * 2 + "mb/item");
        }
        return new ArrayList<String>();
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return false;
    }
}
