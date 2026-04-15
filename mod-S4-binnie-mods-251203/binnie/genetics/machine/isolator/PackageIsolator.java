// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.isolator;

import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.core.machines.inventory.ComponentInventoryTransfer;
import binnie.core.machines.inventory.ComponentChargedSlots;
import net.minecraftforge.fluids.FluidStack;
import binnie.genetics.machine.EthanolTankValidator;
import binnie.core.machines.inventory.ComponentTankContainer;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.core.machines.inventory.SlotValidator;
import binnie.genetics.modules.ModuleMachine;
import binnie.genetics.item.GeneticsItems;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.genetics.core.GeneticsGUI;
import binnie.genetics.machine.ComponentGeneticGUI;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.genetics.machine.GeneticMachine;

public class PackageIsolator extends GeneticMachine.PackageGeneticBase implements IMachineInformation
{
    public PackageIsolator() {
        super("isolator", 16740111);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGeneticGUI(machine, GeneticsGUI.ISOLATOR);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        final InventorySlot slotEnzyme = inventory.addSlot(0, this.getSlotRL("enzyme"));
        slotEnzyme.setValidator(new SlotValidator.Item(GeneticsItems.Enzyme.get(1), ModuleMachine.getSpriteEnzyme()));
        slotEnzyme.forbidExtraction();
        final InventorySlot slotSequencer = inventory.addSlot(1, this.getSlotRL("sequencervial"));
        slotSequencer.setValidator(new SlotValidator.Item(GeneticsItems.EmptySequencer.get(1), ModuleMachine.getSpriteSequencer()));
        slotSequencer.forbidExtraction();
        for (final InventorySlot slot : inventory.addSlotArray(binnie.genetics.machine.isolator.Isolator.SLOT_RESERVE, this.getSlotRL("input"))) {
            slot.setValidator(new SlotValidator.Individual());
            slot.forbidExtraction();
        }
        final InventorySlot slotTarget = inventory.addSlot(5, this.getSlotRL("process"));
        slotTarget.setValidator(new SlotValidator.Individual());
        slotTarget.setReadOnly();
        slotTarget.forbidInteraction();
        final InventorySlot slotResult = inventory.addSlot(6, this.getSlotRL("output"));
        slotResult.setReadOnly();
        slotResult.forbidInteraction();
        for (final InventorySlot slot2 : inventory.addSlotArray(binnie.genetics.machine.isolator.Isolator.SLOT_FINISHED, this.getSlotRL("output"))) {
            slot2.setReadOnly();
            slot2.forbidInsertion();
        }
        final ComponentTankContainer tanks = new ComponentTankContainer(machine);
        tanks.addTank(0, "input", 1000).setValidator(new EthanolTankValidator());
        final ComponentChargedSlots chargedSlots = new ComponentChargedSlots(machine);
        chargedSlots.addCharge(0);
        final ComponentInventoryTransfer transfer = new ComponentInventoryTransfer(machine);
        transfer.addRestock(binnie.genetics.machine.isolator.Isolator.SLOT_RESERVE, 5, 1);
        transfer.addStorage(6, binnie.genetics.machine.isolator.Isolator.SLOT_FINISHED);
        new ComponentPowerReceptor(machine, 20000);
        new IsolatorLogic(machine);
        new IsolatorFX(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
}
