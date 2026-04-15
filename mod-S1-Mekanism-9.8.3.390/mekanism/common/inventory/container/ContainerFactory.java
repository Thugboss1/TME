// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.item.ItemBlockMachine;
import javax.annotation.Nonnull;
import mekanism.api.infuse.InfuseRegistry;
import mekanism.common.base.IFactory;
import mekanism.common.util.ChargeUtils;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.tier.FactoryTier;
import mekanism.common.inventory.slot.SlotOutput;
import mekanism.common.block.states.BlockStateMachine;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.slot.SlotEnergy;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityFactory;

public class ContainerFactory extends ContainerMekanism<TileEntityFactory>
{
    public ContainerFactory(final InventoryPlayer inventory, final TileEntityFactory tile) {
        super(tile, inventory);
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 1, 7, 13));
        this.func_75146_a((Slot)new Slot(this.tileEntity, 2, 180, 75) {
            public boolean func_75214_a(final ItemStack stack) {
                final BlockStateMachine.MachineType swapType = BlockStateMachine.MachineType.get(stack);
                return swapType != null && !swapType.isFactory();
            }
        });
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 3, 180, 112));
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 4, 7, 57));
        if (((TileEntityFactory)this.tileEntity).tier == FactoryTier.BASIC) {
            for (int i = 0; i < ((TileEntityFactory)this.tileEntity).tier.processes; ++i) {
                this.func_75146_a((Slot)new FactoryInputSlot((IInventory)this.tileEntity, this.getInputSlotIndex(i), 55 + i * 38, 13, i));
            }
            for (int i = 0; i < ((TileEntityFactory)this.tileEntity).tier.processes; ++i) {
                this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, this.getOutputSlotIndex(i), 55 + i * 38, 57));
            }
        }
        else if (((TileEntityFactory)this.tileEntity).tier == FactoryTier.ADVANCED) {
            for (int i = 0; i < ((TileEntityFactory)this.tileEntity).tier.processes; ++i) {
                this.func_75146_a((Slot)new FactoryInputSlot((IInventory)this.tileEntity, this.getInputSlotIndex(i), 35 + i * 26, 13, i));
            }
            for (int i = 0; i < ((TileEntityFactory)this.tileEntity).tier.processes; ++i) {
                this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, this.getOutputSlotIndex(i), 35 + i * 26, 57));
            }
        }
        else if (((TileEntityFactory)this.tileEntity).tier == FactoryTier.ELITE) {
            for (int i = 0; i < ((TileEntityFactory)this.tileEntity).tier.processes; ++i) {
                this.func_75146_a((Slot)new FactoryInputSlot((IInventory)this.tileEntity, this.getInputSlotIndex(i), 29 + i * 19, 13, i));
            }
            for (int i = 0; i < ((TileEntityFactory)this.tileEntity).tier.processes; ++i) {
                this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, this.getOutputSlotIndex(i), 29 + i * 19, 57));
            }
        }
    }
    
    @Override
    protected int getInventoryOffset() {
        return 95;
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (this.isOutputSlot(slotID)) {
                if (!this.func_75135_a(slotStack, ((TileEntityFactory)this.tileEntity).inventory.size() - 1, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID != 1 && slotID != 2 && this.isProperMachine(slotStack) && !ItemHandlerHelper.canItemStacksStack(slotStack, ((TileEntityFactory)this.tileEntity).getMachineStack())) {
                if (!this.func_75135_a(slotStack, 1, 2, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID == 2) {
                if (!this.func_75135_a(slotStack, ((TileEntityFactory)this.tileEntity).inventory.size() - 1, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (((TileEntityFactory)this.tileEntity).getRecipeType().getAnyRecipe(slotStack, this.field_75151_b.get(4).func_75211_c(), ((TileEntityFactory)this.tileEntity).gasTank.getGasType(), ((TileEntityFactory)this.tileEntity).infuseStored) != null) {
                if (this.isInputSlot(slotID)) {
                    if (!this.func_75135_a(slotStack, ((TileEntityFactory)this.tileEntity).inventory.size() - 1, this.field_75151_b.size(), true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 4, 4 + ((TileEntityFactory)this.tileEntity).tier.processes, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (ChargeUtils.canBeDischarged(slotStack)) {
                if (slotID == 0) {
                    if (!this.func_75135_a(slotStack, ((TileEntityFactory)this.tileEntity).inventory.size() - 1, this.field_75151_b.size(), true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 0, 1, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (((TileEntityFactory)this.tileEntity).getItemGas(slotStack) != null) {
                if (this.transferExtraSlot(slotID, slotStack)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (((TileEntityFactory)this.tileEntity).getRecipeType() == IFactory.RecipeType.INFUSING && InfuseRegistry.getObject(slotStack) != null && (((TileEntityFactory)this.tileEntity).infuseStored.getType() == null || ((TileEntityFactory)this.tileEntity).infuseStored.getType() == InfuseRegistry.getObject(slotStack).type)) {
                if (this.transferExtraSlot(slotID, slotStack)) {
                    return ItemStack.field_190927_a;
                }
            }
            else {
                final int slotEnd = ((TileEntityFactory)this.tileEntity).inventory.size() - 1;
                if (slotID >= slotEnd && slotID <= slotEnd + 26) {
                    if (!this.func_75135_a(slotStack, slotEnd + 27, this.field_75151_b.size(), false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (slotID > slotEnd + 26) {
                    if (!this.func_75135_a(slotStack, slotEnd, slotEnd + 26, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, slotEnd, this.field_75151_b.size(), true)) {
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
    
    private boolean transferExtraSlot(final int slotID, final ItemStack slotStack) {
        if (slotID >= ((TileEntityFactory)this.tileEntity).inventory.size() - 1) {
            return !this.func_75135_a(slotStack, 3, 4, false);
        }
        return !this.func_75135_a(slotStack, ((TileEntityFactory)this.tileEntity).inventory.size() - 1, this.field_75151_b.size(), true);
    }
    
    public boolean isProperMachine(final ItemStack itemStack) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemBlockMachine) {
            for (final IFactory.RecipeType type : IFactory.RecipeType.values()) {
                if (ItemHandlerHelper.canItemStacksStack(itemStack, type.getStack())) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean isInputSlot(final int slot) {
        return slot >= 4 && slot < 4 + ((TileEntityFactory)this.tileEntity).tier.processes;
    }
    
    public boolean isOutputSlot(final int slot) {
        return slot >= 4 + ((TileEntityFactory)this.tileEntity).tier.processes && slot < 4 + ((TileEntityFactory)this.tileEntity).tier.processes * 2;
    }
    
    private int getOutputSlotIndex(final int processNumber) {
        return ((TileEntityFactory)this.tileEntity).tier.processes + this.getInputSlotIndex(processNumber);
    }
    
    private int getInputSlotIndex(final int processNumber) {
        return 5 + processNumber;
    }
    
    private class FactoryInputSlot extends Slot
    {
        private final int processNumber;
        
        private FactoryInputSlot(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition, final int processNumber) {
            super(inventoryIn, index, xPosition, yPosition);
            this.processNumber = processNumber;
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            final ItemStack outputSlotStack = (ItemStack)((TileEntityFactory)ContainerFactory.this.tileEntity).inventory.get(ContainerFactory.this.getOutputSlotIndex(this.processNumber));
            return ((TileEntityFactory)ContainerFactory.this.tileEntity).inputProducesOutput(ContainerFactory.this.getInputSlotIndex(this.processNumber), stack, outputSlotStack, false) && super.func_75214_a(stack);
        }
    }
}
