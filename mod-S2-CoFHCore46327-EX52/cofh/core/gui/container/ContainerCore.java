// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.container;

import cofh.core.util.helpers.InventoryHelper;
import cofh.core.gui.slot.SlotFalseCopy;
import net.minecraft.inventory.ClickType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import java.util.Iterator;
import net.minecraft.inventory.IContainerListener;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public abstract class ContainerCore extends Container
{
    protected abstract int getPlayerInventoryVerticalOffset();
    
    protected int getPlayerInventoryHorizontalOffset() {
        return 8;
    }
    
    protected void bindPlayerInventory(final InventoryPlayer inventoryPlayer) {
        final int xOffset = this.getPlayerInventoryHorizontalOffset();
        final int yOffset = this.getPlayerInventoryVerticalOffset();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, xOffset + j * 18, yOffset + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, xOffset + i * 18, yOffset + 58));
        }
    }
    
    protected abstract int getSizeInventory();
    
    protected boolean supportsShiftClick(final EntityPlayer player, final int slotIndex) {
        return this.supportsShiftClick(slotIndex);
    }
    
    protected boolean supportsShiftClick(final int slotIndex) {
        return true;
    }
    
    protected boolean performMerge(final EntityPlayer player, final int slotIndex, final ItemStack stack) {
        return this.performMerge(slotIndex, stack);
    }
    
    protected boolean performMerge(final int slotIndex, final ItemStack stack) {
        final int invBase = this.getSizeInventory();
        final int invFull = this.field_75151_b.size();
        if (slotIndex < invBase) {
            return this.func_75135_a(stack, invBase, invFull, true);
        }
        return this.func_75135_a(stack, 0, invBase, false);
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        if (!this.supportsShiftClick(player, slotIndex)) {
            return ItemStack.field_190927_a;
        }
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stackInSlot = slot.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (!this.performMerge(player, slotIndex, stackInSlot)) {
                return ItemStack.field_190927_a;
            }
            slot.func_75220_a(stackInSlot, stack);
            if (stackInSlot.func_190916_E() <= 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75215_d(stackInSlot);
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(player, stackInSlot);
        }
        return stack;
    }
    
    protected void sendSlots(int start, int end) {
        ItemStack itemstack;
        ItemStack itemstack2;
        Iterator iterator;
        IContainerListener listener;
        for (start = MathHelper.clamp(start, 0, this.field_75151_b.size()), end = MathHelper.clamp(end, 0, this.field_75151_b.size()); start < end; ++start) {
            itemstack = this.field_75151_b.get(start).func_75211_c();
            itemstack2 = (itemstack.func_190926_b() ? ItemStack.field_190927_a : itemstack.func_77946_l());
            this.field_75153_a.set(start, (Object)itemstack2);
            iterator = this.field_75149_d.iterator();
            while (iterator.hasNext()) {
                listener = (IContainerListener)iterator.next();
                listener.func_71111_a((Container)this, start, itemstack2);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190896_a(final List<ItemStack> stacks) {
        for (int i = 0; i < stacks.size(); ++i) {
            this.func_75141_a(i, (ItemStack)stacks.get(i));
        }
    }
    
    public ItemStack func_184996_a(final int slotId, final int mouseButton, final ClickType modifier, final EntityPlayer player) {
        final Slot slot = (slotId < 0) ? null : this.field_75151_b.get(slotId);
        if (slot instanceof SlotFalseCopy) {
            if (mouseButton == 2) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75215_d(player.field_71071_by.func_70445_o().func_190926_b() ? ItemStack.field_190927_a : player.field_71071_by.func_70445_o().func_77946_l());
            }
            return player.field_71071_by.func_70445_o();
        }
        return super.func_184996_a(slotId, mouseButton, modifier, player);
    }
    
    protected boolean func_75135_a(final ItemStack stack, final int slotMin, final int slotMax, final boolean ascending) {
        return InventoryHelper.mergeItemStack(this.field_75151_b, stack, slotMin, slotMax, ascending);
    }
}
