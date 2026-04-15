// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.sequencer;

import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.core.machines.inventory.ComponentChargedSlots;
import binnie.core.machines.inventory.ComponentInventoryTransfer;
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

public class PackageSequencer extends GeneticMachine.PackageGeneticBase implements IMachineInformation
{
    public PackageSequencer() {
        super("sequencer", 12058418);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGeneticGUI(machine, GeneticsGUI.SEQUENCER);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        final InventorySlot slotDye = inventory.addSlot(0, this.getSlotRL("dye"));
        slotDye.setValidator(new SlotValidator.Item(GeneticsItems.FluorescentDye.get(1), ModuleMachine.getSpriteDye()));
        slotDye.forbidExtraction();
        for (final InventorySlot slot : inventory.addSlotArray(binnie.genetics.machine.sequencer.Sequencer.SLOT_RESERVE, this.getSlotRL("input"))) {
            slot.setValidator(new SlotValidatorUnsequenced());
            slot.forbidExtraction();
        }
        final InventorySlot slotTarget = inventory.addSlot(5, this.getSlotRL("process"));
        slotTarget.setValidator(new SlotValidatorUnsequenced());
        slotTarget.setReadOnly();
        slotTarget.forbidInteraction();
        final InventorySlot slotDone = inventory.addSlot(6, this.getSlotRL("output"));
        slotDone.setReadOnly();
        final ComponentInventoryTransfer transfer = new ComponentInventoryTransfer(machine);
        transfer.addRestock(binnie.genetics.machine.sequencer.Sequencer.SLOT_RESERVE, 5, 1);
        new ComponentChargedSlots(machine).addCharge(0);
        new ComponentPowerReceptor(machine, 10000);
        new SequencerLogic(machine);
        new SequencerFX(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
}
