// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.acclimatiser;

import binnie.core.util.I18N;
import java.util.Iterator;
import binnie.genetics.api.acclimatiser.IToleranceType;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.ValidatorSprite;
import binnie.core.machines.inventory.SlotValidator;

public class ValidatorAcclimatiserItem extends SlotValidator
{
    public ValidatorAcclimatiserItem() {
        super(null);
    }
    
    @Override
    public boolean isValid(final ItemStack stack) {
        for (final IToleranceType type : Acclimatiser.getToleranceTypes()) {
            if (type.hasEffect(stack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("genetics.machine.lab_machine.acclimatiser.tooltips.slots.acclimatising");
    }
}
