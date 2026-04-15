// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.analyser;

import binnie.genetics.item.GeneticsItems;
import binnie.genetics.modules.ModuleMachine;
import binnie.core.machines.inventory.SlotValidator;
import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityTESRMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.core.machines.inventory.ComponentChargedSlots;
import binnie.core.genetics.ManagerGenetics;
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

public class PackageAnalyser extends GeneticMachine.PackageGeneticBase implements IMachineInformation
{
    public PackageAnalyser() {
        super("analyser", 9961727);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGeneticGUI(machine, GeneticsGUI.ANALYSER);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        for (final InventorySlot slot : inventory.addSlotArray(Analyser.SLOT_RESERVE, this.getSlotRL("input"))) {
            slot.setValidator(new SlotValidatorUnanalysed());
            slot.forbidExtraction();
        }
        final InventorySlot slotTarget = inventory.addSlot(6, this.getSlotRL("analyse"));
        slotTarget.setReadOnly();
        slotTarget.forbidInteraction();
        final InventorySlot slotDye = inventory.addSlot(13, this.getSlotRL("dye"));
        slotDye.forbidExtraction();
        slotDye.setValidator(new DyeSlotValidator());
        for (final InventorySlot slot2 : inventory.addSlotArray(Analyser.SLOT_FINISHED, this.getSlotRL("output"))) {
            slot2.forbidInsertion();
            slot2.setReadOnly();
        }
        final ComponentInventoryTransfer transfer = new ComponentInventoryTransfer(machine);
        transfer.addRestock(Analyser.SLOT_RESERVE, 6, 1);
        transfer.addStorage(6, Analyser.SLOT_FINISHED, ManagerGenetics::isAnalysed);
        new ComponentChargedSlots(machine).addCharge(13);
        new ComponentPowerReceptor(machine, 500);
        new AnalyserLogic(machine);
        new AnalyserFX(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityTESRMachine(this);
    }
    
    private static class DyeSlotValidator extends SlotValidator
    {
        public DyeSlotValidator() {
            super(ModuleMachine.getSpriteDye());
        }
        
        @Override
        public boolean isValid(final ItemStack itemStack) {
            return itemStack.func_77969_a(GeneticsItems.DNADye.get(1));
        }
        
        @Override
        public String getTooltip() {
            return GeneticsItems.DNADye.get(1).func_82833_r();
        }
    }
}
