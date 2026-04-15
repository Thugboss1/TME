// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.container;

import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import cofh.thermaldynamics.gui.slot.SlotIcon;
import cofh.thermaldynamics.duct.entity.DuctUnitTransport;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerTransportConfig extends ContainerTDBase
{
    public ContainerTransportConfig(final InventoryPlayer inventory, final DuctUnitTransport transportDuct) {
        this.addPlayerInventory(inventory);
        this.func_75146_a((Slot)new SlotIcon(8, 15, transportDuct));
    }
    
    @Override
    protected void addPlayerInventory(final InventoryPlayer inventory) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventory, j + i * 9 + 9, 8 + j * 18, 53 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventory, i, 8 + i * 18, 111));
        }
    }
    
    public boolean func_75145_c(final EntityPlayer p_75145_1_) {
        return true;
    }
    
    @Override
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        final Slot slot = this.field_75151_b.get(slotIndex);
        final int invPlayer = 27;
        final int invFull = invPlayer + 9;
        final int invTile = invFull + 1;
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stack = slot.func_75211_c();
            if (slotIndex < 0) {
                return ItemStack.field_190927_a;
            }
            if (slotIndex < invFull) {
                Slot k = null;
                for (int i = invFull; i < invTile; ++i) {
                    final Slot slot2 = this.field_75151_b.get(i);
                    if (!slot2.func_75216_d()) {
                        if (k == null) {
                            k = slot2;
                        }
                    }
                    else if (ItemHelper.itemsEqualWithMetadata(slot2.func_75211_c(), stack)) {
                        return ItemStack.field_190927_a;
                    }
                }
                if (k != null) {
                    k.func_75215_d(stack.func_77946_l());
                }
                return ItemStack.field_190927_a;
            }
            slot.func_75215_d(ItemStack.field_190927_a);
            slot.func_75218_e();
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    protected int numTileSlots() {
        return 1;
    }
}
