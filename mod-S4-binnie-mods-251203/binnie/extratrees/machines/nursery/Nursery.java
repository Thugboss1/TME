// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.nursery;

import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.core.machines.Machine;
import binnie.extratrees.machines.ExtraTreeMachine;

public class Nursery
{
    public static final int SLOT_CATERPILLAR = 0;
    
    public static class PackageNursery extends ExtraTreeMachine.PackageExtraTreeMachine
    {
        public PackageNursery() {
            super("nursery");
        }
        
        @Override
        public void createMachine(final Machine machine) {
            final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
            inventory.addSlot(0, this.getSlotRL("caterpillar"));
        }
        
        @Override
        public TileEntity createTileEntity() {
            return new TileEntityNursery(this);
        }
    }
}
