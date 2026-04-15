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

public abstract class ContainerPassiveGenerator<TILE extends TileEntityElectricBlock> extends ContainerMekanism<TILE>
{
    protected ContainerPassiveGenerator(final InventoryPlayer inventory, final TILE tile) {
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
                if (slotID != 0) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 1, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 1 && slotID <= 27) {
                if (!this.func_75135_a(slotStack, 28, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID > 27) {
                if (!this.func_75135_a(slotStack, 1, 27, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 1, this.field_75151_b.size(), true)) {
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
