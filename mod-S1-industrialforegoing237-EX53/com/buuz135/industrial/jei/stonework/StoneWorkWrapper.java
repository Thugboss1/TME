// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.stonework;

import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.tile.world.MaterialStoneWorkFactoryTile;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class StoneWorkWrapper implements IRecipeWrapper
{
    private final List<MaterialStoneWorkFactoryTile.Mode> modes;
    private final ItemStack output;
    
    public StoneWorkWrapper(final List<MaterialStoneWorkFactoryTile.Mode> modes, final ItemStack output) {
        this.modes = modes;
        this.output = output;
        while (this.modes.size() < 4) {
            this.modes.add(MaterialStoneWorkFactoryTile.Mode.NONE);
        }
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)new ItemStack(Blocks.field_150347_e));
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        for (int i = 0; i < this.modes.size(); ++i) {
            ItemStackUtils.renderItemIntoGUI(this.modes.get(i).getItemStack(), 29 + i * 24, 5, 7);
        }
    }
    
    public List<MaterialStoneWorkFactoryTile.Mode> getModes() {
        return this.modes;
    }
    
    public ItemStack getOutput() {
        return this.output;
    }
}
