// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.slot.SlotStorageTank;
import javax.annotation.Nonnull;
import mekanism.api.gas.IGasItem;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityGasTank;

public class ContainerGasTank extends ContainerMekanism<TileEntityGasTank>
{
    public ContainerGasTank(final InventoryPlayer inventory, final TileEntityGasTank tile) {
        super(tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotStack.func_77973_b() instanceof IGasItem) {
                if (slotID != 0 && slotID != 1) {
                    if (!this.func_75135_a(slotStack, 0, 1, false) && !this.func_75135_a(slotStack, 1, 2, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 2, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 2 && slotID <= 28) {
                if (!this.func_75135_a(slotStack, 29, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID > 28) {
                if (!this.func_75135_a(slotStack, 2, 28, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 2, this.field_75151_b.size(), true)) {
                return ItemStack.field_190927_a;
            }
            if (slotStack.func_190916_E() == 0) {
                currentSlot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                currentSlot.func_75218_e();
            }
            if (slotStack.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            currentSlot.func_190901_a(player, slotStack);
        }
        return stack;
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a((Slot)new SlotStorageTank((IInventory)this.tileEntity, 0, 8, 8));
        this.func_75146_a((Slot)new SlotStorageTank((IInventory)this.tileEntity, 1, 8, 40));
    }
}
