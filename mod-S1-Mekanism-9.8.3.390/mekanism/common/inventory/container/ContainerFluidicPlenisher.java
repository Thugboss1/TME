// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.common.util.ChargeUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.inventory.slot.SlotEnergy;
import mekanism.common.inventory.slot.SlotOutput;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityFluidicPlenisher;

public class ContainerFluidicPlenisher extends ContainerMekanism<TileEntityFluidicPlenisher>
{
    public ContainerFluidicPlenisher(final InventoryPlayer inventory, final TileEntityFluidicPlenisher tile) {
        super(tile, inventory);
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 28, 20));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 1, 28, 51));
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 2, 143, 35));
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (ChargeUtils.canBeDischarged(slotStack)) {
                if (slotID != 2) {
                    if (!this.func_75135_a(slotStack, 2, 3, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 3, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (FluidUtil.getFluidContained(slotStack) != null && FluidUtil.getFluidContained(slotStack).getFluid().canBePlacedInWorld()) {
                if (slotID != 0) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 3, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID == 1) {
                if (!this.func_75135_a(slotStack, 3, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 3 && slotID <= 29) {
                if (!this.func_75135_a(slotStack, 30, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID > 29) {
                if (!this.func_75135_a(slotStack, 3, 29, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 3, this.field_75151_b.size(), true)) {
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
}
