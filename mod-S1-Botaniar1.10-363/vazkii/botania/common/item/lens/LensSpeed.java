// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;

public class LensSpeed extends Lens
{
    @Override
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.motionModifier *= 2.0f;
        props.maxMana *= (int)0.75f;
        props.ticksBeforeManaLoss /= (int)3.0f;
        props.manaLossPerTick *= 2.0f;
    }
}
