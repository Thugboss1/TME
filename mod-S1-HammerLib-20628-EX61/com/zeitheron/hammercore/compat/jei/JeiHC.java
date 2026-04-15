// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.compat.jei;

import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.Arrays;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.utils.classes.ClassWrapper;
import com.zeitheron.hammercore.client.gui.impl.smooth.GuiFurnaceSmooth;
import com.zeitheron.hammercore.client.gui.impl.smooth.GuiBrewingStandSmooth;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JeiHC implements IModPlugin, IJeiHelper
{
    private static Object KeyBinding_showRecipe;
    private static Object KeyBinding_showUses;
    IRecipeRegistry registry;
    IJeiRuntime runtime;
    
    public JeiHC() {
        Instance.JEIModifier = this;
    }
    
    public void onRuntimeAvailable(final IJeiRuntime runtime) {
        this.runtime = runtime;
        this.registry = runtime.getRecipeRegistry();
    }
    
    public void register(final IModRegistry reg) {
        reg.addRecipeClickArea((Class)GuiBrewingStandSmooth.class, 97, 16, 14, 30, new String[] { "minecraft.brewing" });
        reg.addRecipeClickArea((Class)GuiFurnaceSmooth.class, 78, 32, 28, 23, new String[] { "minecraft.smelting" });
        final ClassWrapper keyBindings = ClassWrapper.create("mezz.jei.config.KeyBindings");
        JeiHC.KeyBinding_showRecipe = keyBindings.findField("showRecipe").get();
        JeiHC.KeyBinding_showUses = keyBindings.findField("showUses").get();
    }
    
    public void addJEI(final Object recipe) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            if (recipe instanceof Consumer) {
                ((Consumer)recipe).accept(this.registry);
            }
            else {
                final String uid = null;
                final IRecipeWrapper w = this.registry.getRecipeWrapper(recipe, uid);
                this.registry.unhideRecipe(w, uid);
            }
        });
    }
    
    public void removeJEI(final Object recipe) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            if (recipe instanceof Consumer) {
                ((Consumer)recipe).accept(this.registry);
            }
            else {
                final String uid = null;
                final IRecipeWrapper w = this.registry.getRecipeWrapper(recipe, uid);
                this.registry.hideRecipe(w, uid);
            }
        });
    }
    
    public Object getKeybind_showRecipes() {
        return JeiHC.KeyBinding_showRecipe;
    }
    
    public Object getKeybind_showUses() {
        return JeiHC.KeyBinding_showUses;
    }
    
    public <T> void showRecipes(final T ingredient) {
        this.runtime.getRecipesGui().show(this.registry.createFocus(IFocus.Mode.OUTPUT, (Object)ingredient));
    }
    
    public <T> void showUses(final T ingredient) {
        this.runtime.getRecipesGui().show(this.registry.createFocus(IFocus.Mode.INPUT, (Object)ingredient));
    }
    
    public void showCategories(final String... uid) {
        this.runtime.getRecipesGui().showCategories((List)Arrays.asList(uid));
    }
    
    public ItemStack getSlotUnderMouseInJEI() {
        final Object mouse = this.runtime.getIngredientListOverlay().getIngredientUnderMouse();
        if (mouse == null || !(mouse instanceof ItemStack)) {
            return ItemStack.field_190927_a;
        }
        return (ItemStack)mouse;
    }
}
