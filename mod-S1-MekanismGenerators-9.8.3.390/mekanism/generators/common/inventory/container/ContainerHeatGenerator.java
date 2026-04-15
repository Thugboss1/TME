// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.inventory.container;

import net.minecraft.item.ItemStack;
import mekanism.common.inventory.slot.SlotEnergy;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.generators.common.tile.TileEntityHeatGenerator;

public class ContainerHeatGenerator extends ContainerFuelGenerator<TileEntityHeatGenerator>
{
    public ContainerHeatGenerator(final InventoryPlayer inventory, final TileEntityHeatGenerator generator) {
        super(inventory, (TileEntityElectricBlock)generator);
    }
    
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 17, 35));
        this.func_75146_a((Slot)new SlotEnergy.SlotCharge((IInventory)this.tileEntity, 1, 143, 35));
    }
    
    @Override
    protected boolean tryFuel(final ItemStack slotStack) {
        return ((TileEntityHeatGenerator)this.tileEntity).getFuel(slotStack) > 0;
    }
}
