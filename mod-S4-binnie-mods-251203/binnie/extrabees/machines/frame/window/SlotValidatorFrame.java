// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.frame.window;

import forestry.api.apiculture.IHiveFrame;
import net.minecraft.item.ItemStack;
import binnie.core.machines.ManagerMachine;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorFrame extends SlotValidator
{
    public SlotValidatorFrame() {
        super(ManagerMachine.getSpriteFrame());
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IHiveFrame;
    }
    
    @Override
    public String getTooltip() {
        return "Hive Frames";
    }
}
