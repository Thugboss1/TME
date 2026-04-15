// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.catalysts;

import net.minecraft.item.ItemStack;

public interface ICatalystStone
{
    ItemStack getRefiningResult(final ItemStack p0);
    
    int getFluxChance();
    
    int getSparkleColor();
}
