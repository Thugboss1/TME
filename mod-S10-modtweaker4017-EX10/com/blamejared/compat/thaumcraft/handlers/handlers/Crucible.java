// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.handlers;

import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import thaumcraft.api.crafting.IThaumcraftRecipe;
import java.util.Map;
import thaumcraft.api.internal.CommonInternals;
import java.util.ArrayList;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.crafting.CrucibleRecipe;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.compat.thaumcraft.handlers.ThaumCraft;
import com.blamejared.mtlib.helpers.InputHelper;
import net.minecraft.util.ResourceLocation;
import com.blamejared.ModTweaker;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspectStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thaumcraft.Crucible")
@ZenRegister
@ModOnly("thaumcraft")
public class Crucible
{
    @ZenMethod
    public static void registerRecipe(final String name, final String researchKey, final IItemStack output, final IIngredient input, final CTAspectStack[] aspects) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(new ResourceLocation("thaumcraft", name), researchKey, InputHelper.toStack(output), InputHelper.toObject(input), ThaumCraft.getAspects(aspects)));
    }
    
    @ZenMethod
    public static void removeRecipe(final String name) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(name));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    public static class Add extends BaseAction
    {
        private ResourceLocation name;
        private String research;
        private ItemStack output;
        private Object input;
        private AspectList aspects;
        
        public Add(final ResourceLocation name1, final String research, final ItemStack output, final Object input, final AspectList aspects) {
            super("Crucible");
            this.name = name1;
            this.research = research;
            this.output = output;
            this.input = input;
            this.aspects = aspects;
        }
        
        public void apply() {
            ThaumcraftApi.addCrucibleRecipe(this.name, new CrucibleRecipe(this.research, this.output, this.input, this.aspects));
        }
    }
    
    public static class Remove extends BaseAction
    {
        private String name;
        private IItemStack output;
        
        protected Remove(final String name) {
            super("Crucible");
            this.name = name;
        }
        
        protected Remove(final IItemStack output) {
            super("Crucible");
            this.output = output;
        }
        
        public void apply() {
            final List<ResourceLocation> toRemove = new ArrayList<ResourceLocation>();
            for (final Map.Entry<ResourceLocation, IThaumcraftRecipe> entry : CommonInternals.craftingRecipeCatalog.entrySet()) {
                if (entry.getValue() instanceof CrucibleRecipe) {
                    if (this.name != null && !this.name.isEmpty() && entry.getKey().toString().equals(this.name)) {
                        toRemove.add(entry.getKey());
                    }
                    if (this.output.isEmpty() || !this.output.matches(InputHelper.toIItemStack(((CrucibleRecipe)entry.getValue()).getRecipeOutput()))) {
                        continue;
                    }
                    toRemove.add(entry.getKey());
                }
            }
            toRemove.forEach(CommonInternals.craftingRecipeCatalog::remove);
        }
    }
}
