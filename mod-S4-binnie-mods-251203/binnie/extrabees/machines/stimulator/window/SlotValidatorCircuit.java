// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.stimulator.window;

import forestry.api.circuits.ChipsetManager;
import net.minecraft.item.ItemStack;
import binnie.core.machines.ManagerMachine;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorCircuit extends SlotValidator
{
    public SlotValidatorCircuit() {
        super(ManagerMachine.getSpriteCircuit());
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && ChipsetManager.circuitRegistry.isChipset(itemStack);
    }
    
    @Override
    public String getTooltip() {
        return "Forestry Circuits";
    }
}
