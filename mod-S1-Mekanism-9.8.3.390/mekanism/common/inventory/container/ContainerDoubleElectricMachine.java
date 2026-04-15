// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.inventory.slot.SlotEnergy;
import mekanism.common.inventory.slot.SlotOutput;
import net.minecraft.inventory.IInventory;
import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
import mekanism.common.recipe.inputs.DoubleMachineInput;
import javax.annotation.Nonnull;
import mekanism.common.util.ChargeUtils;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.prefab.TileEntityDoubleElectricMachine;
import mekanism.common.recipe.machines.DoubleMachineRecipe;

public class ContainerDoubleElectricMachine<RECIPE extends DoubleMachineRecipe<RECIPE>> extends ContainerMekanism<TileEntityDoubleElectricMachine<RECIPE>>
{
    public ContainerDoubleElectricMachine(final InventoryPlayer inventory, final TileEntityDoubleElectricMachine<RECIPE> tile) {
        super(tile, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotID == 2) {
                if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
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
            else if (this.isExtraItem(slotStack)) {
                if (slotID != 1) {
                    if (!this.func_75135_a(slotStack, 1, 2, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 4, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (this.isInputItem(slotStack)) {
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
    
    private boolean isInputItem(final ItemStack itemstack) {
        for (final DoubleMachineInput input : ((TileEntityDoubleElectricMachine)this.tileEntity).getRecipes().keySet()) {
            if (ItemHandlerHelper.canItemStacksStack(input.itemStack, itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isExtraItem(final ItemStack itemstack) {
        for (final DoubleMachineInput input : ((TileEntityDoubleElectricMachine)this.tileEntity).getRecipes().keySet()) {
            if (ItemHandlerHelper.canItemStacksStack(input.extraStack, itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 56, 17));
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 1, 56, 53));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 2, 116, 35));
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 3, 31, 35));
    }
}
