// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import net.minecraft.util.EnumFacing;
import appeng.api.util.IOrientable;

public class NullRotation implements IOrientable
{
    @Override
    public boolean canBeRotated() {
        return false;
    }
    
    @Override
    public EnumFacing getForward() {
        return EnumFacing.SOUTH;
    }
    
    @Override
    public EnumFacing getUp() {
        return EnumFacing.UP;
    }
    
    @Override
    public void setOrientation(final EnumFacing forward, final EnumFacing up) {
    }
}
