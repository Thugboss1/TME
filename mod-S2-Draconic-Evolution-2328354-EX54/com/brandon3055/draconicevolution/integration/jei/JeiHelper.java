// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.jei;

import net.minecraft.client.Minecraft;
import net.minecraft.util.StringUtils;
import mezz.jei.api.gui.IRecipeLayoutDrawable;
import java.util.Iterator;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Collection;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import com.brandon3055.draconicevolution.integration.ModHelper;

public class JeiHelper
{
    public static boolean jeiAvailable() {
        return ModHelper.isJEIInstalled && checkJEDRuntime();
    }
    
    @Optional.Method(modid = "jei")
    public static boolean checkJEDRuntime() {
        return DEJEIPlugin.jeiRuntime != null;
    }
    
    public static List<IRecipeRenderer> getRecipeRenderers(final ItemStack result) {
        if (!jeiAvailable()) {
            return null;
        }
        return getRenderers(result);
    }
    
    @Optional.Method(modid = "jei")
    private static List<IRecipeRenderer> getRenderers(final ItemStack result) {
        final List<IRecipeRenderer> renderers = new ArrayList<IRecipeRenderer>();
        final IRecipeRegistry registry = DEJEIPlugin.jeiRuntime.getRecipeRegistry();
        final List<IRecipeCategory> categories = new LinkedList<IRecipeCategory>();
        categories.addAll(registry.getRecipeCategories(registry.createFocus(IFocus.Mode.OUTPUT, (Object)result)));
        for (final IRecipeCategory category : categories) {
            final List wrappers = registry.getRecipeWrappers(category, registry.createFocus(IFocus.Mode.OUTPUT, (Object)result));
            for (final Object wrapper : wrappers) {
                try {
                    renderers.add(new RecipeRenderer(category, (IRecipeWrapper)wrapper, result));
                }
                catch (final Throwable t) {
                    t.printStackTrace();
                }
            }
        }
        return renderers;
    }
    
    private static class RecipeRenderer implements IRecipeRenderer
    {
        private IRecipeLayoutDrawable recipeLayout;
        private int width;
        private int height;
        private int xPos;
        private int yPos;
        private String title;
        
        public RecipeRenderer(final IRecipeCategory category, final IRecipeWrapper wrapper, final ItemStack result) {
            this.xPos = 0;
            this.yPos = 0;
            final IFocus<?> f = (IFocus<?>)DEJEIPlugin.jeiRuntime.getRecipeRegistry().createFocus(IFocus.Mode.OUTPUT, (Object)result);
            this.recipeLayout = DEJEIPlugin.jeiRuntime.getRecipeRegistry().createRecipeLayoutDrawable(category, wrapper, (IFocus)f);
            this.width = category.getBackground().getWidth();
            this.height = category.getBackground().getHeight();
            this.title = category.getTitle();
            if (StringUtils.func_151246_b(this.title)) {
                this.title = "[Unknown Crafting Type]";
            }
        }
        
        @Override
        public int getWidth() {
            return this.width;
        }
        
        @Override
        public int getHeight() {
            return this.height;
        }
        
        @Override
        public void render(final Minecraft mc, final int xPos, final int yPos, final int mouseX, final int mouseY) {
            if (this.xPos != xPos || this.yPos != yPos) {
                this.xPos = xPos;
                this.yPos = yPos;
                this.recipeLayout.setPosition(xPos, yPos);
            }
            this.recipeLayout.draw(mc, mouseX, mouseY);
        }
        
        @Override
        public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
            final Object clicked = this.recipeLayout.getIngredientUnderMouse(mouseX, mouseY);
            if (clicked != null) {
                final IFocus f = DEJEIPlugin.jeiRuntime.getRecipeRegistry().createFocus((mouseButton == 0) ? IFocus.Mode.OUTPUT : IFocus.Mode.INPUT, clicked);
                DEJEIPlugin.jeiRuntime.getRecipesGui().show(f);
            }
            return false;
        }
        
        @Override
        public String getTitle() {
            return this.title;
        }
    }
}
