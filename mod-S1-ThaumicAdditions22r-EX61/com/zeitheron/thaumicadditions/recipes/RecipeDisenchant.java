// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.recipes;

import java.util.Iterator;
import java.lang.reflect.Field;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import com.zeitheron.hammercore.utils.ReflectionUtil;
import net.minecraft.inventory.Container;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.enchantment.Enchantment;
import java.util.Map;
import net.minecraft.enchantment.EnchantmentHelper;
import com.zeitheron.thaumicadditions.items.ItemDisenchantingFabric;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeDisenchant extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack enchantedItem = ItemStack.field_190927_a;
        boolean fabric = false;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ItemDisenchantingFabric) {
                    if (fabric) {
                        return ItemStack.field_190927_a;
                    }
                    fabric = true;
                }
                else if (stack.func_77948_v()) {
                    if (!enchantedItem.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    enchantedItem = stack;
                }
            }
        }
        if (fabric && !enchantedItem.func_190926_b()) {
            final ItemStack di = enchantedItem.func_77946_l().func_77979_a(1);
            final Map<Enchantment, Integer> ench = EnchantmentHelper.func_82781_a(di);
            if (di.func_77942_o()) {
                di.func_77978_p().func_82580_o("ench");
            }
            return di;
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        ItemStack enchantedItem = ItemStack.field_190927_a;
        boolean fabric = false;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ItemDisenchantingFabric) {
                    if (fabric) {
                        return false;
                    }
                    fabric = true;
                }
                else if (stack.func_77948_v()) {
                    if (!enchantedItem.func_190926_b()) {
                        return false;
                    }
                    enchantedItem = stack;
                }
            }
        }
        return !enchantedItem.func_190926_b() && fabric;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        ItemStack enchantedItem = ItemStack.field_190927_a;
        boolean fabric = false;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ItemDisenchantingFabric) {
                    if (fabric) {
                        return (NonNullList<ItemStack>)super.func_179532_b(inv);
                    }
                    fabric = true;
                }
                else if (stack.func_77948_v()) {
                    if (!enchantedItem.func_190926_b()) {
                        return (NonNullList<ItemStack>)super.func_179532_b(inv);
                    }
                    enchantedItem = stack;
                }
            }
        }
        if (fabric && !enchantedItem.func_190926_b()) {
            final ItemStack di = enchantedItem.func_77946_l().func_77979_a(1);
            final Map<Enchantment, Integer> ench = EnchantmentHelper.func_82781_a(di);
            if (di.func_77942_o()) {
                di.func_77978_p().func_82580_o("ench");
            }
            EntityPlayer crafter = null;
            final Field f = ReflectionUtil.getField((Class)InventoryCrafting.class, (Class)Container.class);
            if (f != null) {
                f.setAccessible(true);
                try {
                    final Container ctr = Container.class.cast(f.get(inv));
                    for (final Slot s : ctr.field_75151_b) {
                        if (s.field_75224_c instanceof InventoryPlayer) {
                            crafter = ((InventoryPlayer)s.field_75224_c).field_70458_d;
                            break;
                        }
                    }
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
            if (crafter != null && !crafter.field_70170_p.field_72995_K) {
                int xp = 0;
                for (final Enchantment e2 : ench.keySet()) {
                    final int lvl = ench.get(e2);
                    float prog = 50.0f * (lvl - e2.func_77319_d()) / (e2.func_77325_b() - e2.func_77319_d());
                    prog /= e2.func_77324_c().func_185270_a();
                    xp += (int)prog;
                }
                while (xp > 0) {
                    final int expValue = Math.min(xp, 5);
                    crafter.field_70170_p.func_72838_d((Entity)new EntityXPOrb(crafter.field_70170_p, crafter.field_70165_t + crafter.field_70130_N / 2.0f, crafter.field_70163_u, crafter.field_70161_v + crafter.field_70130_N / 2.0f, expValue));
                    xp -= expValue;
                }
            }
        }
        return (NonNullList<ItemStack>)super.func_179532_b(inv);
    }
    
    public boolean func_192399_d() {
        return true;
    }
}
