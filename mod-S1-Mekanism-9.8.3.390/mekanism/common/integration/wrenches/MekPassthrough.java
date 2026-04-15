// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.wrenches;

import mekanism.api.IMekWrench;
import net.minecraft.item.ItemStack;

public class MekPassthrough implements MekWrenchProxy
{
    @Override
    public IMekWrench get(final ItemStack stack) {
        return (stack.func_77973_b() instanceof IMekWrench) ? stack.func_77973_b() : null;
    }
}
