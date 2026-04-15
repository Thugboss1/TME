// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.jei;

import net.minecraft.client.resources.I18n;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.init.ModItems;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.recipe.IRecipeCategory;

public class KitAssemblerRecipeCategory implements IRecipeCategory<KitAssemblerRecipeWrapper>
{
    public static final String id = "energycontrol:kit_assembler";
    public static final ResourceLocation texture;
    private static final String title;
    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawableStatic arrow;
    private final IDrawableAnimated animatedarrow;
    
    public KitAssemblerRecipeCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createDrawable(KitAssemblerRecipeCategory.texture, 28, 16, 144, 54);
        this.icon = guiHelper.createDrawableIngredient((Object)new ItemStack(ModItems.blockKitAssembler));
        this.arrow = guiHelper.createDrawable(KitAssemblerRecipeCategory.texture, 176, 0, 24, 17);
        this.animatedarrow = guiHelper.createAnimatedDrawable(this.arrow, 24, IDrawableAnimated.StartDirection.LEFT, false);
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public IDrawable getIcon() {
        return this.icon;
    }
    
    public String getTitle() {
        return KitAssemblerRecipeCategory.title;
    }
    
    public String getUid() {
        return "energycontrol:kit_assembler";
    }
    
    public String getModName() {
        return "Energy Control";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final KitAssemblerRecipeWrapper wrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup stacks = recipeLayout.getItemStacks();
        stacks.init(0, true, 33, 0);
        stacks.init(1, true, 33, 18);
        stacks.init(2, true, 33, 36);
        stacks.init(3, false, 92, 18);
        stacks.set(0, (List)wrapper.getInputList(1));
        stacks.set(1, (List)wrapper.getInputList(2));
        stacks.set(2, (List)wrapper.getInputList(3));
        stacks.set(3, wrapper.getOutput());
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.animatedarrow.draw(minecraft, 57, 19);
    }
    
    static {
        texture = new ResourceLocation("energycontrol", "textures/gui/gui_kit_assembler.png");
        title = I18n.func_135052_a("tile.kit_assembler.name", new Object[0]);
    }
}
