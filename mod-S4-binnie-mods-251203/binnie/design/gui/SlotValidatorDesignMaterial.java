// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.gui;

import binnie.design.api.IDesignMaterial;
import net.minecraft.item.ItemStack;
import binnie.core.machines.ManagerMachine;
import binnie.design.api.IDesignerType;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorDesignMaterial extends SlotValidator
{
    private final IDesignerType type;
    
    public SlotValidatorDesignMaterial(final IDesignerType type) {
        super(ManagerMachine.getSpriteBlock());
        this.type = type;
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        final IDesignMaterial mat = this.type.getSystem().getMaterial(itemStack);
        return !itemStack.func_190926_b() && mat != null;
    }
    
    @Override
    public String getTooltip() {
        return this.type.getMaterialTooltip();
    }
}
