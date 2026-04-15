// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.inventory.slot.SlotEnergy;
import mekanism.common.inventory.slot.SlotOutput;
import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.slot.SlotStorageTank;
import javax.annotation.Nonnull;
import mekanism.api.gas.IGasItem;
import mekanism.common.util.FluidContainerUtils;
import mekanism.common.util.ChargeUtils;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityRotaryCondensentrator;

public class ContainerRotaryCondensentrator extends ContainerMekanism<TileEntityRotaryCondensentrator>
{
    public ContainerRotaryCondensentrator(final InventoryPlayer inventory, final TileEntityRotaryCondensentrator tile) {
        super(tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (ChargeUtils.canBeDischarged(slotStack)) {
                if (slotID != 4) {
                    if (!this.func_75135_a(slotStack, 4, 5, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 5, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (FluidContainerUtils.isFluidContainer(slotStack)) {
                if (slotID != 2 && slotID != 3) {
                    if (!this.func_75135_a(slotStack, 2, 3, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 5, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotStack.func_77973_b() instanceof IGasItem) {
                if (slotID != 0 && slotID != 1) {
                    if (((IGasItem)slotStack.func_77973_b()).canProvideGas(slotStack, (((TileEntityRotaryCondensentrator)this.tileEntity).gasTank.getGas() != null) ? ((TileEntityRotaryCondensentrator)this.tileEntity).gasTank.getGas().getGas() : null)) {
                        if (!this.func_75135_a(slotStack, 0, 1, false)) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    else if (((IGasItem)slotStack.func_77973_b()).canReceiveGas(slotStack, (((TileEntityRotaryCondensentrator)this.tileEntity).gasTank.getGas() != null) ? ((TileEntityRotaryCondensentrator)this.tileEntity).gasTank.getGas().getGas() : null) && !this.func_75135_a(slotStack, 1, 2, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 5, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 5 && slotID <= 31) {
                if (!this.func_75135_a(slotStack, 32, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID > 31) {
                if (!this.func_75135_a(slotStack, 5, 31, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 5, this.field_75151_b.size(), true)) {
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
        this.func_75146_a((Slot)new SlotStorageTank((IInventory)this.tileEntity, 0, 5, 25));
        this.func_75146_a((Slot)new SlotStorageTank((IInventory)this.tileEntity, 1, 5, 56));
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 2, 155, 25));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 3, 155, 56));
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 4, 155, 5));
    }
}
