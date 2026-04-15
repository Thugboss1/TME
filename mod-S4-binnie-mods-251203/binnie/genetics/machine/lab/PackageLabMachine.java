// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.lab;

import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityTESRMachine;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.genetics.machine.GeneticMachine;

public class PackageLabMachine extends GeneticMachine.PackageGeneticBase
{
    public PackageLabMachine() {
        super("lab_machine", 16777215);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGUIHolder(machine);
        new LabFX(machine);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        inventory.addSlot(0, new ResourceLocation("genetics", "lab_display"));
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityTESRMachine(this);
    }
}
