// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.inventory.slot.SlotOutput;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.tile.TileEntityFluidTank;

public class ContainerFluidTank extends ContainerFluidStorage<TileEntityFluidTank>
{
    public ContainerFluidTank(final InventoryPlayer inventory, final TileEntityFluidTank tile) {
        super(tile, inventory);
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 146, 19));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.tileEntity, 1, 146, 51));
    }
}
