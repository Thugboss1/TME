// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.slot.SlotEnergy;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityInductionCasing;

public class ContainerInductionMatrix extends ContainerEnergyStorage<TileEntityInductionCasing>
{
    public ContainerInductionMatrix(final InventoryPlayer inventory, final TileEntityInductionCasing tile) {
        super(tile, inventory);
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a((Slot)new SlotEnergy.SlotCharge((IInventory)this.tileEntity, 0, 146, 20));
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.tileEntity, 1, 146, 51));
    }
}
