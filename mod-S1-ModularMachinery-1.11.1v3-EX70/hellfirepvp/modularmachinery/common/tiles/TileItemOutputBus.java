// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles;

import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import hellfirepvp.modularmachinery.common.tiles.base.TileEntitySynchronized;
import hellfirepvp.modularmachinery.common.util.IOInventory;
import hellfirepvp.modularmachinery.common.tiles.base.TileInventory;
import hellfirepvp.modularmachinery.common.block.prop.ItemBusSize;
import hellfirepvp.modularmachinery.common.tiles.base.MachineComponentTile;
import hellfirepvp.modularmachinery.common.tiles.base.TileItemBus;

public class TileItemOutputBus extends TileItemBus implements MachineComponentTile
{
    public TileItemOutputBus() {
    }
    
    public TileItemOutputBus(final ItemBusSize type) {
        super(type);
    }
    
    @Override
    public IOInventory buildInventory(final TileInventory tile, final int size) {
        final int[] slots = new int[size];
        for (int i = 0; i < size; ++i) {
            slots[i] = i;
        }
        return new IOInventory(tile, new int[0], slots);
    }
    
    @Nullable
    @Override
    public MachineComponent provideComponent() {
        return new MachineComponent.ItemBus(IOType.OUTPUT) {
            @Override
            public IOInventory getContainerProvider() {
                return TileItemOutputBus.this.inventory;
            }
        };
    }
}
