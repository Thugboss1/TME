// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.sequencer;

import binnie.core.util.I18N;
import binnie.genetics.genetics.SequencerItem;
import binnie.genetics.modules.ModuleCore;
import net.minecraft.item.ItemStack;
import binnie.genetics.modules.ModuleMachine;
import binnie.core.machines.inventory.SlotValidator;

public class SlotValidatorUnsequenced extends SlotValidator
{
    public SlotValidatorUnsequenced() {
        super(ModuleMachine.getSpriteSequencer());
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack) {
        if (itemStack.func_77973_b() == ModuleCore.itemSequencer) {
            final SequencerItem seq = SequencerItem.create(itemStack);
            return seq != null && seq.getSequenced() < 100;
        }
        return false;
    }
    
    @Override
    public String getTooltip() {
        return I18N.localise("genetics.machine.sequencer.tooltips.slots.unsequenced.dna");
    }
}
