// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import net.minecraft.entity.EntityLivingBase;

public final class RotatedHelper$
{
    public static final RotatedHelper$ MODULE$;
    
    static {
        new RotatedHelper$();
    }
    
    public EnumFacing getFacingFromEntity(final EntityLivingBase ent, final EnumSet<EnumFacing> validRotations, final EnumFacing default) {
        final int pitch = Math.round(ent.field_70125_A);
        final int n;
        final int yaw = n = (MathHelper.func_76128_c(ent.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3);
        EnumFacing enumFacing;
        if (pitch >= 50 && validRotations.contains(EnumFacing.UP)) {
            enumFacing = EnumFacing.UP;
        }
        else if (pitch <= -50 && validRotations.contains(EnumFacing.DOWN)) {
            enumFacing = EnumFacing.DOWN;
        }
        else if (n == 0 && validRotations.contains(EnumFacing.NORTH)) {
            enumFacing = EnumFacing.NORTH;
        }
        else if (n && validRotations.contains(EnumFacing.EAST)) {
            enumFacing = EnumFacing.EAST;
        }
        else if (2 == n && validRotations.contains(EnumFacing.SOUTH)) {
            enumFacing = EnumFacing.SOUTH;
        }
        else if (3 == n && validRotations.contains(EnumFacing.WEST)) {
            enumFacing = EnumFacing.WEST;
        }
        else {
            enumFacing = default;
        }
        return enumFacing;
    }
    
    private RotatedHelper$() {
        MODULE$ = this;
    }
}
