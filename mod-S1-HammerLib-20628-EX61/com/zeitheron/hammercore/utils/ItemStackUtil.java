// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import com.zeitheron.hammercore.utils.inventory.InventoryDummy;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Arrays;
import net.minecraft.nbt.NBTTagCompound;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemStackUtil
{
    public static void setItem(final ItemStack stack, final Item newItem) {
        stack.field_151002_e = newItem;
    }
    
    public static ItemStack cycleItemStack(final Object input) {
        ItemStack it = ItemStack.field_190927_a;
        if (input instanceof ItemStack) {
            it = (ItemStack)input;
            if (it.func_77960_j() == 32767 && it.func_77973_b().func_77614_k()) {
                final NonNullList<ItemStack> q2 = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                it.func_77973_b().func_150895_a(it.func_77973_b().func_77640_w(), (NonNullList)q2);
                if (q2 != null && q2.size() > 0) {
                    final int md = (int)(System.currentTimeMillis() / 1000L % q2.size());
                    final ItemStack it2 = new ItemStack(it.func_77973_b(), 1, md);
                    it2.func_77982_d(it.func_77978_p());
                    it = it2;
                }
            }
            else if (it.func_77960_j() == 32767 && it.func_77984_f()) {
                final int md2 = (int)(System.currentTimeMillis() / 10L % it.func_77958_k());
                final ItemStack it3 = new ItemStack(it.func_77973_b(), 1, md2);
                it3.func_77982_d(it.func_77978_p());
                it = it3;
            }
            if (it.func_77960_j() != 0 && !it.func_77981_g() && !it.func_77984_f()) {
                it.func_77964_b(0);
            }
        }
        else if (input instanceof ItemStack[]) {
            final ItemStack[] q3 = (ItemStack[])input;
            if (q3 != null && q3.length > 0) {
                final int idx = (int)(System.currentTimeMillis() / 1000L % q3.length);
                it = cycleItemStack(q3[idx]);
            }
        }
        else if (input instanceof Ingredient) {
            it = cycleItemStack(((Ingredient)input).func_193365_a());
        }
        else if (input instanceof List) {
            final List q4 = (List)input;
            if (q4 != null && q4.size() > 0) {
                final int idx = (int)(System.currentTimeMillis() / 1000L % q4.size());
                it = cycleItemStack(q4.get(idx));
            }
        }
        else {
            final NonNullList<ItemStack> q5;
            if (input instanceof String && !(q5 = (NonNullList<ItemStack>)OreDictionary.getOres(input + "")).isEmpty()) {
                final int idx2 = (int)(System.currentTimeMillis() / 1000L % q5.size());
                it = cycleItemStack(q5.get(idx2));
            }
        }
        return it;
    }
    
    public static ItemStack compact(final IInventory inv, final ItemStack stack, final IntList founds) {
        int count = 0;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            if (inv.func_70301_a(i).func_77969_a(stack)) {
                final int j = inv.func_70301_a(i).func_190916_E();
                count += j;
                founds.add(i);
            }
        }
        final ItemStack st = stack.func_77946_l();
        st.func_190920_e(count);
        return st;
    }
    
    public static boolean tagsEqual(final NBTTagCompound a, final NBTTagCompound b) {
        return a == b || (a != null && b != null && a.equals((Object)b));
    }
    
    public static boolean itemsEqual(final ItemStack a, final ItemStack b) {
        return ("" + a).equals("" + b) || (!InterItemStack.isStackNull(a) && !InterItemStack.isStackNull(b) && a.func_77973_b() == b.func_77973_b() && a.func_77952_i() == b.func_77952_i() && tagsEqual(a.func_77978_p(), b.func_77978_p()));
    }
    
    public static boolean contains(ItemStack[] stacks, ItemStack stack) {
        stacks = Arrays.copyOf(stacks, stacks.length);
        stack = stack.func_77946_l();
        for (final ItemStack s : stacks) {
            if (itemsEqual(stack, s)) {
                return true;
            }
        }
        return false;
    }
    
    public static void dropStack(final ItemStack stack, final World world, final BlockPos pos) {
        final Random rand = world.field_73012_v;
        if (!stack.func_190926_b() && !world.field_72995_K) {
            AxisAlignedBB aabb = world.func_180495_p(pos).func_185890_d((IBlockAccess)world, pos);
            if (aabb == null) {
                aabb = new AxisAlignedBB(pos);
            }
            final EntityItem ei = new EntityItem(world, pos.func_177958_n() + (aabb.field_72336_d - aabb.field_72338_b) / 2.0, pos.func_177956_o() + aabb.field_72337_e, pos.func_177952_p() + (aabb.field_72334_f - aabb.field_72339_c) / 2.0, stack.func_77946_l());
            ei.field_70159_w = (rand.nextDouble() - rand.nextDouble()) * 0.045;
            ei.field_70181_x = rand.nextDouble() * 0.25;
            ei.field_70179_y = (rand.nextDouble() - rand.nextDouble()) * 0.045;
            world.func_72838_d((Entity)ei);
        }
    }
    
    public static void ejectOrDrop(ItemStack stack, final TileEntity from) {
        if (stack.func_190926_b()) {
            return;
        }
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final TileEntity tile = from.func_145831_w().func_175625_s(from.func_174877_v().func_177972_a(face));
            stack = inject(stack, tile, face.func_176734_d());
            if (stack.func_190926_b()) {
                break;
            }
        }
        if (!stack.func_190926_b()) {
            dropStack(stack, from.func_145831_w(), from.func_174877_v());
        }
    }
    
    public static ItemStack inject(final ItemStack item, final TileEntity tile, final EnumFacing capFace) {
        return (tile != null && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, capFace)) ? inject(item, (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, capFace)) : item;
    }
    
    public static ItemStack inject(ItemStack item, final IItemHandler h) {
        for (int i = 0; h != null && i < h.getSlots() && !item.func_190926_b(); ++i) {
            if (!item.func_190926_b()) {
                item = h.insertItem(i, item, false);
            }
        }
        return item;
    }
    
    public static void splitOrDropItemAround(ItemStack stack, final World w, final BlockPos from, final ItemDropData data, final EnumFacing... blackist) {
        stack = splitItemAround(stack, w, from, blackist);
        if (shouldReturn(stack)) {
            return;
        }
        final EntityItem i = new EntityItem(w, from.func_177958_n() + 0.5, (double)(from.func_177956_o() + 1), from.func_177952_p() + 0.5, stack);
        i.func_70016_h(0.0, 0.0, 0.0);
        i.field_70173_aa = -data.despawnTime;
        if (data.pickupDelayMode == 0) {
            i.func_174871_r();
        }
        else if (data.pickupDelayMode == 2) {
            i.func_174868_q();
        }
        w.func_72838_d((Entity)i);
    }
    
    public static ItemStack splitItemAround(ItemStack stack, final World w, final BlockPos from, final EnumFacing... blackist) {
        if (w.field_72995_K) {
            return stack;
        }
        final List<EnumFacing> b = Arrays.asList(blackist);
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            if (!b.contains(f)) {
                final TileEntity entity = w.func_175625_s(from.func_177972_a(f));
                if (entity instanceof IInventory) {
                    if (entity instanceof ISidedInventory) {
                        final ISidedInventory i = (ISidedInventory)entity;
                        stack = insertSided(i, stack, f.func_176734_d());
                    }
                    else {
                        final IInventory j = (IInventory)entity;
                        stack = insert(j, stack);
                    }
                }
                if (shouldReturn(stack)) {
                    return null;
                }
            }
        }
        return stack;
    }
    
    public static ItemStack insert(final IInventory to, final ItemStack what) {
        for (int i = 0; i < to.func_70302_i_(); ++i) {
            if (to.func_94041_b(i, what)) {
                final ItemStack in = to.func_70301_a(i);
                if (in == null) {
                    to.func_70299_a(i, what);
                    return null;
                }
                if (itemsEqual(what, in) && InterItemStack.getStackSize(in) < in.func_77976_d()) {
                    int howM;
                    for (howM = InterItemStack.getStackSize(what); howM + InterItemStack.getStackSize(in) > in.func_77976_d(); --howM) {}
                    InterItemStack.setStackSize(what, InterItemStack.getStackSize(what) - howM);
                    InterItemStack.setStackSize(in, InterItemStack.getStackSize(in) + howM);
                }
                if (shouldReturn(what)) {
                    return null;
                }
            }
        }
        return what;
    }
    
    public static ItemStack insertSided(final ISidedInventory to, final ItemStack what, final EnumFacing from) {
        for (int i = 0; i < to.func_70302_i_(); ++i) {
            if (to.func_180462_a(i, what, from) || to.func_94041_b(i, what)) {
                final ItemStack in = to.func_70301_a(i);
                if (in == null) {
                    to.func_70299_a(i, what);
                    return null;
                }
                if (itemsEqual(what, in) && InterItemStack.getStackSize(in) < in.func_77976_d()) {
                    int howM;
                    for (howM = InterItemStack.getStackSize(what); howM + InterItemStack.getStackSize(in) > in.func_77976_d(); --howM) {}
                    InterItemStack.setStackSize(what, InterItemStack.getStackSize(what) - howM);
                    InterItemStack.setStackSize(in, InterItemStack.getStackSize(in) + howM);
                }
                if (shouldReturn(what)) {
                    return null;
                }
            }
        }
        return what;
    }
    
    public static boolean shouldReturn(final ItemStack stack) {
        return stack == null || InterItemStack.getStackSize(stack) <= 0;
    }
    
    public static NonNullList<ItemStack> getTopItems(final IInventory inv, final int count) {
        final NonNullList<ItemStack> top = (NonNullList<ItemStack>)NonNullList.func_191197_a(count, (Object)ItemStack.field_190927_a);
        final NonNullList<ItemStack> all = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final InventoryDummy invd = new InventoryDummy(0);
        invd.inventory = all;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack item = inv.func_70301_a(i).func_77946_l();
            if (count(item, (IInventory)invd) == 0) {
                item.func_190920_e(count(item, inv));
                all.add((Object)item);
            }
        }
        all.sort((a, b) -> count(b, (IInventory)invd) - count(a, (IInventory)invd));
        for (int i = 0; i < Math.min(all.size(), count); ++i) {
            top.set(i, all.get(i));
        }
        return top;
    }
    
    public static int count(final ItemStack stack, final IInventory stacks) {
        int found = 0;
        for (int i = 0; i < stacks.func_70302_i_(); ++i) {
            if (stack.func_77969_a(stacks.func_70301_a(i))) {
                found += stacks.func_70301_a(i).func_190916_E();
            }
        }
        return found;
    }
    
    public static final class ItemDropData
    {
        public int pickupDelayMode;
        public int despawnTime;
        
        public ItemDropData(final int pickupDelayMode, final int despawnTime) {
            this.pickupDelayMode = 1;
            this.despawnTime = 6000;
            this.pickupDelayMode = pickupDelayMode;
            this.despawnTime = despawnTime;
        }
    }
}
