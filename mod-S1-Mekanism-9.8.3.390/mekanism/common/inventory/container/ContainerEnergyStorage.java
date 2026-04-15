// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import ic2.api.item.IElectricItem;
import mekanism.common.util.MekanismUtils;
import javax.annotation.Nonnull;
import net.minecraft.init.Items;
import mekanism.common.util.ChargeUtils;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public abstract class ContainerEnergyStorage<TILE extends TileEntityContainerBlock> extends ContainerMekanism<TILE>
{
    protected ContainerEnergyStorage(final TILE tile, final InventoryPlayer inventory) {
        super(tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (ChargeUtils.canBeCharged(slotStack) || ChargeUtils.canBeDischarged(slotStack)) {
                if (slotStack.func_77973_b() == Items.field_151137_ax) {
                    if (slotID != 1) {
                        if (!this.func_75135_a(slotStack, 1, 2, false)) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    else if (!this.func_75135_a(slotStack, 2, this.field_75151_b.size(), true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotID != 1 && slotID != 0) {
                    if (ChargeUtils.canBeDischarged(slotStack)) {
                        if (!this.func_75135_a(slotStack, 1, 2, false) && this.canTransfer(slotStack) && !this.func_75135_a(slotStack, 0, 1, false)) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    else if (this.canTransfer(slotStack) && !this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotID == 1) {
                    if (this.canTransfer(slotStack)) {
                        if (!this.func_75135_a(slotStack, 0, 1, false) && !this.func_75135_a(slotStack, 2, this.field_75151_b.size(), true)) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    else if (!this.func_75135_a(slotStack, 2, this.field_75151_b.size(), true)) {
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
    
    private boolean canTransfer(final ItemStack slotStack) {
        return MekanismUtils.useIC2() && slotStack.func_77973_b() instanceof IElectricItem;
    }
}
