// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.Rotation;

public final class RotationHandler
{
    private static final Rotation[] FACING_TO_ROTATION;
    
    public static EnumFacing rotateFacing(final EnumFacing facing, final Rotation rot) {
        return rot.func_185831_a(facing);
    }
    
    public static EnumFacing rotateFacing(final EnumFacing facing, final EnumFacing rot) {
        return rotateFacing(facing, getRotationFromFacing(rot));
    }
    
    public static Rotation getRotationFromFacing(final EnumFacing facing) {
        return RotationHandler.FACING_TO_ROTATION[facing.ordinal()];
    }
    
    public static int[] applyRotation(final Rotation rot, final int x, final int z) {
        switch (rot) {
            case CLOCKWISE_180: {
                return new int[] { -x, -z };
            }
            case CLOCKWISE_90: {
                return new int[] { z, -x };
            }
            case COUNTERCLOCKWISE_90: {
                return new int[] { -z, x };
            }
            default: {
                return new int[] { x, z };
            }
        }
    }
    
    static {
        FACING_TO_ROTATION = new Rotation[] { Rotation.NONE, Rotation.NONE, Rotation.NONE, Rotation.CLOCKWISE_180, Rotation.COUNTERCLOCKWISE_90, Rotation.CLOCKWISE_90 };
    }
}
