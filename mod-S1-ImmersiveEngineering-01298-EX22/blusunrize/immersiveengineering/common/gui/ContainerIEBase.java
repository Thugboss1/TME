// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import net.minecraft.entity.player.InventoryPlayer;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;

public class ContainerIEBase<T extends TileEntity> extends Container
{
    public T tile;
    @Nullable
    public IInventory inv;
    public int slotCount;
    
    public ContainerIEBase(final InventoryPlayer inventoryPlayer, final T tile) {
        this.tile = tile;
        if (tile instanceof IIEInventory) {
            this.inv = (IInventory)new InventoryTile(tile);
        }
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer player) {
        return this.inv != null && this.inv.func_70300_a(player);
    }
    
    @Nonnull
    public ItemStack func_184996_a(final int id, final int button, final ClickType clickType, final EntityPlayer player) {
        final Slot slot = (id < 0) ? null : this.field_75151_b.get(id);
        if (!(slot instanceof IESlot.Ghost)) {
            return super.func_184996_a(id, button, clickType, player);
        }
        ItemStack stack = ItemStack.field_190927_a;
        final ItemStack stackSlot = slot.func_75211_c();
        if (!stackSlot.func_190926_b()) {
            stack = stackSlot.func_77946_l();
        }
        if (button == 2) {
            slot.func_75215_d(ItemStack.field_190927_a);
        }
        else if (button == 0 || button == 1) {
            final InventoryPlayer playerInv = player.field_71071_by;
            final ItemStack stackHeld = playerInv.func_70445_o();
            if (stackSlot.func_190926_b()) {
                if (!stackHeld.func_190926_b() && slot.func_75214_a(stackHeld)) {
                    slot.func_75215_d(Utils.copyStackWithAmount(stackHeld, 1));
                }
            }
            else if (stackHeld.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else if (slot.func_75214_a(stackHeld)) {
                slot.func_75215_d(Utils.copyStackWithAmount(stackHeld, 1));
            }
        }
        else if (button == 5) {
            final InventoryPlayer playerInv = player.field_71071_by;
            final ItemStack stackHeld = playerInv.func_70445_o();
            if (!slot.func_75216_d()) {
                slot.func_75215_d(Utils.copyStackWithAmount(stackHeld, 1));
            }
        }
        return stack;
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(slot);
        if (slotObject != null && slotObject.func_75216_d()) {
            final ItemStack itemstack2 = slotObject.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (slot < this.slotCount) {
                if (!this.func_75135_a(itemstack2, this.slotCount, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, this.slotCount, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
        }
        return itemstack;
    }
    
    protected boolean func_75135_a(final ItemStack stack, final int startIndex, final int endIndex, final boolean reverseDirection) {
        return super.func_75135_a(stack, startIndex, endIndex, reverseDirection);
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (this.inv != null) {
            this.inv.func_174886_c(playerIn);
        }
    }
}
