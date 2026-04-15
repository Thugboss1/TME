// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.handlers;

import thaumcraft.api.crafting.ShapelessArcaneRecipe;
import com.blamejared.mtlib.helpers.LogHelper;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.crafting.ShapedArcaneRecipe;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aspects.AspectList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraftforge.registries.GameData;
import net.minecraftforge.registries.RegistryManager;
import thaumcraft.api.crafting.IArcaneRecipe;
import net.minecraft.item.crafting.IRecipe;
import java.util.Map;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.ArrayList;
import com.blamejared.mtlib.utils.BaseAction;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.Ingredient;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.compat.thaumcraft.handlers.ThaumCraft;
import net.minecraft.util.ResourceLocation;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspectStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thaumcraft.ArcaneWorkbench")
@ZenRegister
@ModOnly("thaumcraft")
public class ArcaneWorkbench
{
    @ZenMethod
    public static void registerShapedRecipe(final String name, final String research, final int vis, final CTAspectStack[] aspectList, final IItemStack output, final IIngredient[][] input) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddShaped(new ResourceLocation("thaumcraft", name), research, vis, ThaumCraft.getAspects(aspectList), InputHelper.toStack(output), InputHelper.toShapedObjects(input)));
    }
    
    @ZenMethod
    public static void registerShapelessRecipe(final String name, final String research, final int vis, final CTAspectStack[] aspectList, final IItemStack output, final IIngredient[] input) {
        final NonNullList<Ingredient> list = (NonNullList<Ingredient>)NonNullList.func_191197_a(input.length, (Object)Ingredient.field_193370_a);
        for (int i = 0; i < input.length; ++i) {
            list.set(i, (Object)CraftTweakerMC.getIngredient(input[i]));
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddShapeless(new ResourceLocation("thaumcraft", name), research, vis, ThaumCraft.getAspects(aspectList), InputHelper.toStack(output), list));
    }
    
    @ZenMethod
    public static void removeRecipe(final String name) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(name));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(output));
    }
    
    public static class Remove extends BaseAction
    {
        private String name;
        private IItemStack output;
        
        public Remove(final String name) {
            super("ArcaneWorkbench");
            this.name = name;
        }
        
        public Remove(final IItemStack output) {
            super("ArcaneWorkbench");
            this.output = output;
        }
        
        public void apply() {
            final List<ResourceLocation> removed = new ArrayList<ResourceLocation>();
            for (final Map.Entry<ResourceLocation, IRecipe> entry : ForgeRegistries.RECIPES.getEntries()) {
                if (entry.getValue() instanceof IArcaneRecipe) {
                    if (this.name != null && !this.name.isEmpty() && entry.getKey().toString().equals(this.name)) {
                        removed.add(entry.getKey());
                    }
                    if (this.output == null || !this.output.matches(InputHelper.toIItemStack(entry.getValue().func_77571_b()))) {
                        continue;
                    }
                    removed.add(entry.getKey());
                }
            }
            removed.forEach(RegistryManager.ACTIVE.getRegistry(GameData.RECIPES)::remove);
        }
    }
    
    public static class AddShaped extends BaseAction
    {
        private ResourceLocation location;
        private String research;
        private int vis;
        private AspectList list;
        private ItemStack output;
        private Object[] shaped;
        
        public AddShaped(final ResourceLocation location, final String research, final int vis, final AspectList list, final ItemStack output, final Object[] shaped) {
            super("ArcaneWorkbench");
            this.location = location;
            this.research = research;
            this.vis = vis;
            this.list = list;
            this.output = output;
            this.shaped = shaped;
        }
        
        public void apply() {
            ThaumcraftApi.addArcaneCraftingRecipe(this.location, (IArcaneRecipe)new ShapedArcaneRecipe(this.location, this.research, this.vis, this.list, this.output, this.shaped));
        }
        
        public String describe() {
            return "Adding shaped recipe for ArcaneWorkbench with name: " + this.location + " with output: " + LogHelper.getStackDescription((Object)this.output);
        }
    }
    
    public static class AddShapeless extends BaseAction
    {
        private ResourceLocation location;
        private String research;
        private int vis;
        private AspectList list;
        private ItemStack output;
        private NonNullList<Ingredient> shapeless;
        
        public AddShapeless(final ResourceLocation location, final String research, final int vis, final AspectList list, final ItemStack output, final NonNullList<Ingredient> shapeless) {
            super("ArcaneWorkbench");
            this.location = location;
            this.research = research;
            this.vis = vis;
            this.list = list;
            this.output = output;
            this.shapeless = shapeless;
        }
        
        public void apply() {
            ThaumcraftApi.addArcaneCraftingRecipe(this.location, (IArcaneRecipe)new ShapelessArcaneRecipe(this.location, this.research, this.vis, this.list, (NonNullList)this.shapeless, this.output));
        }
        
        public String describe() {
            return "Adding shapeless recipe for ArcaneWorkbench with name: " + this.location + " with output: " + LogHelper.getStackDescription((Object)this.output);
        }
    }
}
