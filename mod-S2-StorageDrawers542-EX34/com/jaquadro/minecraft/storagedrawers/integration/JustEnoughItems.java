// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.integration;

import java.util.HashSet;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import mezz.jei.api.IJeiRuntime;
import java.util.Iterator;
import mezz.jei.api.recipe.IRecipeHandler;
import com.jaquadro.minecraft.storagedrawers.integration.jei.TemplateRecipeHandler;
import com.jaquadro.minecraft.storagedrawers.integration.jei.TemplateRecipeWrapper;
import com.jaquadro.minecraft.storagedrawers.core.recipe.TemplateRecipe;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IItemBlacklist;
import net.minecraft.item.ItemStack;
import java.util.Set;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;
import com.jaquadro.minecraft.chameleon.integration.IntegrationModule;

@JEIPlugin
public class JustEnoughItems extends IntegrationModule implements IModPlugin
{
    private static final String MOD_ID = "JEI";
    private static Set<ItemStack> pendingHide;
    private static IItemBlacklist blacklist;
    
    public String getModID() {
        return "JEI";
    }
    
    public void init() throws Throwable {
    }
    
    public void postInit() {
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
    }
    
    public void register(final IModRegistry registry) {
        final TemplateRecipeWrapper templateWrapper = new TemplateRecipeWrapper(new TemplateRecipe(), registry.getJeiHelpers());
        final TemplateRecipeHandler templateHandler = new TemplateRecipeHandler(templateWrapper);
        registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)templateHandler });
        JustEnoughItems.blacklist = registry.getJeiHelpers().getItemBlacklist();
        for (final ItemStack stack : JustEnoughItems.pendingHide) {
            JustEnoughItems.blacklist.addItemToBlacklist(stack);
        }
        JustEnoughItems.pendingHide.clear();
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
    }
    
    private static void hideItem(final ItemStack stack) {
        JustEnoughItems.blacklist.addItemToBlacklist(stack);
    }
    
    public static void hideBlock(final String blockResource) {
        final Block block = Block.func_149684_b(blockResource);
        if (block != null) {
            final ItemStack stack = new ItemStack(Item.func_150898_a(block), 1, 32767);
            if (JustEnoughItems.blacklist != null) {
                hideItem(stack);
            }
            else {
                JustEnoughItems.pendingHide.add(stack);
            }
        }
    }
    
    static {
        JustEnoughItems.pendingHide = new HashSet<ItemStack>();
    }
}
