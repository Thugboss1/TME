// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.client.gui.custom.components.CustomGuiSlot;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import noppes.npcs.api.gui.IItemSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import noppes.npcs.api.wrapper.gui.CustomGuiWrapper;
import net.minecraft.inventory.Container;

public class ContainerCustomGui extends Container
{
    public CustomGuiWrapper customGui;
    public IInventory guiInventory;
    int slotCount;
    
    public ContainerCustomGui(final IInventory inventory) {
        this.slotCount = 0;
        this.guiInventory = inventory;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
    
    public void setGui(final CustomGuiWrapper gui, final EntityPlayer player) {
        this.customGui = gui;
        for (final IItemSlot slot : this.customGui.getSlots()) {
            if (slot.hasStack()) {
                this.addSlot(slot.getPosX(), slot.getPosY(), slot.getStack().getMCItemStack(), player.field_70170_p.field_72995_K);
            }
            else {
                this.addSlot(slot.getPosX(), slot.getPosY(), player.field_70170_p.field_72995_K);
            }
        }
        if (this.customGui.getShowPlayerInv()) {
            this.addPlayerInventory(player, this.customGui.getPlayerInvX(), this.customGui.getPlayerInvY());
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index < this.guiInventory.func_70302_i_()) {
                if (!this.func_75135_a(itemstack2, this.guiInventory.func_70302_i_(), this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, this.guiInventory.func_70302_i_(), false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return itemstack;
    }
    
    void addSlot(final int x, final int y, final boolean clientSide) {
        this.func_75146_a((Slot)new CustomGuiSlot(this.guiInventory, this.slotCount++, x, y, clientSide));
    }
    
    void addSlot(final int x, final int y, final ItemStack itemStack, final boolean clientSide) {
        final int index = this.slotCount++;
        final Slot s = new CustomGuiSlot(this.guiInventory, index, x, y, clientSide);
        this.func_75146_a(s);
        this.guiInventory.func_70299_a(index, itemStack);
    }
    
    void addPlayerInventory(final EntityPlayer player, final int x, final int y) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, col + row * 9 + 9, x + col * 18, y + row * 18));
            }
        }
        for (int row = 0; row < 9; ++row) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, row, x + row * 18, y + 58));
        }
    }
}
