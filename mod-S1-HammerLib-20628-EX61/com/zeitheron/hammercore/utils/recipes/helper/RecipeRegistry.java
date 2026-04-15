// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.recipes.helper;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import com.zeitheron.hammercore.internal.SimpleRegistration;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.block.Block;
import net.minecraftforge.oredict.OreDictionary;
import java.util.HashSet;
import java.util.Collection;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.Item;
import net.minecraft.potion.PotionType;
import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import java.util.HashMap;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.Enchantment;
import java.util.ArrayList;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;

public abstract class RecipeRegistry
{
    protected List<IRecipe> recipes;
    
    public RecipeRegistry() {
        this.recipes = new ArrayList<IRecipe>();
    }
    
    public abstract void crafting();
    
    public void smelting() {
    }
    
    @Deprecated
    public void oredict() {
    }
    
    public static ItemStack enchantedBook(final Enchantment ench, final int lvl) {
        final ItemStack book = new ItemStack(Items.field_151134_bR);
        final Map<Enchantment, Integer> enchs = new HashMap<Enchantment, Integer>();
        enchs.put(ench, lvl);
        EnchantmentHelper.func_82782_a((Map)enchs, book);
        return book;
    }
    
    public static ItemStack potionItemNormal(final PotionType... types) {
        final ItemStack po = new ItemStack((Item)Items.field_151068_bn);
        for (final PotionType type : types) {
            PotionUtils.func_185188_a(po, type);
        }
        return po;
    }
    
    public static ItemStack potionItemSplash(final PotionType... types) {
        final ItemStack po = new ItemStack((Item)Items.field_185155_bH);
        for (final PotionType type : types) {
            PotionUtils.func_185188_a(po, type);
        }
        return po;
    }
    
    public static ItemStack potionItemLingering(final PotionType... types) {
        final ItemStack po = new ItemStack((Item)Items.field_185156_bI);
        for (final PotionType type : types) {
            PotionUtils.func_185188_a(po, type);
        }
        return po;
    }
    
    public Collection<IRecipe> collect() {
        this.recipes = new ArrayList<IRecipe>();
        this.crafting();
        final HashSet<IRecipe> recipes = new HashSet<IRecipe>(this.recipes);
        this.recipes = null;
        return recipes;
    }
    
    protected void smelting(final ItemStack in, final ItemStack out) {
        this.smelting(in, out, 0.0f);
    }
    
    protected void oredict(final String od, final Item i) {
        OreDictionary.registerOre(od, i);
    }
    
    protected void oredict(final String od, final Block b) {
        OreDictionary.registerOre(od, b);
    }
    
    protected void oredict(final String od, final ItemStack s) {
        OreDictionary.registerOre(od, s);
    }
    
    protected void smelting(final Item in, final ItemStack out, final float xp) {
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack(in), out, xp);
    }
    
    protected void smelting(final ItemStack in, final ItemStack out, final float xp) {
        FurnaceRecipes.func_77602_a().func_151394_a(in, out, xp);
    }
    
    protected IRecipe shaped(final ItemStack out, final Object... recipeComponents) {
        return this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(out, recipeComponents));
    }
    
    protected IRecipe shaped(final Item out, final Object... recipeComponents) {
        return this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack(out), recipeComponents));
    }
    
    protected IRecipe shaped(final Block out, final Object... recipeComponents) {
        return this.recipe((IRecipe)SimpleRegistration.parseShapedRecipe(new ItemStack(out), recipeComponents));
    }
    
    protected IRecipe shapeless(final ItemStack out, final Object... recipeComponents) {
        return this.recipe((IRecipe)SimpleRegistration.parseShapelessRecipe(out, recipeComponents));
    }
    
    protected IRecipe shapeless(final Item out, final Object... recipeComponents) {
        return this.recipe((IRecipe)SimpleRegistration.parseShapelessRecipe(new ItemStack(out), recipeComponents));
    }
    
    protected IRecipe shapeless(final Block out, final Object... recipeComponents) {
        return this.recipe((IRecipe)SimpleRegistration.parseShapelessRecipe(new ItemStack(out), recipeComponents));
    }
    
    protected String getMod() {
        final RegisterRecipes a = this.getClass().getAnnotation(RegisterRecipes.class);
        return (a != null) ? a.modid() : "unknown";
    }
    
    public ModContainer getOwner() {
        return Loader.instance().getIndexedModList().get(this.getMod());
    }
    
    protected IRecipe recipe(IRecipe recipe) {
        if (recipe.getRegistryName() == null) {
            recipe = (IRecipe)recipe.setRegistryName(new ResourceLocation("hammercore", this.getMod() + "_" + this.getClass().getSimpleName() + "." + this.recipes.size()));
        }
        this.recipes.add(recipe);
        return recipe;
    }
}
