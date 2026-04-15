// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.filter;

import net.minecraft.item.ItemStack;

public interface IFilterConfig
{
    ItemStack[] getFilterStacks();
    
    void onChange();
    
    int filterStackGridWidth();
    
    boolean getFlag(final int p0);
    
    boolean setFlag(final int p0, final boolean p1);
    
    boolean canAlterFlag(final int p0);
    
    String flagType(final int p0);
    
    int numFlags();
}
