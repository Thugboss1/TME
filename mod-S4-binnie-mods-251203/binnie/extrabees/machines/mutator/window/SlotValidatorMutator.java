// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.mutator.window;

import binnie.extrabees.utils.AlvearyMutationHandler;
import net.minecraft.item.ItemStack;
import binnie.core.machines.ManagerMachine;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorMutator extends SlotValidator
{
    public SlotValidatorMutator() {
        super(ManagerMachine.getSpriteBee());
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        return AlvearyMutationHandler.isMutationItem(itemStack);
    }
    
    @Override
    public String getTooltip() {
        return "Mutagenic Agents";
    }
}
