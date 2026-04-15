// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.hatchery.window;

import forestry.api.apiculture.EnumBeeType;
import binnie.extrabees.utils.Utils;
import net.minecraft.item.ItemStack;
import binnie.core.machines.ManagerMachine;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorLarvae extends SlotValidator
{
    public SlotValidatorLarvae() {
        super(ManagerMachine.getSpriteBee());
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        return Utils.getBeeRoot().isMember(itemStack) && Utils.getBeeRoot().getType(itemStack) == EnumBeeType.LARVAE;
    }
    
    @Override
    public String getTooltip() {
        return "Larvae";
    }
}
