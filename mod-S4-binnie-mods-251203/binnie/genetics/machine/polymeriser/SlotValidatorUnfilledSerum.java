// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.polymeriser;

import binnie.core.util.I18N;
import binnie.genetics.api.IItemChargeable;
import net.minecraft.item.ItemStack;
import binnie.genetics.modules.ModuleMachine;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorUnfilledSerum extends SlotValidator
{
    public SlotValidatorUnfilledSerum() {
        super(ModuleMachine.getSpriteSerum());
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        return itemStack.func_77973_b() instanceof IItemChargeable;
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("genetics.machine.polymeriser.tooltips.slots.unfilled");
    }
}
