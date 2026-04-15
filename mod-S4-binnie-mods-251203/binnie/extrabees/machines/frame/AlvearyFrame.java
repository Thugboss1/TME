// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.frame;

import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.extrabees.machines.frame.window.SlotValidatorFrame;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.extrabees.gui.ExtraBeesGUID;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.extrabees.machines.ExtraBeeMachines;

public class AlvearyFrame extends ExtraBeeMachines.AlvearyPackage implements IMachineInformation
{
    public static final int SLOT_FRAME = 0;
    
    public AlvearyFrame() {
        super("frame");
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ExtraBeeMachines.ComponentExtraBeeGUI(machine, ExtraBeesGUID.ALVEARY_FRAME);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        inventory.addSlot(0, this.getSlotRL("frame")).setValidator(new SlotValidatorFrame());
        new ComponentFrameModifier(machine);
    }
}
