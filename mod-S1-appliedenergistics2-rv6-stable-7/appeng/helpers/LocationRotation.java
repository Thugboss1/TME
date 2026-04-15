// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import appeng.api.util.IOrientable;

public class LocationRotation implements IOrientable
{
    private final IBlockAccess w;
    private final int x;
    private final int y;
    private final int z;
    
    public LocationRotation(final IBlockAccess world, final int x, final int y, final int z) {
        this.w = world;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public boolean canBeRotated() {
        return false;
    }
    
    @Override
    public EnumFacing getForward() {
        if (this.getUp().func_96559_d() == 0) {
            return EnumFacing.UP;
        }
        return EnumFacing.SOUTH;
    }
    
    @Override
    public EnumFacing getUp() {
        final int num = Math.abs(this.x + this.y + this.z) % 6;
        return EnumFacing.field_82609_l[num];
    }
    
    @Override
    public void setOrientation(final EnumFacing forward, final EnumFacing up) {
    }
}
