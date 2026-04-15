// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Iterator;
import net.minecraft.item.Item;
import ic2.jeiIntegration.recipe.crafting.AdvRecipeWrapper;
import ic2.core.util.ReflectionUtil;
import ic2.core.recipe.AdvRecipe;
import ic2.core.util.StackUtil;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.CraftingManager;
import ic2.api.item.IC2Items;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEICompat implements IModPlugin
{
    public void register(final IModRegistry registry) {
        if (!Config.shouldReplaceQuantum) {
            return;
        }
        final Item quantumSuit = IC2Items.getItem("quantum_chestplate").func_77973_b();
        for (final IRecipe recipe : CraftingManager.field_193380_a) {
            if (StackUtil.checkItemEquality(recipe.func_77571_b(), quantumSuit) && recipe.getClass().isAnonymousClass()) {
                final Class<? extends IRecipe> type = recipe.getClass();
                final IRecipeWrapper wrapped = (IRecipeWrapper)new AdvRecipeWrapper((AdvRecipe)ReflectionUtil.getFieldValue(ReflectionUtil.getField((Class)type, new String[] { "replacement" }), (Object)recipe));
                registry.handleRecipes((Class)type, r -> wrapped, "minecraft.crafting");
                break;
            }
        }
    }
}
