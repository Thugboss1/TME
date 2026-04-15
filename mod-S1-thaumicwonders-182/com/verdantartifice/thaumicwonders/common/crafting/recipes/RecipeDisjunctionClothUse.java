// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.crafting.recipes;

import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeDisjunctionClothUse extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public RecipeDisjunctionClothUse() {
        this.setRegistryName("thaumicwonders", "disenchant");
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting inv, @Nonnull final World worldIn) {
        return matches((IInventory)inv);
    }
    
    public static boolean matches(@Nonnull final IInventory inv) {
        boolean foundCloth = false;
        boolean foundTarget = false;
        for (int index = 0; index < inv.func_70302_i_(); ++index) {
            final ItemStack stack = inv.func_70301_a(index);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() == ItemsTW.DISJUNCTION_CLOTH && !foundCloth) {
                    foundCloth = true;
                }
                else {
                    if (stack.func_77973_b() == ItemsTW.DISJUNCTION_CLOTH || foundTarget || !stack.func_77948_v()) {
                        return false;
                    }
                    foundTarget = true;
                }
            }
        }
        return foundCloth && foundTarget;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
        ItemStack stackToDisenchant = ItemStack.field_190927_a;
        for (int index = 0; index < inv.func_70302_i_(); ++index) {
            final ItemStack stack = inv.func_70301_a(index);
            if (!stack.func_190926_b() && stack.func_77973_b() != ItemsTW.DISJUNCTION_CLOTH && stack.func_77948_v()) {
                stackToDisenchant = stack.func_77946_l();
                break;
            }
        }
        if (!stackToDisenchant.func_190926_b()) {
            stackToDisenchant.func_77978_p().func_82580_o("ench");
        }
        return stackToDisenchant;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 || height >= 2;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_192399_d() {
        return true;
    }
}
