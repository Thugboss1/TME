// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;

public class LensPower extends Lens
{
    @Override
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.maxMana *= 2;
        props.motionModifier *= 0.85f;
        props.manaLossPerTick *= 2.0f;
    }
}
