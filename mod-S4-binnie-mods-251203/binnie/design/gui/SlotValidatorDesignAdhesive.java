// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.gui;

import net.minecraft.item.ItemStack;
import binnie.design.Design;
import binnie.design.api.IDesignerType;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorDesignAdhesive extends SlotValidator
{
    private final IDesignerType type;
    
    public SlotValidatorDesignAdhesive(final IDesignerType type) {
        super(Design.getSpritePolish());
        this.type = type;
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        return this.type.getSystem().getAdhesive().func_77969_a(itemStack);
    }
    
    @Override
    public String getTooltip() {
        return this.type.getSystem().getAdhesive().func_82833_r();
    }
}
