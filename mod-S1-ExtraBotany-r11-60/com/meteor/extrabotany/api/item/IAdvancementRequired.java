// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.api.item;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;

public interface IAdvancementRequired
{
    @Deprecated
    default String getAdvancementName(final ItemStack stack) {
        return this.getRequiredAdvancementId(stack).func_110623_a().substring("main/".length());
    }
    
    ResourceLocation getRequiredAdvancementId(final ItemStack p0);
}
