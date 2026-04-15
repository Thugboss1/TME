// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.hatchery;

import binnie.core.machines.inventory.InventorySlot;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.extrabees.machines.hatchery.window.SlotValidatorLarvae;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.extrabees.gui.ExtraBeesGUID;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.extrabees.machines.ExtraBeeMachines;

public class AlvearyHatchery extends ExtraBeeMachines.AlvearyPackage implements IMachineInformation
{
    public static final int[] SLOT_LARVAE;
    
    public AlvearyHatchery() {
        super("hatchery");
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ExtraBeeMachines.ComponentExtraBeeGUI(machine, ExtraBeesGUID.ALVEARY_HATCHERY);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        for (final InventorySlot slot : inventory.addSlotArray(AlvearyHatchery.SLOT_LARVAE, "hatchery")) {
            slot.setValidator(new SlotValidatorLarvae());
        }
        new ComponentFrameModifier(machine);
    }
    
    static {
        SLOT_LARVAE = new int[] { 0, 1, 2, 3, 4 };
    }
}
