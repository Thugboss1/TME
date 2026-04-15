// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.machineproduce;

import java.util.List;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import mezz.jei.api.recipe.IRecipeWrapper;

public class MachineProduceWrapper implements IRecipeWrapper
{
    private Block block;
    private ItemStack output;
    
    public MachineProduceWrapper(final Block block, final ItemStack output) {
        this.block = block;
        this.output = output;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)new ItemStack(this.block));
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return null;
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return false;
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public ItemStack getOutput() {
        return this.output;
    }
}
