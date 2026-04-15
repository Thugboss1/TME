// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.recipes;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import com.zuxelus.energycontrol.tileentities.TileEntityKitAssembler;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;

public class KitAssemblerRecipe implements IRecipe
{
    private static List<KitAssemblerRecipe> recipes;
    private ResourceLocation id;
    public final Ingredient input1;
    public final Ingredient input2;
    public final Ingredient input3;
    public final int count1;
    public final int count2;
    public final int count3;
    public final ItemStack output;
    public final int time;
    
    public KitAssemblerRecipe(final Ingredient input1, final int count1, final Ingredient input2, final int count2, final Ingredient input3, final int count3, final ItemStack output, final int time) {
        this.input1 = input1;
        this.count1 = count1;
        this.input2 = input2;
        this.count2 = count2;
        this.input3 = input3;
        this.count3 = count3;
        this.output = output;
        this.time = time;
    }
    
    public KitAssemblerRecipe(final ItemStack stack1, final ItemStack stack2, final ItemStack stack3, final ItemStack result, final int time) {
        this.input1 = Ingredient.func_193369_a(new ItemStack[] { stack1 });
        this.count1 = stack1.func_190916_E();
        this.input2 = Ingredient.func_193369_a(new ItemStack[] { stack2 });
        this.count2 = stack2.func_190916_E();
        this.input3 = Ingredient.func_193369_a(new ItemStack[] { stack3 });
        this.count3 = stack3.func_190916_E();
        this.output = result;
        this.time = time;
    }
    
    public boolean isSuitable(final TileEntityKitAssembler te) {
        return this.isSuitable(te.func_70301_a(1), te.func_70301_a(2), te.func_70301_a(3), te.func_70301_a(4));
    }
    
    public boolean isSuitable(final ItemStack stack1, final ItemStack stack2, final ItemStack stack3, final ItemStack result) {
        if (stack1.func_190926_b() || stack1.func_190916_E() < this.count1 || !this.input1.test((Object)stack1)) {
            return false;
        }
        if (stack2.func_190926_b() || stack2.func_190916_E() < this.count2 || !this.input2.test((Object)stack2)) {
            return false;
        }
        if (stack3.func_190926_b() || stack3.func_190916_E() < this.count3 || !this.input3.test((Object)stack3)) {
            return false;
        }
        if (!result.func_190926_b()) {
            if (!result.func_77969_a(this.output)) {
                return false;
            }
            if (result.func_190916_E() + this.output.func_190916_E() > result.func_77976_d()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        return false;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        return this.output;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return true;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<Ingredient> func_192400_c() {
        return (NonNullList<Ingredient>)NonNullList.func_193580_a((Object)Ingredient.field_193370_a, (Object[])new Ingredient[] { this.input1, this.input2, this.input3 });
    }
    
    public ResourceLocation getRegistryName() {
        return this.id;
    }
    
    public IRecipe setRegistryName(final ResourceLocation id) {
        this.id = id;
        addRecipe(this);
        return (IRecipe)this;
    }
    
    public Class<IRecipe> getRegistryType() {
        return IRecipe.class;
    }
    
    public static void addRecipe(final KitAssemblerRecipe recipe) {
        KitAssemblerRecipe.recipes.add(recipe);
    }
    
    public static void removeRecipe(final ItemStack stack1, final ItemStack stack2, final ItemStack stack3, final ItemStack result) {
        for (final KitAssemblerRecipe recipe : KitAssemblerRecipe.recipes) {
            if (recipe.isSuitable(stack1, stack2, stack3, result)) {
                KitAssemblerRecipe.recipes.remove(recipe);
            }
        }
    }
    
    public static List<KitAssemblerRecipe> getRecipes() {
        return KitAssemblerRecipe.recipes;
    }
    
    public static KitAssemblerRecipe findRecipe(final TileEntityKitAssembler te) {
        for (final KitAssemblerRecipe recipe : KitAssemblerRecipe.recipes) {
            if (recipe.isSuitable(te)) {
                return recipe;
            }
        }
        return null;
    }
    
    static {
        KitAssemblerRecipe.recipes = new ArrayList<KitAssemblerRecipe>();
    }
}
