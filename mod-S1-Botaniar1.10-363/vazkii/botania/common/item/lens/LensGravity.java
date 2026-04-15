// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;

public class LensGravity extends Lens
{
    @Override
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.gravity = 0.0015f;
        props.ticksBeforeManaLoss *= (int)1.2f;
    }
}
