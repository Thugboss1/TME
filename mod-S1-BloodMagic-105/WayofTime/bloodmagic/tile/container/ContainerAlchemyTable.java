// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.container;

import WayofTime.bloodmagic.orb.IBloodOrb;
import WayofTime.bloodmagic.tile.TileAlchemyTable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;

public class ContainerAlchemyTable extends Container
{
    private final IInventory tileTable;
    
    public ContainerAlchemyTable(final InventoryPlayer inventoryPlayer, final IInventory tileTable) {
        this.tileTable = tileTable;
        this.func_75146_a(new Slot(tileTable, 0, 62, 15));
        this.func_75146_a(new Slot(tileTable, 1, 80, 51));
        this.func_75146_a(new Slot(tileTable, 2, 62, 87));
        this.func_75146_a(new Slot(tileTable, 3, 26, 87));
        this.func_75146_a(new Slot(tileTable, 4, 8, 51));
        this.func_75146_a(new Slot(tileTable, 5, 26, 15));
        this.func_75146_a(new Slot(tileTable, 7, 152, 33));
        this.func_75146_a((Slot)new SlotOrb(tileTable, 6, 152, 69));
        this.func_75146_a((Slot)new SlotOutput(tileTable, 8, 44, 51));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 123 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 181));
        }
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        final InventoryPlayer inventoryPlayer = player.field_71071_by;
        if (slotId < 6 && slotId >= 0) {
            final Slot slot = this.func_75139_a(slotId);
            if (!slot.func_75216_d() && inventoryPlayer.func_70445_o().func_190926_b()) {
                ((TileAlchemyTable)this.tileTable).toggleInputSlotAccessible(slotId);
            }
        }
        return super.func_184996_a(slotId, dragType, clickTypeIn, player);
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index == 8) {
                if (!this.func_75135_a(itemstack2, 9, 45, true)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (index > 8) {
                if (itemstack2.func_77973_b() instanceof IBloodOrb) {
                    if (!this.func_75135_a(itemstack2, 7, 8, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(itemstack2, 0, 6, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 9, 45, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack2);
        }
        return itemstack;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return this.tileTable.func_70300_a(playerIn);
    }
    
    private class SlotOrb extends Slot
    {
        public SlotOrb(final IInventory inventory, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return itemStack.func_77973_b() instanceof IBloodOrb;
        }
    }
    
    private class SlotOutput extends Slot
    {
        public SlotOutput(final IInventory inventory, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return false;
        }
    }
}
