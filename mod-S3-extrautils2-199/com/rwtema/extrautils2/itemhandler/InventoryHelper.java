// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import java.util.List;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import gnu.trove.set.hash.TIntHashSet;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;

public class InventoryHelper
{
    private static final Random RANDOM;
    
    public static void dropAll(final World world, final BlockPos pos, final Iterable<ItemStack> stacks) {
        dropAll(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), stacks);
    }
    
    public static void dropAll(final World world, final int x, final int y, final int z, final Iterable<ItemStack> stacks) {
        for (final ItemStack stack : stacks) {
            if (StackHelper.isNonNull(stack)) {
                dropItemStack(world, x, y, z, stack);
            }
        }
    }
    
    public static void dropItemStack(final World worldIn, final int x, final int y, final int z, final ItemStack stack) {
        final float dx = x + InventoryHelper.RANDOM.nextFloat() * 0.8f + 0.1f;
        final float dy = y + InventoryHelper.RANDOM.nextFloat() * 0.8f + 0.1f;
        final float dz = z + InventoryHelper.RANDOM.nextFloat() * 0.8f + 0.1f;
        dropItemStackAtPosition(worldIn, stack, dx, dy, dz);
    }
    
    public static void dropItemStackAtPosition(final World worldIn, final ItemStack stack, final double dx, final double dy, final double dz) {
        final EntityItem entityitem = new EntityItem(worldIn, dx, dy, dz, new ItemStack(stack.func_77973_b(), StackHelper.getStacksize(stack), stack.func_77960_j()));
        if (stack.func_77942_o()) {
            entityitem.func_92059_d().func_77982_d(stack.func_77978_p().func_74737_b());
        }
        entityitem.field_70159_w = InventoryHelper.RANDOM.nextGaussian() * 0.05;
        entityitem.field_70181_x = InventoryHelper.RANDOM.nextGaussian() * 0.05 + 0.2;
        entityitem.field_70179_y = InventoryHelper.RANDOM.nextGaussian() * 0.05;
        worldIn.func_72838_d((Entity)entityitem);
    }
    
    public static int transfer(final IItemHandler src, final int srcSlot, final IItemHandler dest, int maxAmount, final boolean allSlots) {
        int sent = 0;
        maxAmount = getStackLimit(src.extractItem(srcSlot, maxAmount, true));
        if (maxAmount == 0) {
            return sent;
        }
        int firstEmptySlot = -1;
        for (int i = 0; i < dest.getSlots(); ++i) {
            if (StackHelper.isNonNull(dest.getStackInSlot(i))) {
                sent += transferSlotAtoSlotB(src, srcSlot, dest, i, maxAmount - sent);
                if ((sent > 0 && allSlots) || sent >= maxAmount) {
                    return sent;
                }
            }
            else if (firstEmptySlot == -1) {
                firstEmptySlot = i;
            }
        }
        if (firstEmptySlot == -1) {
            return sent;
        }
        for (int i = firstEmptySlot; i < dest.getSlots(); ++i) {
            if (StackHelper.isNull(dest.getStackInSlot(i))) {
                sent += transferSlotAtoSlotB(src, srcSlot, dest, i, maxAmount - sent);
                if ((sent > 0 && allSlots) || sent >= maxAmount) {
                    return sent;
                }
            }
        }
        return sent;
    }
    
    public static int getStackLimit(final ItemStack stack) {
        return StackHelper.isNonNull(stack) ? StackHelper.getStacksize(stack) : 0;
    }
    
    public static int transferSlotAtoSlotB(final IItemHandler handlerA, final int slotA, final IItemHandler handlerB, final int slotB, final int maxAmount) {
        final ItemStack initExtract = handlerA.extractItem(slotA, maxAmount, true);
        if (StackHelper.isNull(initExtract)) {
            return 0;
        }
        final ItemStack initRemainder = handlerB.insertItem(slotB, initExtract, true);
        final int i = StackHelper.getStacksize(initExtract) - getStackLimit(initRemainder);
        if (i == 0) {
            return 0;
        }
        final ItemStack actualExtract = handlerA.extractItem(slotA, i, false);
        handlerB.insertItem(slotB, actualExtract, false);
        return i;
    }
    
    public static void insertWithRunoff(final IItemHandler dest, final ItemStack stack, final StackDump runoff) {
        if (StackHelper.isNull(stack)) {
            return;
        }
        final ItemStack insert = insert(dest, stack, false);
        if (StackHelper.isNonNull(insert)) {
            runoff.addStack(insert);
        }
    }
    
    public static ItemStack insert(final IItemHandler handler, ItemStack insert, final boolean simulate) {
        int firstEmptySlot = -1;
        for (int i = 0; i < handler.getSlots(); ++i) {
            final ItemStack stackInSlot = handler.getStackInSlot(i);
            if (StackHelper.isNonNull(stackInSlot)) {
                if (ItemHandlerHelper.canItemStacksStack(stackInSlot, insert)) {
                    insert = handler.insertItem(i, insert, simulate);
                    if (StackHelper.isNull(insert)) {
                        return StackHelper.empty();
                    }
                }
            }
            else if (firstEmptySlot == -1) {
                firstEmptySlot = i;
            }
        }
        if (firstEmptySlot == -1) {
            return insert;
        }
        for (int i = firstEmptySlot; i < handler.getSlots(); ++i) {
            final ItemStack stackInSlot = handler.getStackInSlot(i);
            if (StackHelper.isNull(stackInSlot)) {
                insert = handler.insertItem(i, insert, simulate);
                if (StackHelper.isNull(insert)) {
                    return StackHelper.empty();
                }
            }
        }
        return insert;
    }
    
    public static int getMaxInsert(final IItemHandler handler, ItemStack insert) {
        if (StackHelper.isNull(insert)) {
            return 0;
        }
        final int adding = StackHelper.getStacksize(insert);
        for (int i = 0; i < handler.getSlots(); ++i) {
            insert = handler.insertItem(i, insert, true);
            if (StackHelper.isNull(insert)) {
                return adding;
            }
        }
        return adding - StackHelper.getStacksize(insert);
    }
    
    public static IItemHandler copyHandlerWithProperties(final IItemHandler handler) {
        final int slots = handler.getSlots();
        final ItemStackHandler copy = new ItemStackHandler(slots) {
            TIntHashSet dirtySlots = new TIntHashSet();
            
            public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
                if (simulate && !this.dirtySlots.contains(slot)) {
                    return handler.insertItem(slot, stack, true);
                }
                if (handler.insertItem(slot, stack, true) == stack) {
                    return stack;
                }
                final ItemStack item = super.insertItem(slot, stack, simulate);
                if (item != stack) {
                    this.dirtySlots.add(slot);
                }
                return item;
            }
            
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                if (simulate && !this.dirtySlots.contains(slot)) {
                    return handler.extractItem(slot, amount, true);
                }
                if (StackHelper.isNull(handler.extractItem(slot, amount, true))) {
                    return StackHelper.empty();
                }
                final ItemStack item = super.extractItem(slot, amount, simulate);
                if (StackHelper.isNonNull(item)) {
                    this.dirtySlots.add(slot);
                }
                return item;
            }
        };
        for (int i = 0; i < slots; ++i) {
            ItemStack stackInSlot = handler.getStackInSlot(i);
            if (StackHelper.isNonNull(stackInSlot)) {
                stackInSlot = stackInSlot.func_77946_l();
            }
            copy.setStackInSlot(i, stackInSlot);
        }
        return (IItemHandler)copy;
    }
    
    public static IItemHandler copyHandler(final IItemHandler handler) {
        final int slots = handler.getSlots();
        final ItemStackHandler copy = new ItemStackHandler(slots);
        for (int i = 0; i < slots; ++i) {
            ItemStack stackInSlot = handler.getStackInSlot(i);
            if (StackHelper.isNonNull(stackInSlot)) {
                stackInSlot = stackInSlot.func_77946_l();
            }
            copy.setStackInSlot(i, stackInSlot);
        }
        return (IItemHandler)copy;
    }
    
    public static Iterable<ItemStack> getItemHandlerIterator(final IItemHandler... handler) {
        final List<Iterable<ItemStack>> totalList = new ArrayList<Iterable<ItemStack>>(handler.length);
        for (final IItemHandler iItemHandler : handler) {
            totalList.add(getItemHandlerIterator(iItemHandler));
        }
        return Iterables.concat((Iterable)totalList);
    }
    
    public static Iterable<ItemStack> getItemHandlerIterator(final IItemHandler handler) {
        return new Iterable<ItemStack>() {
            @Override
            public Iterator<ItemStack> iterator() {
                return new Iterator<ItemStack>() {
                    int slot = 0;
                    
                    @Override
                    public boolean hasNext() {
                        return this.slot < handler.getSlots();
                    }
                    
                    @Override
                    public ItemStack next() {
                        return handler.getStackInSlot(this.slot++);
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException();
                    }
                };
            }
        };
    }
    
    static {
        RANDOM = new Random();
    }
}
