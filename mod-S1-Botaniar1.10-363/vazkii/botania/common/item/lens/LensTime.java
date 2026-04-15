// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;

public class LensTime extends Lens
{
    @Override
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.ticksBeforeManaLoss *= (int)2.25f;
        props.motionModifier *= 0.8f;
    }
}
