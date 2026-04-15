// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.polymeriser;

import binnie.genetics.item.GeneticLiquid;
import binnie.core.machines.inventory.TankValidator;
import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.core.machines.inventory.ComponentChargedSlots;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.machines.inventory.ComponentTankContainer;
import binnie.core.machines.inventory.ComponentInventoryTransfer;
import binnie.core.machines.inventory.Validator;
import binnie.core.machines.inventory.SlotValidator;
import binnie.genetics.modules.ModuleMachine;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.genetics.core.GeneticsGUI;
import binnie.genetics.machine.ComponentGeneticGUI;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.genetics.machine.GeneticMachine;

public class PackagePolymeriser extends GeneticMachine.PackageGeneticBase implements IMachineInformation
{
    public PackagePolymeriser() {
        super("polymeriser", 58819);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ComponentGeneticGUI(machine, GeneticsGUI.POLYMERISER);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        final InventorySlot slotGold = inventory.addSlot(1, this.getSlotRL("catalyst"));
        slotGold.setValidator(new SlotValidator.Item(new ItemStack(Items.field_151074_bl, 1), ModuleMachine.getSpriteNugget()));
        slotGold.forbidExtraction();
        final InventorySlot slotSerum = inventory.addSlot(0, this.getSlotRL("process"));
        slotSerum.setValidator(new SlotValidatorUnfilledSerum());
        slotSerum.forbidInteraction();
        slotSerum.setReadOnly();
        for (final InventorySlot slot : inventory.addSlotArray(binnie.genetics.machine.polymeriser.Polymeriser.SLOT_SERUM_RESERVE, this.getSlotRL("input"))) {
            slot.setValidator(new SlotValidatorUnfilledSerum());
            slot.forbidExtraction();
        }
        for (final InventorySlot slot : inventory.addSlotArray(binnie.genetics.machine.polymeriser.Polymeriser.SLOT_SERUM_FINISHED, this.getSlotRL("output"))) {
            slot.setReadOnly();
        }
        final ComponentInventoryTransfer transfer = new ComponentInventoryTransfer(machine);
        transfer.addRestock(binnie.genetics.machine.polymeriser.Polymeriser.SLOT_SERUM_RESERVE, 0, 1);
        transfer.addStorage(0, binnie.genetics.machine.polymeriser.Polymeriser.SLOT_SERUM_FINISHED, stack -> !stack.func_77951_h());
        final ComponentTankContainer tank = new ComponentTankContainer(machine);
        tank.addTank(0, "input", 1000).setValidator(new BacteriaTankValidator());
        tank.addTank(1, "input", 1000).setValidator(new DnaTankValidator());
        new ComponentChargedSlots(machine).addCharge(1);
        new ComponentPowerReceptor(machine, 8000);
        new PolymeriserLogic(machine);
        new PolymeriserFX(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
    
    private static class BacteriaTankValidator extends TankValidator
    {
        @Override
        public boolean isValid(final FluidStack itemStack) {
            return GeneticLiquid.BacteriaPoly.get(1).isFluidEqual(itemStack);
        }
        
        @Override
        public String getTooltip() {
            return GeneticLiquid.BacteriaPoly.get(1).getLocalizedName();
        }
    }
    
    private static class DnaTankValidator extends TankValidator
    {
        @Override
        public boolean isValid(final FluidStack itemStack) {
            return GeneticLiquid.RawDNA.get(1).isFluidEqual(itemStack);
        }
        
        @Override
        public String getTooltip() {
            return GeneticLiquid.RawDNA.get(1).getLocalizedName();
        }
    }
}
