// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.genepool;

import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.inventory.TankSlot;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.machines.inventory.ComponentChargedSlots;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.core.machines.inventory.ComponentInventoryTransfer;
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

public class PackageGenepool extends GeneticMachine.PackageGeneticBase implements IMachineInformation
{
    public PackageGenepool() {
        super("genepool", 12661942);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGeneticGUI(machine, GeneticsGUI.GENEPOOL);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        final InventorySlot slotEnzyme = inventory.addSlot(7, this.getSlotRL("enzyme"));
        slotEnzyme.setValidator(new SlotValidator.Item(GeneticsItems.Enzyme.get(1), ModuleMachine.getSpriteEnzyme()));
        slotEnzyme.forbidExtraction();
        final InventorySlot slotProcess = inventory.addSlot(0, this.getSlotRL("process"));
        slotProcess.setValidator(new SlotValidator.Individual());
        slotProcess.setReadOnly();
        slotProcess.forbidExtraction();
        for (final InventorySlot slot : inventory.addSlotArray(Genepool.SLOT_RESERVE, this.getSlotRL("input"))) {
            slot.setValidator(new SlotValidator.Individual());
            slot.forbidExtraction();
        }
        final ComponentTankContainer tanks = new ComponentTankContainer(machine);
        final TankSlot tankDNA = tanks.addTank(0, "output", 2000);
        tankDNA.setReadOnly();
        final TankSlot tankEthanol = tanks.addTank(1, "input", 1000);
        tankEthanol.forbidExtraction();
        tankEthanol.setValidator(new EthanolTankValidator());
        final ComponentInventoryTransfer transfer = new ComponentInventoryTransfer(machine);
        transfer.addRestock(Genepool.SLOT_RESERVE, 0, 1);
        new ComponentPowerReceptor(machine, 1600);
        new GenepoolLogic(machine);
        final ComponentChargedSlots chargedSlots = new ComponentChargedSlots(machine);
        chargedSlots.addCharge(7);
        new GenepoolFX(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
}
