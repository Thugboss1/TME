// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math;

import net.minecraft.util.Mirror;
import javax.vecmath.Vector3f;
import javax.vecmath.Vector3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import javax.vecmath.Tuple3f;
import javax.vecmath.Tuple3d;
import net.minecraft.util.EnumFacing;

public class RotationUtils
{
    private static String[] facingNames;
    private static String[] horizontalFacingNames;
    static BooleanRotation[][] rotations;
    
    public static String[] getHorizontalFacingNames() {
        if (RotationUtils.horizontalFacingNames == null) {
            RotationUtils.horizontalFacingNames = new String[4];
            for (int i = 0; i < RotationUtils.horizontalFacingNames.length; ++i) {
                RotationUtils.horizontalFacingNames[i] = EnumFacing.func_176731_b(i).func_176610_l();
            }
        }
        return RotationUtils.horizontalFacingNames;
    }
    
    public static String[] getFacingNames() {
        if (RotationUtils.facingNames == null) {
            RotationUtils.facingNames = new String[6];
            for (int i = 0; i < RotationUtils.facingNames.length; ++i) {
                RotationUtils.facingNames[i] = EnumFacing.func_82600_a(i).func_176610_l();
            }
        }
        return RotationUtils.facingNames;
    }
    
    public static EnumFacing getFacing(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return EnumFacing.EAST;
            }
            case Y: {
                return EnumFacing.UP;
            }
            case Z: {
                return EnumFacing.NORTH;
            }
            default: {
                return null;
            }
        }
    }
    
    public static void setValue(final Tuple3d vec, final double value, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                vec.x = value;
                break;
            }
            case Y: {
                vec.y = value;
                break;
            }
            case Z: {
                vec.z = value;
                break;
            }
        }
    }
    
    public static void setValue(final Tuple3f vec, final float value, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                vec.x = value;
                break;
            }
            case Y: {
                vec.y = value;
                break;
            }
            case Z: {
                vec.z = value;
                break;
            }
        }
    }
    
    public static Vec3d setValue(final Vec3d vec, final double value, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return new Vec3d(value, vec.field_72448_b, vec.field_72449_c);
            }
            case Y: {
                return new Vec3d(vec.field_72450_a, value, vec.field_72449_c);
            }
            case Z: {
                return new Vec3d(vec.field_72450_a, vec.field_72448_b, value);
            }
            default: {
                return null;
            }
        }
    }
    
    public static BlockPos setValue(final BlockPos vec, final int value, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return new BlockPos(value, vec.func_177956_o(), vec.func_177952_p());
            }
            case Y: {
                return new BlockPos(vec.func_177958_n(), value, vec.func_177952_p());
            }
            case Z: {
                return new BlockPos(vec.func_177958_n(), vec.func_177956_o(), value);
            }
            default: {
                return null;
            }
        }
    }
    
    public static double get(final EnumFacing.Axis axis, final Tuple3d vec) {
        return get(axis, vec.x, vec.y, vec.z);
    }
    
    public static float get(final EnumFacing.Axis axis, final Tuple3f vec) {
        return get(axis, vec.x, vec.y, vec.z);
    }
    
    public static double get(final EnumFacing.Axis axis, final Vec3d vec) {
        return get(axis, vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
    }
    
    public static int get(final EnumFacing.Axis axis, final Vec3i vec) {
        return get(axis, vec.func_177958_n(), vec.func_177956_o(), vec.func_177952_p());
    }
    
    public static float get(final EnumFacing.Axis axis, final float x, final float y, final float z) {
        switch (axis) {
            case X: {
                return x;
            }
            case Y: {
                return y;
            }
            case Z: {
                return z;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public static double get(final EnumFacing.Axis axis, final double x, final double y, final double z) {
        switch (axis) {
            case X: {
                return x;
            }
            case Y: {
                return y;
            }
            case Z: {
                return z;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public static int get(final EnumFacing.Axis axis, final int x, final int y, final int z) {
        switch (axis) {
            case X: {
                return x;
            }
            case Y: {
                return y;
            }
            case Z: {
                return z;
            }
            default: {
                return 0;
            }
        }
    }
    
    public static EnumFacing.Axis getDifferentAxis(final EnumFacing.Axis one, final EnumFacing.Axis two) {
        switch (one) {
            case X: {
                if (two == EnumFacing.Axis.Y) {
                    return EnumFacing.Axis.Z;
                }
                return EnumFacing.Axis.Y;
            }
            case Y: {
                if (two == EnumFacing.Axis.X) {
                    return EnumFacing.Axis.Z;
                }
                return EnumFacing.Axis.X;
            }
            case Z: {
                if (two == EnumFacing.Axis.Y) {
                    return EnumFacing.Axis.X;
                }
                return EnumFacing.Axis.Y;
            }
            default: {
                return null;
            }
        }
    }
    
    public static EnumFacing.Axis getDifferentAxisFirst(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return EnumFacing.Axis.Y;
            }
            case Y: {
                return EnumFacing.Axis.Z;
            }
            case Z: {
                return EnumFacing.Axis.X;
            }
            default: {
                return axis;
            }
        }
    }
    
    public static EnumFacing.Axis getDifferentAxisSecond(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return EnumFacing.Axis.Z;
            }
            case Y: {
                return EnumFacing.Axis.X;
            }
            case Z: {
                return EnumFacing.Axis.Y;
            }
            default: {
                return axis;
            }
        }
    }
    
    public static EnumFacing.Axis rotate(final EnumFacing.Axis axis, final Rotation rotation) {
        if (axis == rotation.axis) {
            return axis;
        }
        switch (axis) {
            case X: {
                if (rotation.axis == EnumFacing.Axis.Y) {
                    return EnumFacing.Axis.Z;
                }
                return EnumFacing.Axis.Y;
            }
            case Y: {
                if (rotation.axis == EnumFacing.Axis.Z) {
                    return EnumFacing.Axis.X;
                }
                return EnumFacing.Axis.Y;
            }
            case Z: {
                if (rotation.axis == EnumFacing.Axis.X) {
                    return EnumFacing.Axis.Y;
                }
                return EnumFacing.Axis.X;
            }
            default: {
                return axis;
            }
        }
    }
    
    public static Rotation rotate(final Rotation rotation, final Rotation by) {
        final Vector3d vec = rotation.getVec();
        by.getMatrix().transform((Tuple3d)vec);
        return Rotation.getRotation(vec);
    }
    
    public static Rotation flip(final Rotation rotation, final EnumFacing.Axis axis) {
        return (rotation.axis == axis) ? rotation.getOpposite() : rotation;
    }
    
    public static EnumFacing rotate(final EnumFacing facing, final Rotation rotation) {
        final Vec3i rotatedNormal = new Vec3i(rotation.getMatrix().getX(facing.func_176730_m()), rotation.getMatrix().getY(facing.func_176730_m()), rotation.getMatrix().getZ(facing.func_176730_m()));
        for (final EnumFacing rotated : EnumFacing.field_82609_l) {
            if (rotated.func_176730_m().equals((Object)rotatedNormal)) {
                return rotated;
            }
        }
        return facing;
    }
    
    public static Vec3i rotate(final Vec3i vec, final Rotation rotation) {
        return rotation.getMatrix().transform(vec);
    }
    
    public static BlockPos rotate(final BlockPos vec, final Rotation rotation) {
        return rotation.getMatrix().transform(vec);
    }
    
    public static void rotate(final Vector3f vector, final Rotation rotation) {
        rotation.getMatrix().transform((Tuple3f)vector);
    }
    
    public static void rotate(final Vector3d vector, final Rotation rotation) {
        rotation.getMatrix().transform((Tuple3d)vector);
    }
    
    public static Vec3i flip(final Vec3i vec, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return new Vec3i(-vec.func_177958_n(), vec.func_177956_o(), vec.func_177952_p());
            }
            case Y: {
                return new Vec3i(vec.func_177958_n(), -vec.func_177956_o(), vec.func_177952_p());
            }
            case Z: {
                return new Vec3i(vec.func_177958_n(), vec.func_177956_o(), -vec.func_177952_p());
            }
            default: {
                return vec;
            }
        }
    }
    
    public static BlockPos flip(final BlockPos vec, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return new BlockPos(-vec.func_177958_n(), vec.func_177956_o(), vec.func_177952_p());
            }
            case Y: {
                return new BlockPos(vec.func_177958_n(), -vec.func_177956_o(), vec.func_177952_p());
            }
            case Z: {
                return new BlockPos(vec.func_177958_n(), vec.func_177956_o(), -vec.func_177952_p());
            }
            default: {
                return vec;
            }
        }
    }
    
    public static void flip(final Vector3f vec, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                vec.x = -vec.x;
                break;
            }
            case Y: {
                vec.y = -vec.y;
                break;
            }
            case Z: {
                vec.z = -vec.z;
                break;
            }
        }
    }
    
    public static void flip(final Vector3d vec, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                vec.x = -vec.x;
                break;
            }
            case Y: {
                vec.y = -vec.y;
                break;
            }
            case Z: {
                vec.z = -vec.z;
                break;
            }
        }
    }
    
    public static boolean isFacingPositive(final int index) {
        return index == 1 || index == 3 || index == 5;
    }
    
    public static EnumFacing.Axis getUAxisFromFacing(final EnumFacing facing) {
        switch (facing.func_176740_k()) {
            case X: {
                return EnumFacing.Axis.Z;
            }
            case Y: {
                return EnumFacing.Axis.X;
            }
            case Z: {
                return EnumFacing.Axis.X;
            }
            default: {
                return null;
            }
        }
    }
    
    public static EnumFacing.Axis getVAxisFromFacing(final EnumFacing facing) {
        switch (facing.func_176740_k()) {
            case X: {
                return EnumFacing.Axis.Y;
            }
            case Y: {
                return EnumFacing.Axis.Z;
            }
            case Z: {
                return EnumFacing.Axis.Y;
            }
            default: {
                return null;
            }
        }
    }
    
    public static float getUFromFacing(final EnumFacing facing, final float x, final float y, final float z) {
        switch (facing.func_176740_k()) {
            case X: {
                return z;
            }
            case Y: {
                return x;
            }
            case Z: {
                return x;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public static float getVFromFacing(final EnumFacing facing, final float x, final float y, final float z) {
        switch (facing.func_176740_k()) {
            case X: {
                return y;
            }
            case Y: {
                return z;
            }
            case Z: {
                return y;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public static EnumFacing.Axis getMirrorAxis(final Mirror mirrorIn) {
        switch (mirrorIn) {
            case FRONT_BACK: {
                return EnumFacing.Axis.X;
            }
            case LEFT_RIGHT: {
                return EnumFacing.Axis.Z;
            }
            default: {
                return null;
            }
        }
    }
    
    public static Rotation getRotation(final net.minecraft.util.Rotation rotationIn) {
        switch (rotationIn) {
            case CLOCKWISE_90: {
                return Rotation.Y_CLOCKWISE;
            }
            case CLOCKWISE_180: {
                return Rotation.Y_CLOCKWISE;
            }
            case COUNTERCLOCKWISE_90: {
                return Rotation.Y_COUNTER_CLOCKWISE;
            }
            default: {
                return null;
            }
        }
    }
    
    public static int getRotationCount(final net.minecraft.util.Rotation rotationIn) {
        if (rotationIn == net.minecraft.util.Rotation.CLOCKWISE_180) {
            return 2;
        }
        return 1;
    }
    
    public static EnumFacing.AxisDirection getOffset(final double d) {
        if (d > 0.0) {
            return EnumFacing.AxisDirection.POSITIVE;
        }
        if (d < 0.0) {
            return EnumFacing.AxisDirection.NEGATIVE;
        }
        return null;
    }
    
    static {
        RotationUtils.rotations = new BooleanRotation[3][4];
    }
    
    public enum BooleanRotation
    {
        X_PP(EnumFacing.Axis.X, 0, true, true), 
        X_NP(EnumFacing.Axis.X, 1, false, true), 
        X_NN(EnumFacing.Axis.X, 2, false, false), 
        X_PN(EnumFacing.Axis.X, 3, true, false), 
        Y_PP(EnumFacing.Axis.Y, 0, true, true), 
        Y_PN(EnumFacing.Axis.Y, 1, true, false), 
        Y_NN(EnumFacing.Axis.Y, 2, false, false), 
        Y_NP(EnumFacing.Axis.Y, 3, false, true), 
        Z_PP(EnumFacing.Axis.Z, 0, true, true), 
        Z_NP(EnumFacing.Axis.Z, 1, false, true), 
        Z_NN(EnumFacing.Axis.Z, 2, false, false), 
        Z_PN(EnumFacing.Axis.Z, 3, true, false);
        
        public final EnumFacing.Axis axis;
        private final int index;
        private final boolean positiveOne;
        private final boolean positiveTwo;
        
        private BooleanRotation(final EnumFacing.Axis axis, final int index, final boolean positiveOne, final boolean positiveTwo) {
            this.axis = axis;
            this.index = index;
            this.positiveOne = positiveOne;
            this.positiveTwo = positiveTwo;
            RotationUtils.rotations[axis.ordinal()][index] = this;
        }
        
        private static EnumFacing.Axis getOne(final EnumFacing.Axis axis) {
            switch (axis) {
                case X: {
                    return EnumFacing.Axis.Y;
                }
                case Y:
                case Z: {
                    return EnumFacing.Axis.X;
                }
                default: {
                    return null;
                }
            }
        }
        
        private static EnumFacing.Axis getTwo(final EnumFacing.Axis axis) {
            switch (axis) {
                case X:
                case Y: {
                    return EnumFacing.Axis.Z;
                }
                case Z: {
                    return EnumFacing.Axis.Y;
                }
                default: {
                    return null;
                }
            }
        }
        
        public BooleanRotation clockwise() {
            if (this.index == 3) {
                return RotationUtils.rotations[this.axis.ordinal()][0];
            }
            return RotationUtils.rotations[this.axis.ordinal()][this.index + 1];
        }
        
        public BooleanRotation counterClockwise() {
            if (this.index == 0) {
                return RotationUtils.rotations[this.axis.ordinal()][3];
            }
            return RotationUtils.rotations[this.axis.ordinal()][this.index - 1];
        }
        
        public EnumFacing clockwiseMaxFacing() {
            return this.getFacingInBetween(this.clockwise());
        }
        
        public EnumFacing counterMaxClockwiseFacing() {
            return this.getFacingInBetween(this.counterClockwise());
        }
        
        private EnumFacing getFacingInBetween(final BooleanRotation other) {
            if (this.positiveOne != other.positiveOne) {
                return EnumFacing.func_181076_a(this.positiveTwo ? EnumFacing.AxisDirection.POSITIVE : EnumFacing.AxisDirection.NEGATIVE, getTwo(this.axis));
            }
            if (this.positiveTwo != other.positiveTwo) {
                return EnumFacing.func_181076_a(this.positiveOne ? EnumFacing.AxisDirection.POSITIVE : EnumFacing.AxisDirection.NEGATIVE, getOne(this.axis));
            }
            throw new RuntimeException("Impossible to happen!");
        }
        
        public boolean is(final Vector3d vec) {
            return this.positiveOne == RotationUtils.get(getOne(this.axis), (Tuple3d)vec) >= 0.0 && this.positiveTwo == RotationUtils.get(getTwo(this.axis), (Tuple3d)vec) >= 0.0;
        }
        
        public static BooleanRotation getRotationState(final EnumFacing.Axis axis, final Vector3d vec) {
            final boolean positiveOne = RotationUtils.get(getOne(axis), (Tuple3d)vec) >= 0.0;
            final boolean positiveTwo = RotationUtils.get(getTwo(axis), (Tuple3d)vec) >= 0.0;
            for (int i = 0; i < RotationUtils.rotations[axis.ordinal()].length; ++i) {
                final BooleanRotation rotation = RotationUtils.rotations[axis.ordinal()][i];
                if (rotation.positiveOne == positiveOne && rotation.positiveTwo == positiveTwo) {
                    return rotation;
                }
            }
            return null;
        }
    }
}
