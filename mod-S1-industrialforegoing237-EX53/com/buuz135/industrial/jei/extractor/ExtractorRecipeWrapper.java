// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.extractor;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import com.buuz135.industrial.api.extractor.ExtractorEntry;
import mezz.jei.api.recipe.IRecipeWrapper;

public class ExtractorRecipeWrapper implements IRecipeWrapper
{
    public final ExtractorEntry extractorEntry;
    
    public ExtractorRecipeWrapper(final ExtractorEntry extractorEntry) {
        this.extractorEntry = extractorEntry;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)this.extractorEntry.getItemStack());
        ingredients.setOutput((Class)FluidStack.class, (Object)this.extractorEntry.getFluidStack());
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_GRAY + "Production: ", 80, 6, 16777215);
        minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_GRAY + "" + this.extractorEntry.getFluidStack().amount + "mb/5ticks", 80, 6 + (minecraft.field_71466_p.field_78288_b + 2) * 1, 16777215);
        minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_GRAY + "Average: ", 80, 6 + (minecraft.field_71466_p.field_78288_b + 2) * 2, 16777215);
        minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_GRAY + "" + (int)(8.0f / this.extractorEntry.getBreakChance()) * this.extractorEntry.getFluidStack().amount + "mb", 80, 6 + (minecraft.field_71466_p.field_78288_b + 2) * 3, 16777215);
    }
}
