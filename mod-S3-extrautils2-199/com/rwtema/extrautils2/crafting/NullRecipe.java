// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import javax.annotation.Nullable;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import com.rwtema.extrautils2.compatibility.RecipeCompat;

public class NullRecipe implements RecipeCompat
{
    public static final NullRecipe INSTANCE;
    
    private NullRecipe() {
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting inv, @Nonnull final World worldIn) {
        return false;
    }
    
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
        return StackHelper.empty();
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return false;
    }
    
    @Override
    public int func_77570_a() {
        return 9;
    }
    
    @Override
    public int getRecipeSize() {
        return 9;
    }
    
    public ItemStack func_77571_b() {
        return StackHelper.empty();
    }
    
    @Nonnull
    @Override
    public ItemStack[] getRemainingItemsBase(@Nonnull final InventoryCrafting inv) {
        return new ItemStack[0];
    }
    
    public IRecipe setRegistryName(final ResourceLocation name) {
        throw new IllegalStateException();
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        throw new IllegalStateException();
    }
    
    public Class<IRecipe> getRegistryType() {
        throw new IllegalStateException();
    }
    
    static {
        INSTANCE = new NullRecipe();
    }
}
