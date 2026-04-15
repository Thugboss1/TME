// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import net.minecraft.util.EnumFacing;

public interface IOrientable
{
    boolean canBeRotated();
    
    EnumFacing getForward();
    
    EnumFacing getUp();
    
    void setOrientation(final EnumFacing p0, final EnumFacing p1);
}
