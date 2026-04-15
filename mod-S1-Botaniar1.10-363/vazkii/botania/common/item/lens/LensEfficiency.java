// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;

public class LensEfficiency extends Lens
{
    @Override
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.manaLossPerTick /= 5.0f;
        props.ticksBeforeManaLoss *= (int)1.1f;
    }
}
