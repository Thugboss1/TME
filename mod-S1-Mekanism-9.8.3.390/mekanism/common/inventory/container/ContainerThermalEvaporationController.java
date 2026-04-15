// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.inventory.slot.SlotOutput;
import net.minecraft.inventory.IInventory;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.FluidContainerUtils;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityThermalEvaporationController;

public class ContainerThermalEvaporationController extends ContainerMekanism<TileEntityThermalEvaporationController>
{
    public ContainerThermalEvaporationController(final InventoryPlayer inventory, final TileEntityThermalEvaporationController tile) {
        super(tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            final FluidStack fluidContained = FluidUtil.getFluidContained(slotStack);
            if (slotID == 1 || slotID == 3) {
                if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (FluidContainerUtils.isFluidContainer(slotStack) && fluidContained == null) {
                if (slotID != 2) {
                    if (!this.func_75135_a(slotStack, 2, 3, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (fluidContained != null && ((TileEntityThermalEvaporationController)this.tileEntity).hasRecipe(fluidContained.getFluid())) {
                if (slotID != 0) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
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
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 28, 20));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 1, 28, 51));
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 2, 132, 20));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 3, 132, 51));
    }
}
