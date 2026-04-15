// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.mutator;

import net.minecraft.item.ItemStack;
import binnie.extrabees.utils.AlvearyMutationHandler;
import forestry.api.apiculture.IBeeGenome;
import binnie.core.machines.Machine;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import binnie.extrabees.utils.ComponentBeeModifier;

public class ComponentMutatorModifier extends ComponentBeeModifier implements IBeeModifier, IBeeListener
{
    public ComponentMutatorModifier(final Machine machine) {
        super(machine);
    }
    
    @Override
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        final ItemStack mutator = this.getUtil().getStack(0);
        final float mult = AlvearyMutationHandler.getMutationMult(mutator);
        return Math.min(mult * currentModifier, 15.0f);
    }
    
    @Override
    public void onQueenDeath() {
        this.getUtil().decreaseStack(0, 1);
    }
}
