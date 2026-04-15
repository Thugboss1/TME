// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.integration;

import net.minecraft.client.Minecraft;
import net.minecraft.util.StringUtils;
import mezz.jei.api.gui.IRecipeLayoutDrawable;
import javax.annotation.Nullable;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.config.KeyBindings;
import java.util.Iterator;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Collection;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.LinkedList;
import mezz.jei.api.recipe.IFocus;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;

public class JeiHelper
{
    public static boolean jeiAvailable() {
        return ModHelperBC.isJEIInstalled && checkJEIRuntime();
    }
    
    @Optional.Method(modid = "jei")
    public static boolean checkJEIRuntime() {
        return BCJEIPlugin.jeiRuntime != null;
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
        final IRecipeRegistry registry = BCJEIPlugin.jeiRuntime.getRecipeRegistry();
        final List<IRecipeCategory> categories = new LinkedList<IRecipeCategory>(registry.getRecipeCategories(registry.createFocus(IFocus.Mode.OUTPUT, (Object)result)));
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
    
    public static void openJEIRecipe(final ItemStack stack, final boolean usage) {
        if (jeiAvailable()) {
            openJEIRecipeInternal(stack, usage);
        }
    }
    
    @Optional.Method(modid = "jei")
    private static void openJEIRecipeInternal(final ItemStack stack, final boolean usage) {
        if (checkJEIRuntime()) {
            final IFocus f = BCJEIPlugin.jeiRuntime.getRecipeRegistry().createFocus(usage ? IFocus.Mode.INPUT : IFocus.Mode.OUTPUT, (Object)stack);
            BCJEIPlugin.jeiRuntime.getRecipesGui().show(f);
        }
    }
    
    public static int getRecipeKey(final boolean usage) {
        if (jeiAvailable()) {
            return getRecipeKeyInternal(usage);
        }
        return -1;
    }
    
    @Optional.Method(modid = "jei")
    private static int getRecipeKeyInternal(final boolean usage) {
        try {
            return usage ? KeyBindings.showUses.func_151463_i() : KeyBindings.showRecipe.func_151463_i();
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return 1;
        }
    }
    
    @Nullable
    public static ItemStack getPanelItemUnderMouse() {
        if (!jeiAvailable()) {
            return null;
        }
        final Object ingredient = BCJEIPlugin.jeiRuntime.getIngredientListOverlay().getIngredientUnderMouse();
        if (ingredient == null) {
            return null;
        }
        final IIngredientHelper helper = BCJEIPlugin.ingredientRegistry.getIngredientHelper(ingredient);
        return helper.cheatIngredient(ingredient, false);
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
            final IFocus<?> f = (IFocus<?>)BCJEIPlugin.jeiRuntime.getRecipeRegistry().createFocus(IFocus.Mode.OUTPUT, (Object)result);
            this.recipeLayout = BCJEIPlugin.jeiRuntime.getRecipeRegistry().createRecipeLayoutDrawable(category, wrapper, (IFocus)f);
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
            this.recipeLayout.drawRecipe(mc, mouseX, mouseY);
        }
        
        @Override
        public void renderOverlay(final Minecraft mc, final int mouseX, final int mouseY) {
            this.recipeLayout.drawOverlays(mc, mouseX, mouseY);
        }
        
        @Override
        public boolean handleRecipeClick(final Minecraft minecraft, final int mouseX, final int mouseY, final boolean usage) {
            final Object clicked = this.recipeLayout.getIngredientUnderMouse(mouseX, mouseY);
            if (clicked != null) {
                final IFocus f = BCJEIPlugin.jeiRuntime.getRecipeRegistry().createFocus(usage ? IFocus.Mode.INPUT : IFocus.Mode.OUTPUT, clicked);
                BCJEIPlugin.jeiRuntime.getRecipesGui().show(f);
            }
            return false;
        }
        
        @Override
        public String getTitle() {
            return this.title;
        }
        
        @Nullable
        @Override
        public Object getIngredientUnderMouse(final int mouseX, final int mouseY) {
            return this.recipeLayout.getIngredientUnderMouse(mouseX, mouseY);
        }
    }
}
