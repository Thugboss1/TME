// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.mutator;

import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.extrabees.machines.mutator.window.SlotValidatorMutator;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.extrabees.gui.ExtraBeesGUID;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.extrabees.machines.ExtraBeeMachines;

public class AlvearyMutator extends ExtraBeeMachines.AlvearyPackage implements IMachineInformation
{
    public static final int SLOT_MUTATOR = 0;
    
    public AlvearyMutator() {
        super("mutator");
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ExtraBeeMachines.ComponentExtraBeeGUI(machine, ExtraBeesGUID.ALVEARY_MUTATOR);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        inventory.addSlot(0, this.getSlotRL("mutator")).setValidator(new SlotValidatorMutator());
        new ComponentMutatorModifier(machine);
    }
}
