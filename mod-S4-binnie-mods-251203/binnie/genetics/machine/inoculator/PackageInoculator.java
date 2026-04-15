// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.inoculator;

import binnie.genetics.item.GeneticLiquid;
import binnie.core.machines.inventory.TankValidator;
import binnie.genetics.api.IItemSerum;
import binnie.genetics.modules.ModuleMachine;
import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityTESRMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.MachineUtil;
import binnie.core.machines.inventory.SlotValidator;
import binnie.core.machines.inventory.InventorySlot;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.machines.inventory.ComponentTankContainer;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.genetics.genetics.Engineering;
import binnie.core.machines.inventory.ComponentInventoryTransfer;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.genetics.core.GeneticsGUI;
import binnie.genetics.machine.ComponentGeneticGUI;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.genetics.machine.GeneticMachine;

public class PackageInoculator extends GeneticMachine.PackageGeneticBase implements IMachineInformation
{
    public PackageInoculator() {
        super("inoculator", 14819893);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGeneticGUI(machine, GeneticsGUI.INOCULATOR);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        final InventorySlot slotSerumVial = inventory.addSlot(0, this.getSlotRL("serum.active"));
        slotSerumVial.forbidInteraction();
        slotSerumVial.setReadOnly();
        final SlotValidator serumValid = new SerumSlotValidator();
        slotSerumVial.setValidator(serumValid);
        for (final InventorySlot slot : inventory.addSlotArray(binnie.genetics.machine.inoculator.Inoculator.SLOT_SERUM_RESERVE, this.getSlotRL("serum.input"))) {
            slot.setValidator(serumValid);
            slot.forbidExtraction();
        }
        for (final InventorySlot slot : inventory.addSlotArray(binnie.genetics.machine.inoculator.Inoculator.SLOT_SERUM_EXPENDED, this.getSlotRL("serum.output"))) {
            slot.setValidator(serumValid);
            slot.setReadOnly();
        }
        for (final InventorySlot slot : inventory.addSlotArray(binnie.genetics.machine.inoculator.Inoculator.SLOT_RESERVE, this.getSlotRL("input"))) {
            slot.forbidExtraction();
            slot.setValidator(new ValidatorIndividualInoculate());
        }
        final InventorySlot slotTarget = inventory.addSlot(9, this.getSlotRL("process"));
        slotTarget.setValidator(new ValidatorIndividualInoculate());
        slotTarget.setReadOnly();
        slotTarget.forbidInteraction();
        for (final InventorySlot slot2 : inventory.addSlotArray(binnie.genetics.machine.inoculator.Inoculator.SLOT_FINISHED, this.getSlotRL("output"))) {
            slot2.setReadOnly();
            slot2.forbidInsertion();
            slot2.setValidator(new ValidatorIndividualInoculate());
        }
        final ComponentInventoryTransfer transfer = new ComponentInventoryTransfer(machine);
        transfer.addRestock(binnie.genetics.machine.inoculator.Inoculator.SLOT_RESERVE, 9, 1);
        transfer.addRestock(binnie.genetics.machine.inoculator.Inoculator.SLOT_SERUM_RESERVE, 0);
        transfer.addStorage(0, binnie.genetics.machine.inoculator.Inoculator.SLOT_SERUM_EXPENDED, stack -> Engineering.getCharges(stack) == 0);
        transfer.addStorage(9, binnie.genetics.machine.inoculator.Inoculator.SLOT_FINISHED, stack -> {
            if (!stack.func_190926_b()) {
                final IMachine machine2 = transfer.getMachine();
                final MachineUtil machineUtil = machine2.getMachineUtil();
                return !machineUtil.getStack(0).func_190926_b() && machine2.getInterface(InoculatorLogic.class).isValidSerum() != null;
            }
            else {
                return false;
            }
        });
        new ComponentPowerReceptor(machine, 15000);
        new InoculatorLogic(machine);
        new InoculatorFX(machine);
        new ComponentTankContainer(machine).addTank(0, "input", 1000).setValidator(new BacteriaVectorTankValidator());
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityTESRMachine(this);
    }
    
    private static class SerumSlotValidator extends SlotValidator
    {
        public SerumSlotValidator() {
            super(ModuleMachine.getSpriteSerum());
        }
        
        @Override
        public boolean isValid(final ItemStack itemStack) {
            return itemStack.func_77973_b() instanceof IItemSerum;
        }
        
        @Override
        public String getTooltip() {
            return "Serum Vials & Arrays";
        }
    }
    
    private static class BacteriaVectorTankValidator extends TankValidator
    {
        @Override
        public boolean isValid(final FluidStack object) {
            return GeneticLiquid.BacteriaVector.get(1).isFluidEqual(object);
        }
        
        @Override
        public String getTooltip() {
            return GeneticLiquid.BacteriaVector.toString();
        }
    }
}
