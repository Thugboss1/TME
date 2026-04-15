// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.recipes;

import java.util.Iterator;
import java.lang.reflect.Field;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeRemovePhantomInk extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        ItemStack phial = ItemStack.field_190927_a;
        ItemStack armor = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ItemArmor && stack.func_77942_o() && stack.func_77978_p().func_74767_n("TAR_PHANTOM")) {
                    if (!armor.func_190926_b()) {
                        return false;
                    }
                    armor = stack;
                }
                else {
                    if (stack.func_77973_b() != ItemsTC.phial || stack.func_77942_o()) {
                        return false;
                    }
                    if (!phial.func_190926_b()) {
                        return false;
                    }
                    phial = stack;
                }
            }
        }
        return !phial.func_190926_b() && !armor.func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack phial = ItemStack.field_190927_a;
        ItemStack armor = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ItemArmor && stack.func_77942_o() && stack.func_77978_p().func_74767_n("TAR_PHANTOM")) {
                    if (!armor.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    armor = stack;
                }
                else {
                    if (stack.func_77973_b() != ItemsTC.phial || stack.func_77942_o()) {
                        return ItemStack.field_190927_a;
                    }
                    if (!phial.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    phial = stack;
                }
            }
        }
        if (!phial.func_190926_b() && !armor.func_190926_b()) {
            final ItemStack cr = armor.func_77946_l();
            if (cr.func_77942_o()) {
                cr.func_77978_p().func_82580_o("TAR_PHANTOM");
                if (cr.func_77978_p().func_82582_d()) {
                    cr.func_77982_d((NBTTagCompound)null);
                }
            }
            return cr;
        }
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        Container inventory = null;
        try {
            final Field f = InventoryCrafting.class.getDeclaredFields()[3];
            f.setAccessible(true);
            inventory = (Container)f.get(inv);
        }
        catch (final Throwable t) {}
        if (inventory != null) {
            InventoryPlayer ip = null;
            for (final Slot slot : inventory.field_75151_b) {
                if (slot.field_75224_c instanceof InventoryPlayer) {
                    ip = (InventoryPlayer)slot.field_75224_c;
                    break;
                }
            }
            if (ip != null) {
                ip.func_70441_a(new ItemStack((Item)ItemsTAR.PHANTOM_INK_PHIAL));
            }
        }
        return (NonNullList<ItemStack>)super.func_179532_b(inv);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height > 1;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_192399_d() {
        return true;
    }
}
