// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.fieldkit;

import binnie.core.Binnie;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import javax.annotation.Nullable;
import binnie.core.machines.inventory.ValidatorSprite;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorIndividual extends SlotValidator
{
    public SlotValidatorIndividual(@Nullable final ValidatorSprite icon) {
        super(icon);
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("binniecore.gui.fieldkit.individual");
    }
    
    @Override
    public boolean isValid(final ItemStack value) {
        return AlleleManager.alleleRegistry.isIndividual(value) || Binnie.GENETICS.getConversion(value) != null;
    }
}
