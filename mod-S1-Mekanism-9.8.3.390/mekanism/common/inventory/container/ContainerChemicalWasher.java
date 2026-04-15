// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.inventory.slot.SlotEnergy;
import mekanism.common.inventory.slot.SlotStorageTank;
import mekanism.common.inventory.slot.SlotOutput;
import net.minecraft.inventory.IInventory;
import javax.annotation.Nonnull;
import mekanism.common.util.ChargeUtils;
import mekanism.api.gas.IGasItem;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityChemicalWasher;

public class ContainerChemicalWasher extends ContainerMekanism<TileEntityChemicalWasher>
{
    public ContainerChemicalWasher(final InventoryPlayer inventory, final TileEntityChemicalWasher tile) {
        super(tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotID == 1) {
                if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (FluidUtil.getFluidContained(slotStack) != null && FluidUtil.getFluidContained(slotStack).getFluid() == FluidRegistry.WATER) {
                if (slotID != 0) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotStack.func_77973_b() instanceof IGasItem) {
                if (slotID != 2) {
                    if (!this.func_75135_a(slotStack, 2, 3, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (ChargeUtils.canBeDischarged(slotStack)) {
                if (slotID != 3) {
                    if (!this.func_75135_a(slotStack, 3, 4, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 4 && slotID <= 30) {
                if (!this.func_75135_a(slotStack, 31, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID > 30) {
                if (!this.func_75135_a(slotStack, 4, 30, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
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
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 180, 71));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 1, 180, 102));
        this.func_75146_a((Slot)new SlotStorageTank((IInventory)this.tileEntity, 2, 155, 56));
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 3, 155, 5));
    }
}
