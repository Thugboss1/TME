// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery;

import binnie.core.machines.MachinePackage;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.inventory.TankSlot;
import binnie.core.machines.power.ComponentPowerReceptor;
import binnie.extratrees.machines.brewery.window.TankValidatorFermentOutput;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.machines.brewery.window.TankValidatorFermentInput;
import binnie.core.machines.inventory.ComponentTankContainer;
import binnie.extratrees.machines.brewery.window.SlotValidatorBreweryIngredient;
import binnie.extratrees.machines.brewery.window.SlotValidatorBreweryYeast;
import binnie.core.machines.inventory.InventorySlot;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.extratrees.machines.brewery.window.SlotValidatorBreweryGrain;
import net.minecraft.util.ResourceLocation;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.extratrees.gui.ExtraTreesGUID;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.extratrees.machines.ExtraTreeMachine;

public class BreweryMachine extends ExtraTreeMachine.PackageExtraTreeMachine implements IMachineInformation
{
    public static final int TANK_INPUT = 0;
    public static final int TANK_OUTPUT = 1;
    public static final int[] SLOT_RECIPE_GRAINS;
    public static final int SLOT_RECIPE_INPUT = 3;
    public static final int SLOT_YEAST = 4;
    public static final int[] SLOTS_INVENTORY;
    
    public BreweryMachine() {
        super("brewery");
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ExtraTreeMachine.ComponentExtraTreeGUI(machine, ExtraTreesGUID.BREWERY);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        for (final InventorySlot slot : inventory.addSlotArray(BreweryMachine.SLOT_RECIPE_GRAINS, new ResourceLocation("binniecore", "gui.slot.grain"))) {
            slot.setValidator(new SlotValidatorBreweryGrain());
            slot.setType(InventorySlot.Type.Recipe);
        }
        for (final InventorySlot slot : inventory.addSlotArray(BreweryMachine.SLOTS_INVENTORY, new ResourceLocation("binniecore", "gui.slot.inventory"))) {
            slot.forbidExtraction();
        }
        final InventorySlot yeast = inventory.addSlot(4, this.getSlotRL("yeast"));
        yeast.setValidator(new SlotValidatorBreweryYeast());
        yeast.setType(InventorySlot.Type.Recipe);
        final InventorySlot ingredient = inventory.addSlot(3, this.getSlotRL("ingredient"));
        ingredient.setValidator(new SlotValidatorBreweryIngredient());
        ingredient.setType(InventorySlot.Type.Recipe);
        final ComponentTankContainer tanks = new ComponentTankContainer(machine);
        final TankSlot input = tanks.addTank(0, "input", 5000);
        input.setValidator(new TankValidatorFermentInput());
        input.forbidExtraction();
        final TankSlot output = tanks.addTank(1, "output", 5000);
        output.setValidator(new TankValidatorFermentOutput());
        output.setReadOnly();
        new ComponentPowerReceptor(machine);
        new BreweryLogic(machine);
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
    
    static {
        SLOT_RECIPE_GRAINS = new int[] { 0, 1, 2 };
        SLOTS_INVENTORY = new int[] { 5, 6, 7, 8, 9, 10, 11, 12, 13 };
    }
}
