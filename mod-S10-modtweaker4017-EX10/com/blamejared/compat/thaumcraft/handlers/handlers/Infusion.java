// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.handlers;

import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.item.ItemStack;
import thaumcraft.api.crafting.IThaumcraftRecipe;
import java.util.Map;
import thaumcraft.api.internal.CommonInternals;
import java.util.ArrayList;
import com.blamejared.mtlib.helpers.LogHelper;
import thaumcraft.api.ThaumcraftApi;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import net.minecraft.util.ResourceLocation;
import com.blamejared.ModTweaker;
import thaumcraft.api.crafting.InfusionRecipe;
import com.blamejared.compat.thaumcraft.handlers.ThaumCraft;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.item.IIngredient;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspectStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thaumcraft.Infusion")
@ZenRegister
@ModOnly("thaumcraft")
public class Infusion
{
    @ZenMethod
    public static void registerRecipe(final String name, final String research, final IItemStack output, final int instability, final CTAspectStack[] aspects, final IIngredient centralItem, final IIngredient[] recipe) {
        final InfusionRecipe infRecipe = new InfusionRecipe(research, (Object)InputHelper.toStack(output), instability, ThaumCraft.getAspects(aspects), InputHelper.toObject(centralItem), InputHelper.toObjects(recipe));
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(new ResourceLocation("thaumcraft", name), infRecipe));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    @ZenMethod
    public static void removeRecipe(final String recipeName) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(recipeName));
    }
    
    private static class Add extends BaseAction
    {
        private ResourceLocation resourceLocation;
        private InfusionRecipe recipe;
        
        public Add(final ResourceLocation resourceLocation, final InfusionRecipe recipe) {
            super("Infusion");
            this.resourceLocation = resourceLocation;
            this.recipe = recipe;
        }
        
        public void apply() {
            ThaumcraftApi.addInfusionCraftingRecipe(this.resourceLocation, this.recipe);
        }
        
        public String describe() {
            return "Adding infusion recipe for: " + this.recipe.recipeOutput;
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription(this.recipe.getRecipeOutput());
        }
    }
    
    private static class Remove extends BaseAction
    {
        private IItemStack output;
        private String recipeName;
        
        public Remove(final IItemStack output) {
            super("Infusion");
            this.output = output;
        }
        
        public Remove(final String recipeName) {
            super("Infusion");
            this.recipeName = recipeName;
        }
        
        public void apply() {
            final List<ResourceLocation> remove = new ArrayList<ResourceLocation>();
            for (final Map.Entry<ResourceLocation, IThaumcraftRecipe> entry : CommonInternals.craftingRecipeCatalog.entrySet()) {
                if (entry.getValue() instanceof InfusionRecipe) {
                    final InfusionRecipe recipe = (InfusionRecipe)entry.getValue();
                    if (this.output != null) {
                        if (!(recipe.getRecipeOutput() instanceof ItemStack)) {
                            continue;
                        }
                        final IItemStack recOutput = InputHelper.toIItemStack((ItemStack)recipe.getRecipeOutput());
                        if (!this.output.matches(recOutput)) {
                            continue;
                        }
                        remove.add(entry.getKey());
                    }
                    else {
                        if (this.recipeName == null || !entry.getKey().toString().equals(this.recipeName)) {
                            continue;
                        }
                        remove.add(entry.getKey());
                    }
                }
            }
            remove.forEach(CommonInternals.craftingRecipeCatalog::remove);
        }
        
        public String describe() {
            return "Removing Infusion recipe for:" + this.getRecipeInfo();
        }
        
        protected String getRecipeInfo() {
            if (this.output == null) {
                return this.recipeName;
            }
            return LogHelper.getStackDescription((IIngredient)this.output);
        }
    }
}
