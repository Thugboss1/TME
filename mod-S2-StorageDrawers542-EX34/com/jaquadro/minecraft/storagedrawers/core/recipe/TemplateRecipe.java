// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core.recipe;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import com.jaquadro.minecraft.storagedrawers.core.ModItems;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.jaquadro.minecraft.storagedrawers.item.ItemDrawers;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.crafting.IRecipe;

public class TemplateRecipe implements IRecipe
{
    private final Object[] input;
    
    public TemplateRecipe() {
        final List<ItemStack> stick = (List<ItemStack>)OreDictionary.getOres("stickWood");
        final List<ItemStack> drawer = (List<ItemStack>)OreDictionary.getOres("drawerBasic");
        this.input = new Object[] { stick, stick, stick, stick, drawer, stick, stick, stick, stick };
    }
    
    public boolean func_77569_a(final InventoryCrafting inventory, final World world) {
        return !this.func_77572_b(inventory).func_190926_b();
    }
    
    @Nonnull
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        final List<ItemStack> sticks = (List<ItemStack>)OreDictionary.getOres("stickWood");
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 3; ++col) {
                if (row != 1 || col != 1) {
                    final ItemStack stack = inventory.func_70463_b(col, row);
                    if (stack.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    boolean match = false;
                    for (final ItemStack comp : sticks) {
                        if (comp != null && comp.func_77969_a(stack)) {
                            match = true;
                        }
                    }
                    if (!match) {
                        return ItemStack.field_190927_a;
                    }
                }
            }
        }
        final ItemStack center = inventory.func_70463_b(1, 1);
        if (center.func_190926_b() || !(center.func_77973_b() instanceof ItemDrawers)) {
            return ItemStack.field_190927_a;
        }
        if (center.func_77978_p() != null && center.func_77978_p().func_74764_b("tile")) {
            return ItemStack.field_190927_a;
        }
        return this.func_77571_b();
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 3 && height >= 3;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return new ItemStack(ModItems.upgradeTemplate, 2);
    }
    
    @Nonnull
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
    
    public Object[] getInput() {
        return this.input;
    }
    
    public IRecipe setRegistryName(final ResourceLocation name) {
        return null;
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return null;
    }
    
    public Class<IRecipe> getRegistryType() {
        return null;
    }
}
