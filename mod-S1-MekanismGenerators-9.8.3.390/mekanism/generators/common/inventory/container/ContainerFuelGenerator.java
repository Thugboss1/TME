// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.inventory.container;

import javax.annotation.Nonnull;
import mekanism.common.util.ChargeUtils;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.inventory.container.ContainerMekanism;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public abstract class ContainerFuelGenerator<TILE extends TileEntityElectricBlock> extends ContainerMekanism<TILE>
{
    protected ContainerFuelGenerator(final InventoryPlayer inventory, final TILE tile) {
        super((TileEntityContainerBlock)tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (ChargeUtils.canBeCharged(slotStack)) {
                if (slotID != 1) {
                    if (!this.func_75135_a(slotStack, 1, 2, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 2, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else {
                if (this.tryFuel(slotStack)) {
                    return this.handleFuel(slotStack, slotID);
                }
                if (slotID >= 2 && slotID <= 28) {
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
    
    protected abstract boolean tryFuel(final ItemStack p0);
    
    protected ItemStack handleFuel(final ItemStack slotStack, final int slotID) {
        if (slotID != 0 && slotID != 1) {
            if (!this.func_75135_a(slotStack, 0, 1, false)) {
                return ItemStack.field_190927_a;
            }
        }
        else if (!this.func_75135_a(slotStack, 2, this.field_75151_b.size(), true)) {
            return ItemStack.field_190927_a;
        }
        return slotStack;
    }
}
