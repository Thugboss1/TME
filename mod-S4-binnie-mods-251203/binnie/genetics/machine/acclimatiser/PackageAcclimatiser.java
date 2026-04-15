// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.acclimatiser;

import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.machines.power.ComponentPowerReceptor;
import java.util.List;
import binnie.core.machines.inventory.ComponentInventoryTransfer;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.core.machines.inventory.SlotValidator;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.genetics.core.GeneticsGUI;
import binnie.genetics.machine.ComponentGeneticGUI;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.genetics.machine.GeneticMachine;

public class PackageAcclimatiser extends GeneticMachine.PackageGeneticBase implements IMachineInformation
{
    public PackageAcclimatiser() {
        super("acclimatiser", 9857609);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGeneticGUI(machine, GeneticsGUI.ACCLIMATISER);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        final InventorySlot slotTarget = inventory.addSlot(4, this.getSlotRL("process"));
        slotTarget.setValidator(new SlotValidator.Individual());
        slotTarget.forbidInteraction();
        for (final InventorySlot slot : inventory.addSlotArray(Acclimatiser.SLOT_RESERVE, this.getSlotRL("input"))) {
            slot.forbidExtraction();
            slot.setValidator(new SlotValidator.Individual());
        }
        for (final InventorySlot slot : inventory.addSlotArray(Acclimatiser.SLOT_DRONE, this.getSlotRL("output"))) {
            slot.setReadOnly();
            slot.setValidator(new SlotValidator.Individual());
        }
        for (final InventorySlot slot : inventory.addSlotArray(Acclimatiser.SLOT_ACCLIMATISER, this.getSlotRL("acclimatiser"))) {
            slot.setValidator(new ValidatorAcclimatiserItem());
        }
        final ComponentInventoryTransfer transfer = new ComponentInventoryTransfer(machine);
        transfer.addRestock(Acclimatiser.SLOT_RESERVE, 4, 1);
        transfer.addStorage(4, Acclimatiser.SLOT_DRONE, stack -> {
            final NonNullList<ItemStack> stacks = machine.getMachineUtil().getNonEmptyStacks(Acclimatiser.SLOT_ACCLIMATISER);
            return !Acclimatiser.canAcclimatise(stack, (List<ItemStack>)stacks);
        });
        new ComponentPowerReceptor(machine, 5000);
        new AcclimatiserLogic(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
}
