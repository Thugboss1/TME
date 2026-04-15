// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import binnie.core.machines.IMachine;
import net.minecraft.inventory.IInventory;
import binnie.core.machines.MachineComponent;

public abstract class ComponentInventory extends MachineComponent implements IInventory
{
    public ComponentInventory(final IMachine machine) {
        super(machine);
    }
    
    public void func_70296_d() {
        final IMachine machine = this.getMachine();
        machine.markDirty();
    }
}
