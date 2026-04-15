// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.analyser;

import binnie.core.util.I18N;
import binnie.core.genetics.ManagerGenetics;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.ValidatorSprite;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorUnanalysed extends SlotValidator
{
    public SlotValidatorUnanalysed() {
        super(null);
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        return ManagerGenetics.isAnalysable(itemStack) && !ManagerGenetics.isAnalysed(itemStack);
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("genetics.machine.lab_machine.analyser.tooltips.slots.unanalysed");
    }
}
