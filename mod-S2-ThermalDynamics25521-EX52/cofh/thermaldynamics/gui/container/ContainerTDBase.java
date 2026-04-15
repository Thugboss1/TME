// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.container;

import cofh.core.util.helpers.ItemHelper;
import cofh.core.gui.slot.SlotFalseCopy;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public abstract class ContainerTDBase extends Container
{
    protected void addPlayerInventory(final InventoryPlayer inventory) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventory, j + i * 9 + 9, 8 + j * 18, 123 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventory, i, 8 + i * 18, 181));
        }
    }
    
    public ItemStack func_184996_a(final int slotId, final int mouseButton, final ClickType modifier, final EntityPlayer player) {
        final Slot slot = (slotId < 0) ? null : this.field_75151_b.get(slotId);
        if (slot instanceof SlotFalseCopy) {
            if (mouseButton == 2) {
                slot.func_75215_d(ItemStack.field_190927_a);
                slot.func_75218_e();
            }
            else {
                slot.func_75215_d(player.field_71071_by.func_70445_o().func_190926_b() ? ItemStack.field_190927_a : player.field_71071_by.func_70445_o().func_77946_l());
            }
            return player.field_71071_by.func_70445_o();
        }
        return super.func_184996_a(slotId, mouseButton, modifier, player);
    }
    
    protected boolean func_75135_a(final ItemStack stack, final int slotMin, final int slotMax, final boolean ascending) {
        boolean slotFound = false;
        int k = ascending ? (slotMax - 1) : slotMin;
        if (stack.func_77985_e()) {
            while (stack.func_190916_E() > 0 && ((!ascending && k < slotMax) || (ascending && k >= slotMin))) {
                final Slot slot = this.field_75151_b.get(k);
                final ItemStack stackInSlot = slot.func_75211_c();
                if (slot.func_75214_a(stack) && ItemHelper.itemsEqualWithMetadata(stack, stackInSlot, true)) {
                    final int l = stackInSlot.func_190916_E() + stack.func_190916_E();
                    final int slotLimit = Math.min(stack.func_77976_d(), slot.func_75219_a());
                    if (l <= slotLimit) {
                        stack.func_190920_e(0);
                        stackInSlot.func_190920_e(l);
                        slot.func_75218_e();
                        slotFound = true;
                    }
                    else if (stackInSlot.func_190916_E() < slotLimit) {
                        stack.func_190920_e(slotLimit - stackInSlot.func_190916_E());
                        stackInSlot.func_190920_e(slotLimit);
                        slot.func_75218_e();
                        slotFound = true;
                    }
                }
                k += (ascending ? -1 : 1);
            }
        }
        if (stack.func_190916_E() > 0) {
            k = (ascending ? (slotMax - 1) : slotMin);
            while ((!ascending && k < slotMax) || (ascending && k >= slotMin)) {
                final Slot slot = this.field_75151_b.get(k);
                final ItemStack stackInSlot = slot.func_75211_c();
                if (slot.func_75214_a(stack) && stackInSlot.func_190926_b()) {
                    slot.func_75215_d(ItemHelper.cloneStack(stack, Math.min(stack.func_190916_E(), slot.func_75219_a())));
                    slot.func_75218_e();
                    if (!slot.func_75211_c().func_190926_b()) {
                        stack.func_190920_e(slot.func_75211_c().func_190916_E());
                        slotFound = true;
                        break;
                    }
                    break;
                }
                else {
                    k += (ascending ? -1 : 1);
                }
            }
        }
        return slotFound;
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        final int invPlayer = 27;
        final int invFull = invPlayer + 9;
        final int invTile = invFull + this.numTileSlots();
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stackInSlot = slot.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (slotIndex < 0) {
                if (!this.func_75135_a(stackInSlot, 0, invFull, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotIndex < invFull) {
                if (!this.func_75135_a(stackInSlot, invFull, invTile, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(stackInSlot, 0, invFull, true)) {
                return ItemStack.field_190927_a;
            }
            if (stackInSlot.func_190916_E() <= 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
        }
        return stack;
    }
    
    protected abstract int numTileSlots();
}
