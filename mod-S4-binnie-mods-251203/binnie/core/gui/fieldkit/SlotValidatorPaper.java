// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.fieldkit;

import binnie.core.util.I18N;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import binnie.core.machines.inventory.ValidatorSprite;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorPaper extends SlotValidator
{
    public SlotValidatorPaper(@Nullable final ValidatorSprite icon) {
        super(icon);
    }
    
    @Override
    public boolean isValid(final ItemStack value) {
        return value.func_77973_b() == Items.field_151121_aF;
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("binniecore.gui.fieldkit.paper");
    }
}
