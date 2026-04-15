// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;

public class LensMessenger extends Lens
{
    @Override
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.maxMana /= 5;
        props.ticksBeforeManaLoss *= 3;
        props.motionModifier *= 3.0f;
    }
}
