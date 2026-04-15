// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.helpers;

import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class ItemHandlerUtil
{
    private ItemHandlerUtil() {
    }
    
    public static void setStackInSlot(final IItemHandler inv, final int slot, final ItemStack stack) {
        if (inv instanceof IItemHandlerModifiable) {
            ((IItemHandlerModifiable)inv).setStackInSlot(slot, stack);
        }
        else {
            inv.extractItem(slot, Integer.MAX_VALUE, false);
            inv.insertItem(slot, stack, false);
        }
    }
    
    public static void clear(final IItemHandler inv) {
        for (int x = 0; x < inv.getSlots(); ++x) {
            setStackInSlot(inv, x, ItemStack.field_190927_a);
        }
    }
    
    public static boolean isEmpty(final IItemHandler inv) {
        for (int x = 0; x < inv.getSlots(); ++x) {
            if (!inv.getStackInSlot(x).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public static void copy(final IItemHandler from, final IItemHandler to, final boolean deepCopy) {
        for (int i = 0; i < Math.min(from.getSlots(), to.getSlots()); ++i) {
            setStackInSlot(to, i, deepCopy ? from.getStackInSlot(i).func_77946_l() : from.getStackInSlot(i));
        }
    }
    
    public static void copy(final InventoryCrafting from, final IItemHandler to, final boolean deepCopy) {
        for (int i = 0; i < Math.min(from.func_70302_i_(), to.getSlots()); ++i) {
            setStackInSlot(to, i, deepCopy ? from.func_70301_a(i).func_77946_l() : from.func_70301_a(i));
        }
    }
}
