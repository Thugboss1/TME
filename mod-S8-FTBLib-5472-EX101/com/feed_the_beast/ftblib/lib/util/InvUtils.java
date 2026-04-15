// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import net.minecraft.inventory.InventoryBasic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IContainerListener;
import com.feed_the_beast.ftblib.lib.ATHelper;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import java.util.HashSet;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Collections;
import java.util.Set;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import net.minecraft.inventory.IInventory;

public class InvUtils
{
    public static final IInventory EMPTY_INVENTORY;
    public static final Predicate<ItemStack> NO_FILTER;
    @GameRegistry.ObjectHolder("itemfilters:missing")
    public static Item missingItem;
    
    public static final ItemStack brokenItem(final String id) {
        if (InvUtils.missingItem != null) {
            final ItemStack stack = new ItemStack(InvUtils.missingItem);
            stack.func_77983_a("item", (NBTBase)new NBTTagString(id));
            return stack;
        }
        final ItemStack stack = new ItemStack(Blocks.field_180401_cv);
        stack.func_151001_c("Broken Item with ID " + id);
        return stack;
    }
    
    @Nullable
    public static NBTTagCompound nullIfEmpty(@Nullable final NBTTagCompound nbt) {
        return (nbt == null || nbt.func_82582_d()) ? null : nbt;
    }
    
    public static void dropItem(final World w, final double x, final double y, final double z, final double mx, final double my, final double mz, final ItemStack item, final int delay) {
        if (!item.func_190926_b()) {
            final EntityItem ei = new EntityItem(w, x, y, z, item.func_77946_l());
            ei.field_70159_w = mx;
            ei.field_70181_x = my;
            ei.field_70179_y = mz;
            ei.func_174867_a(delay);
            w.func_72838_d((Entity)ei);
        }
    }
    
    public static void dropItem(final World w, final double x, final double y, final double z, final ItemStack item, final int delay) {
        dropItem(w, x, y, z, w.field_73012_v.nextGaussian() * 0.07000000029802322, w.field_73012_v.nextFloat() * 0.05f, w.field_73012_v.nextGaussian() * 0.07000000029802322, item, delay);
    }
    
    public static void dropItem(final World w, final BlockPos pos, final ItemStack item, final int delay) {
        dropItem(w, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, item, delay);
    }
    
    public static void dropItem(final Entity e, final ItemStack item) {
        dropItem(e.field_70170_p, e.field_70165_t, e.field_70163_u, e.field_70161_v, item, 0);
    }
    
    public static void dropAllItems(final World world, final double x, final double y, final double z, final Iterable<ItemStack> items) {
        if (!world.field_72995_K) {
            for (final ItemStack item : items) {
                if (!item.func_190926_b()) {
                    dropItem(world, x, y, z, item, 10);
                }
            }
        }
    }
    
    public static void dropAllItems(final World world, final double x, final double y, final double z, @Nullable final IItemHandler itemHandler) {
        if (!world.field_72995_K && itemHandler != null && itemHandler.getSlots() > 0) {
            for (int i = 0; i < itemHandler.getSlots(); ++i) {
                final ItemStack item = itemHandler.getStackInSlot(i);
                if (!item.func_190926_b()) {
                    dropItem(world, x, y, z, item, 10);
                }
            }
        }
    }
    
    public static void transferItems(@Nullable final IItemHandler from, @Nullable final IItemHandler to, int amount, final Predicate<ItemStack> filter) {
        if (amount <= 0 || from == null || to == null) {
            return;
        }
        for (int i = 0; i < from.getSlots(); ++i) {
            final ItemStack extracted = from.extractItem(i, amount, true);
            if (!extracted.func_190926_b() && filter.test(extracted)) {
                final ItemStack inserted = ItemHandlerHelper.insertItem(to, extracted, false);
                final int s = extracted.func_190916_E() - inserted.func_190916_E();
                if (s > 0) {
                    from.extractItem(i, s, false);
                    amount -= s;
                    if (amount <= 0) {
                        return;
                    }
                }
            }
        }
    }
    
    public static void writeItemHandler(final NBTTagCompound nbt, final String key, final IItemHandlerModifiable itemHandler) {
        final NBTTagList list = new NBTTagList();
        for (int slots = itemHandler.getSlots(), i = 0; i < slots; ++i) {
            final ItemStack stack = itemHandler.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                final NBTTagCompound nbt2 = stack.serializeNBT();
                nbt2.func_74768_a("Slot", i);
                list.func_74742_a((NBTBase)nbt2);
            }
        }
        if (!list.func_82582_d()) {
            nbt.func_74782_a(key, (NBTBase)list);
        }
    }
    
    public static boolean stacksAreEqual(final ItemStack stackA, final ItemStack stackB) {
        return stackA.func_77973_b() == stackB.func_77973_b() && stackA.func_77960_j() == stackB.func_77960_j() && ItemStack.func_77970_a(stackA, stackB);
    }
    
    public static Set<String> getOreNames(@Nullable Set<String> l, final ItemStack is) {
        if (is.func_190926_b()) {
            return (l == null) ? Collections.emptySet() : l;
        }
        final int[] ai = OreDictionary.getOreIDs(is);
        if (ai.length > 0) {
            if (l == null) {
                l = new HashSet<String>(ai.length);
            }
            for (final int i : ai) {
                l.add(OreDictionary.getOreName(i));
            }
            return l;
        }
        return Collections.emptySet();
    }
    
    public static void forceUpdate(final Container container) {
        for (int i = 0; i < container.field_75151_b.size(); ++i) {
            final ItemStack itemstack = container.field_75151_b.get(i).func_75211_c();
            final ItemStack itemstack2 = itemstack.func_190926_b() ? ItemStack.field_190927_a : itemstack.func_77946_l();
            container.field_75153_a.set(i, (Object)itemstack2);
            for (final IContainerListener listener : ATHelper.getContainerListeners(container)) {
                listener.func_71111_a(container, i, itemstack2);
            }
        }
    }
    
    public static void forceUpdate(final EntityPlayer player) {
        forceUpdate(player.field_71069_bz);
    }
    
    static {
        EMPTY_INVENTORY = (IInventory)new InventoryBasic("[Null]", true, 0);
        NO_FILTER = (stack -> true);
    }
}
