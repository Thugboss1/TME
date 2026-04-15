// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.incubator;

import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.machines.inventory.ComponentTankContainer;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.genetics.core.GeneticsGUI;
import binnie.genetics.machine.ComponentGeneticGUI;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.genetics.machine.GeneticMachine;

public class PackageIncubator extends GeneticMachine.PackageGeneticBase implements IMachineInformation
{
    public PackageIncubator() {
        super("incubator", 16767313);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGeneticGUI(machine, GeneticsGUI.INCUBATOR);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        for (final InventorySlot slot : inventory.addSlotArray(Incubator.SLOT_QUEUE, this.getSlotRL("input"))) {
            slot.forbidExtraction();
        }
        final InventorySlot slotIncubator = inventory.addSlot(3, this.getSlotRL("incubator"));
        slotIncubator.forbidInteraction();
        for (final InventorySlot slot2 : inventory.addSlotArray(Incubator.SLOT_OUTPUT, this.getSlotRL("output"))) {
            slot2.setReadOnly();
        }
        new ComponentPowerReceptor(machine, 2000);
        final ComponentTankContainer tanks = new ComponentTankContainer(machine);
        tanks.addTank(0, "input", 2000).forbidExtraction();
        tanks.addTank(1, "output", 2000).setReadOnly();
        new IncubatorLogic(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
}
