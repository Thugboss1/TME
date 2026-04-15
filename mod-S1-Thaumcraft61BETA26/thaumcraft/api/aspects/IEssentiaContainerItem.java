// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.aspects;

import net.minecraft.item.ItemStack;

public interface IEssentiaContainerItem
{
    AspectList getAspects(final ItemStack p0);
    
    void setAspects(final ItemStack p0, final AspectList p1);
    
    boolean ignoreContainedAspects();
}
