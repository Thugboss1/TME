// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.gui.chest;

import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import invtweaks.api.container.ChestContainer;
import net.minecraft.inventory.Container;

@ChestContainer(isLargeChest = true)
public class ContainerIronChest extends Container
{
    private IronChestType type;
    private EntityPlayer player;
    private IInventory chest;
    
    public ContainerIronChest(final IInventory playerInventory, final IInventory chestInventory, final IronChestType type, final int xSize, final int ySize) {
        this.chest = chestInventory;
        this.player = ((InventoryPlayer)playerInventory).field_70458_d;
        this.type = type;
        chestInventory.func_174889_b(this.player);
        this.layoutContainer(playerInventory, chestInventory, type, xSize, ySize);
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return this.chest.func_70300_a(playerIn);
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index < this.type.size) {
                if (!this.func_75135_a(itemstack2, this.type.size, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else {
                if (!this.type.acceptsStack(itemstack2)) {
                    return ItemStack.field_190927_a;
                }
                if (!this.func_75135_a(itemstack2, 0, this.type.size, false)) {
                    return ItemStack.field_190927_a;
                }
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
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        this.chest.func_174886_c(playerIn);
    }
    
    protected void layoutContainer(final IInventory playerInventory, final IInventory chestInventory, final IronChestType type, final int xSize, final int ySize) {
        if (type == IronChestType.DIRTCHEST9000) {
            this.func_75146_a(type.makeSlot(chestInventory, 0, 84, 44));
        }
        else {
            for (int chestRow = 0; chestRow < type.getRowCount(); ++chestRow) {
                for (int chestCol = 0; chestCol < type.rowLength; ++chestCol) {
                    this.func_75146_a(type.makeSlot(chestInventory, chestCol + chestRow * type.rowLength, 12 + chestCol * 18, 8 + chestRow * 18));
                }
            }
        }
        final int leftCol = (xSize - 162) / 2 + 1;
        for (int playerInvRow = 0; playerInvRow < 3; ++playerInvRow) {
            for (int playerInvCol = 0; playerInvCol < 9; ++playerInvCol) {
                this.func_75146_a(new Slot(playerInventory, playerInvCol + playerInvRow * 9 + 9, leftCol + playerInvCol * 18, ySize - (4 - playerInvRow) * 18 - 10));
            }
        }
        for (int hotbarSlot = 0; hotbarSlot < 9; ++hotbarSlot) {
            this.func_75146_a(new Slot(playerInventory, hotbarSlot, leftCol + hotbarSlot * 18, ySize - 24));
        }
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    @ChestContainer.RowSizeCallback
    public int getNumColumns() {
        return this.type.rowLength;
    }
}
