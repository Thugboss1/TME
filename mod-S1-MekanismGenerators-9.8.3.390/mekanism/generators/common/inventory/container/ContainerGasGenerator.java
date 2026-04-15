// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.inventory.container;

import mekanism.api.gas.GasStack;
import mekanism.common.FuelHandler;
import mekanism.api.gas.IGasItem;
import net.minecraft.item.ItemStack;
import mekanism.common.inventory.slot.SlotEnergy;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.generators.common.tile.TileEntityGasGenerator;

public class ContainerGasGenerator extends ContainerFuelGenerator<TileEntityGasGenerator>
{
    public ContainerGasGenerator(final InventoryPlayer inventory, final TileEntityGasGenerator generator) {
        super(inventory, (TileEntityElectricBlock)generator);
    }
    
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 17, 35));
        this.func_75146_a((Slot)new SlotEnergy.SlotCharge((IInventory)this.tileEntity, 1, 143, 35));
    }
    
    @Override
    protected boolean tryFuel(final ItemStack slotStack) {
        if (slotStack.func_77973_b() instanceof IGasItem) {
            final GasStack gasStack = ((IGasItem)slotStack.func_77973_b()).getGas(slotStack);
            return gasStack != null && FuelHandler.getFuel(gasStack.getGas()) != null;
        }
        return false;
    }
}
