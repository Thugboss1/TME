// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.lumbermill;

import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.inventory.TankSlot;
import binnie.core.machines.inventory.InventorySlot;
import binnie.core.machines.power.ComponentPowerReceptor;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.machines.inventory.TankValidator;
import binnie.core.machines.inventory.ComponentTankContainer;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.extratrees.machines.lumbermill.window.SlotValidatorLog;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.extratrees.gui.ExtraTreesGUID;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.extratrees.machines.ExtraTreeMachine;

public class LumbermillMachine extends ExtraTreeMachine.PackageExtraTreeMachine implements IMachineInformation
{
    public static final int SLOT_LOG = 0;
    public static final int SLOT_PLANKS = 1;
    public static final int SLOT_BARK = 2;
    public static final int SLOT_SAWDUST = 3;
    public static final int TANK_WATER = 0;
    public static final int TANK_WATER_CAPACITY = 10000;
    
    public LumbermillMachine() {
        super("lumbermill");
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ExtraTreeMachine.ComponentExtraTreeGUI(machine, ExtraTreesGUID.LUMBERMILL);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        final InventorySlot slotLog = inventory.addSlot(0, this.getSlotRL("input"));
        slotLog.setValidator(new SlotValidatorLog(machine.getWorld()));
        slotLog.forbidExtraction();
        inventory.addSlot(1, this.getSlotRL("output")).setReadOnly();
        inventory.addSlot(2, this.getSlotRL("byproduct")).setReadOnly();
        inventory.addSlot(3, this.getSlotRL("byproduct")).setReadOnly();
        final ComponentTankContainer tanks = new ComponentTankContainer(machine);
        final TankSlot tankWater = tanks.addTank(0, "input", 10000);
        tankWater.setValidator(new TankValidator.Basic("water"));
        new ComponentPowerReceptor(machine);
        new LumbermillLogic(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
}
