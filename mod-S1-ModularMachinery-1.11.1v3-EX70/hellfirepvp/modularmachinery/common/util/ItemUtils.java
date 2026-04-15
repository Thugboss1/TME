// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import net.minecraftforge.oredict.OreDictionary;
import hellfirepvp.modularmachinery.common.util.nbt.NBTMatchingHelper;
import java.util.HashMap;
import net.minecraft.item.Item;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraftforge.common.ForgeHooks;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

public class ItemUtils
{
    public static void decrStackInInventory(final ItemStackHandler handler, final int slot) {
        if (slot < 0 || slot >= handler.getSlots()) {
            return;
        }
        final ItemStack st = handler.getStackInSlot(slot);
        if (st.func_190926_b()) {
            return;
        }
        st.func_190920_e(st.func_190916_E() - 1);
        if (st.func_190916_E() <= 0) {
            handler.setStackInSlot(slot, ItemStack.field_190927_a);
        }
    }
    
    public static int consumeFromInventoryFuel(final IItemHandlerModifiable handler, int fuelAmtToConsume, final boolean simulate, @Nullable final NBTTagCompound matchNBTTag) {
        final Map<Integer, ItemStack> contents = findItemsIndexedInInventoryFuel(handler, matchNBTTag);
        if (contents.isEmpty()) {
            return fuelAmtToConsume;
        }
        for (final int slot : contents.keySet()) {
            final ItemStack inSlot = contents.get(slot);
            if (inSlot.func_77973_b().hasContainerItem(inSlot)) {
                if (inSlot.func_190916_E() > 1) {
                    continue;
                }
                final ItemStack stack = ForgeHooks.getContainerItem(inSlot);
                fuelAmtToConsume -= TileEntityFurnace.func_145952_a(inSlot);
                if (!simulate) {
                    handler.setStackInSlot(slot, stack.func_77946_l());
                }
                if (fuelAmtToConsume <= 0) {
                    break;
                }
            }
            final int fuelPer = TileEntityFurnace.func_145952_a(inSlot);
            final int toConsumeDiv = fuelAmtToConsume / fuelPer;
            final int fuelMod = fuelAmtToConsume % fuelPer;
            final int toConsume = toConsumeDiv + ((fuelMod > 0) ? 1 : 0);
            final int toRemove = (toConsume > inSlot.func_190916_E()) ? inSlot.func_190916_E() : toConsume;
            fuelAmtToConsume -= toRemove * fuelPer;
            if (!simulate) {
                handler.setStackInSlot(slot, copyStackWithSize(inSlot, inSlot.func_190916_E() - toRemove));
            }
            if (fuelAmtToConsume <= 0) {
                break;
            }
        }
        return fuelAmtToConsume;
    }
    
    public static boolean consumeFromInventory(final IItemHandlerModifiable handler, final ItemStack toConsume, final boolean simulate, @Nullable final NBTTagCompound matchNBTTag) {
        final Map<Integer, ItemStack> contents = findItemsIndexedInInventory(handler, toConsume, false, matchNBTTag);
        if (contents.isEmpty()) {
            return false;
        }
        int cAmt = toConsume.func_190916_E();
        for (final int slot : contents.keySet()) {
            final ItemStack inSlot = contents.get(slot);
            if (inSlot.func_77973_b().hasContainerItem(inSlot)) {
                if (inSlot.func_190916_E() > 1) {
                    continue;
                }
                final ItemStack stack = ForgeHooks.getContainerItem(inSlot);
                --cAmt;
                if (!simulate) {
                    handler.setStackInSlot(slot, stack.func_77946_l());
                }
                if (cAmt <= 0) {
                    break;
                }
            }
            final int toRemove = (cAmt > inSlot.func_190916_E()) ? inSlot.func_190916_E() : cAmt;
            cAmt -= toRemove;
            if (!simulate) {
                handler.setStackInSlot(slot, copyStackWithSize(inSlot, inSlot.func_190916_E() - toRemove));
            }
            if (cAmt <= 0) {
                break;
            }
        }
        return cAmt <= 0;
    }
    
    public static boolean consumeFromInventoryOreDict(final IItemHandlerModifiable handler, final String oreName, final int amount, final boolean simulate, @Nullable final NBTTagCompound matchNBTTag) {
        final Map<Integer, ItemStack> contents = findItemsIndexedInInventoryOreDict(handler, oreName, matchNBTTag);
        if (contents.isEmpty()) {
            return false;
        }
        int cAmt = amount;
        for (final int slot : contents.keySet()) {
            final ItemStack inSlot = contents.get(slot);
            if (inSlot.func_77973_b().hasContainerItem(inSlot)) {
                if (inSlot.func_190916_E() > 1) {
                    continue;
                }
                final ItemStack stack = ForgeHooks.getContainerItem(inSlot);
                --cAmt;
                if (!simulate) {
                    handler.setStackInSlot(slot, stack.func_77946_l());
                }
                if (cAmt <= 0) {
                    break;
                }
            }
            final int toRemove = (cAmt > inSlot.func_190916_E()) ? inSlot.func_190916_E() : cAmt;
            cAmt -= toRemove;
            if (!simulate) {
                handler.setStackInSlot(slot, copyStackWithSize(inSlot, inSlot.func_190916_E() - toRemove));
            }
            if (cAmt <= 0) {
                break;
            }
        }
        return cAmt <= 0;
    }
    
    public static int tryPlaceItemInInventory(@Nonnull final ItemStack stack, final IItemHandlerModifiable handler, final boolean simulate) {
        return tryPlaceItemInInventory(stack, handler, 0, handler.getSlots(), simulate);
    }
    
    public static int tryPlaceItemInInventory(@Nonnull final ItemStack stack, final IItemHandlerModifiable handler, final int start, final int end, final boolean simulate) {
        final ItemStack toAdd = stack.func_77946_l();
        if (!hasInventorySpace(toAdd, (IItemHandler)handler, start, end)) {
            return 0;
        }
        int insertedAmt = 0;
        final int max = toAdd.func_77976_d();
        for (int i = start; i < end; ++i) {
            final ItemStack in = handler.getStackInSlot(i);
            if (in.func_190926_b()) {
                final int added = Math.min(stack.func_190916_E(), max);
                stack.func_190920_e(stack.func_190916_E() - added);
                if (!simulate) {
                    handler.setStackInSlot(i, copyStackWithSize(toAdd, added));
                }
                insertedAmt += added;
                if (stack.func_190916_E() <= 0) {
                    return insertedAmt;
                }
            }
            else if (stackEqualsNonNBT(toAdd, in) && matchTags(toAdd, in)) {
                final int space = max - in.func_190916_E();
                final int added2 = Math.min(stack.func_190916_E(), space);
                insertedAmt += added2;
                stack.func_190920_e(stack.func_190916_E() - added2);
                if (!simulate) {
                    handler.getStackInSlot(i).func_190920_e(handler.getStackInSlot(i).func_190916_E() + added2);
                }
                if (stack.func_190916_E() <= 0) {
                    return insertedAmt;
                }
            }
        }
        return insertedAmt;
    }
    
    public static boolean hasInventorySpace(@Nonnull final ItemStack stack, final IItemHandler handler, final int rangeMin, final int rangeMax) {
        int size = stack.func_190916_E();
        final int max = stack.func_77976_d();
        for (int i = rangeMin; i < rangeMax && size > 0; ++i) {
            final ItemStack in = handler.getStackInSlot(i);
            if (in.func_190926_b()) {
                size -= max;
            }
            else if (stackEqualsNonNBT(stack, in) && matchTags(stack, in)) {
                final int space = max - in.func_190916_E();
                size -= space;
            }
        }
        return size <= 0;
    }
    
    public static boolean stackEqualsNonNBT(@Nonnull final ItemStack stack, @Nonnull final ItemStack other) {
        if (stack.func_190926_b() && other.func_190926_b()) {
            return true;
        }
        if (stack.func_190926_b() || other.func_190926_b()) {
            return false;
        }
        final Item sItem = stack.func_77973_b();
        final Item oItem = other.func_77973_b();
        if (sItem.func_77614_k() || oItem.func_77614_k()) {
            return sItem.equals(other.func_77973_b()) && (stack.func_77952_i() == other.func_77952_i() || stack.func_77952_i() == 32767 || other.func_77952_i() == 32767);
        }
        return sItem.equals(other.func_77973_b());
    }
    
    public static boolean matchTags(@Nonnull final ItemStack stack, @Nonnull final ItemStack other) {
        return ItemStack.func_77970_a(stack, other);
    }
    
    @Nonnull
    public static ItemStack copyStackWithSize(@Nonnull final ItemStack stack, final int amount) {
        if (stack.func_190926_b() || amount <= 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack s = stack.func_77946_l();
        s.func_190920_e(amount);
        return s;
    }
    
    public static Map<Integer, ItemStack> findItemsIndexedInInventoryFuel(final IItemHandlerModifiable handler, @Nullable final NBTTagCompound matchNBTTag) {
        final Map<Integer, ItemStack> stacksOut = new HashMap<Integer, ItemStack>();
        for (int j = 0; j < handler.getSlots(); ++j) {
            final ItemStack s = handler.getStackInSlot(j);
            if (TileEntityFurnace.func_145952_a(s) > 0 && NBTMatchingHelper.matchNBTCompound(matchNBTTag, s.func_77978_p())) {
                stacksOut.put(j, s.func_77946_l());
            }
        }
        return stacksOut;
    }
    
    public static Map<Integer, ItemStack> findItemsIndexedInInventoryOreDict(final IItemHandlerModifiable handler, final String oreDict, @Nullable final NBTTagCompound matchNBTTag) {
        final Map<Integer, ItemStack> stacksOut = new HashMap<Integer, ItemStack>();
        for (int j = 0; j < handler.getSlots(); ++j) {
            final ItemStack s = handler.getStackInSlot(j);
            if (!s.func_190926_b()) {
                final int[] oreIDs;
                final int[] ids = oreIDs = OreDictionary.getOreIDs(s);
                for (final int id : oreIDs) {
                    if (OreDictionary.getOreName(id).equals(oreDict) && NBTMatchingHelper.matchNBTCompound(matchNBTTag, s.func_77978_p())) {
                        stacksOut.put(j, s.func_77946_l());
                    }
                }
            }
        }
        return stacksOut;
    }
    
    public static Map<Integer, ItemStack> findItemsIndexedInInventory(final IItemHandlerModifiable handler, final ItemStack match, final boolean strict, @Nullable final NBTTagCompound matchNBTTag) {
        final Map<Integer, ItemStack> stacksOut = new HashMap<Integer, ItemStack>();
        for (int j = 0; j < handler.getSlots(); ++j) {
            final ItemStack s = handler.getStackInSlot(j);
            if (strict) {
                if (!matchStacks(s, match)) {
                    continue;
                }
            }
            else if (!matchStackLoosely(s, match)) {
                continue;
            }
            if (NBTMatchingHelper.matchNBTCompound(matchNBTTag, s.func_77978_p())) {
                stacksOut.put(j, s.func_77946_l());
            }
        }
        return stacksOut;
    }
    
    public static boolean matchStacks(@Nonnull final ItemStack stack, @Nonnull final ItemStack other) {
        return ItemStack.func_179545_c(stack, other) && ItemStack.func_77970_a(stack, other);
    }
    
    public static boolean matchStackLoosely(@Nonnull final ItemStack stack, @Nonnull final ItemStack other) {
        if (stack.func_190926_b()) {
            return other.func_190926_b();
        }
        return OreDictionary.itemMatches(other, stack, false);
    }
}
