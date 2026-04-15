// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.inventory.container;

import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.slot.SlotEnergy;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.generators.common.tile.TileEntitySolarGenerator;

public class ContainerSolarGenerator extends ContainerPassiveGenerator<TileEntitySolarGenerator>
{
    public ContainerSolarGenerator(final InventoryPlayer inventory, final TileEntitySolarGenerator generator) {
        super(inventory, (TileEntityElectricBlock)generator);
    }
    
    protected void addSlots() {
        this.func_75146_a((Slot)new SlotEnergy.SlotCharge((IInventory)this.tileEntity, 0, 143, 35));
    }
}
