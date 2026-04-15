// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.stimulator;

import binnie.core.machines.power.ComponentPowerReceptor;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.extrabees.machines.stimulator.window.SlotValidatorCircuit;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.extrabees.gui.ExtraBeesGUID;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.extrabees.machines.ExtraBeeMachines;

public class AlvearyStimulator extends ExtraBeeMachines.AlvearyPackage implements IMachineInformation
{
    public static final int SLOT_CIRCUIT = 0;
    
    public AlvearyStimulator() {
        super("stimulator");
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ExtraBeeMachines.ComponentExtraBeeGUI(machine, ExtraBeesGUID.ALVEARY_STIMULATOR);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        inventory.addSlot(0, this.getSlotRL("circuit")).setValidator(new SlotValidatorCircuit());
        final ComponentPowerReceptor power = new ComponentPowerReceptor(machine);
        new ComponentStimulatorModifier(machine);
    }
}
