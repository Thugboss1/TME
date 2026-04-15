// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.petrifiedgen;

import java.util.List;
import java.awt.Color;
import com.buuz135.industrial.tile.generator.PetrifiedFuelGeneratorTile;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class PetrifiedBurnTimeWrapper implements IRecipeWrapper
{
    private ItemStack stack;
    private int burnTime;
    
    public PetrifiedBurnTimeWrapper(final ItemStack stack, final int burnTime) {
        this.stack = stack;
        this.burnTime = burnTime;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)this.stack);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        minecraft.field_71466_p.func_78276_b("Power: " + PetrifiedFuelGeneratorTile.getEnergy(this.burnTime) + " RF/tick", 24, 8, Color.gray.getRGB());
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return null;
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return false;
    }
    
    public ItemStack getStack() {
        return this.stack;
    }
    
    public int getBurnTime() {
        return this.burnTime;
    }
}
