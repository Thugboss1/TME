// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.container;

import WayofTime.bloodmagic.item.ItemTelepositionFocus;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;

public class ContainerTeleposer extends Container
{
    private final IInventory tileTeleposer;
    
    public ContainerTeleposer(final InventoryPlayer inventoryPlayer, final IInventory tileTeleposer) {
        this.tileTeleposer = tileTeleposer;
        this.func_75146_a((Slot)new SlotTeleposer(tileTeleposer, 0, 80, 33));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 57 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 115));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(slot);
        final int slots = this.field_75151_b.size();
        if (slotObject != null && slotObject.func_75216_d()) {
            final ItemStack stackInSlot = slotObject.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (stack.func_77973_b() instanceof ItemTelepositionFocus) {
                if (slot <= slots) {
                    if (!this.func_75135_a(stackInSlot, 0, slots, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(stackInSlot, slots, 36 + slots, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            if (stackInSlot.func_190916_E() == 0) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slotObject.func_190901_a(player, stackInSlot);
        }
        return stack;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return this.tileTeleposer.func_70300_a(playerIn);
    }
    
    private class SlotTeleposer extends Slot
    {
        public SlotTeleposer(final IInventory inventory, final int slotIndex, final int x, final int y) {
            super(inventory, slotIndex, x, y);
        }
        
        public boolean func_75214_a(final ItemStack itemStack) {
            return itemStack.func_77973_b() instanceof ItemTelepositionFocus;
        }
    }
}
