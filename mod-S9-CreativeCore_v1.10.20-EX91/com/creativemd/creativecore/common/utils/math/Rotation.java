// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math;

import javax.vecmath.Tuple3f;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import javax.vecmath.Tuple3d;
import javax.vecmath.Vector3d;
import net.minecraft.util.EnumFacing;

public enum Rotation
{
    X_CLOCKWISE(EnumFacing.Axis.X, new RotationMatrix(1, 0, 0, 0, 0, -1, 0, 1, 0), true) {
        @Override
        public Rotation getOpposite() {
            return Rotation$1.X_COUNTER_CLOCKWISE;
        }
    }, 
    X_COUNTER_CLOCKWISE(EnumFacing.Axis.X, new RotationMatrix(1, 0, 0, 0, 0, 1, 0, -1, 0), false) {
        @Override
        public Rotation getOpposite() {
            return Rotation$2.X_CLOCKWISE;
        }
    }, 
    Y_CLOCKWISE(EnumFacing.Axis.Y, new RotationMatrix(0, 0, 1, 0, 1, 0, -1, 0, 0), true) {
        @Override
        public Rotation getOpposite() {
            return Rotation.Y_COUNTER_CLOCKWISE;
        }
    }, 
    Y_COUNTER_CLOCKWISE(EnumFacing.Axis.Y, new RotationMatrix(0, 0, -1, 0, 1, 0, 1, 0, 0), false) {
        @Override
        public Rotation getOpposite() {
            return Rotation.Y_CLOCKWISE;
        }
    }, 
    Z_CLOCKWISE(EnumFacing.Axis.Z, new RotationMatrix(0, -1, 0, 1, 0, 0, 0, 0, 1), true) {
        @Override
        public Rotation getOpposite() {
            return Rotation.Z_COUNTER_CLOCKWISE;
        }
    }, 
    Z_COUNTER_CLOCKWISE(EnumFacing.Axis.Z, new RotationMatrix(0, 1, 0, -1, 0, 0, 0, 0, 1), false) {
        @Override
        public Rotation getOpposite() {
            return Rotation$6.Z_CLOCKWISE;
        }
    };
    
    public final EnumFacing.Axis axis;
    public final int direction;
    public final boolean clockwise;
    private final Vector3d vec;
    private final RotationMatrix rotationMatrix;
    
    public static Rotation getRotation(final EnumFacing.Axis axis, final boolean clockwise) {
        switch (axis) {
            case X: {
                return clockwise ? Rotation.X_CLOCKWISE : Rotation.X_COUNTER_CLOCKWISE;
            }
            case Y: {
                return clockwise ? Rotation.Y_CLOCKWISE : Rotation.Y_COUNTER_CLOCKWISE;
            }
            case Z: {
                return clockwise ? Rotation.Z_CLOCKWISE : Rotation.Z_COUNTER_CLOCKWISE;
            }
            default: {
                return null;
            }
        }
    }
    
    public static Rotation getRotation(final Vector3d vec) {
        if (vec.x > 0.0) {
            return Rotation.X_CLOCKWISE;
        }
        if (vec.x < 0.0) {
            return Rotation.X_COUNTER_CLOCKWISE;
        }
        if (vec.y > 0.0) {
            return Rotation.Y_CLOCKWISE;
        }
        if (vec.y < 0.0) {
            return Rotation.Y_COUNTER_CLOCKWISE;
        }
        if (vec.z > 0.0) {
            return Rotation.Z_CLOCKWISE;
        }
        if (vec.z < 0.0) {
            return Rotation.Z_COUNTER_CLOCKWISE;
        }
        return null;
    }
    
    private Rotation(final EnumFacing.Axis axis, final RotationMatrix matrix, final boolean clockwise) {
        this.rotationMatrix = matrix;
        this.axis = axis;
        this.clockwise = clockwise;
        this.direction = (clockwise ? 1 : -1);
        RotationUtils.setValue((Tuple3d)(this.vec = new Vector3d()), this.direction, axis);
    }
    
    public boolean getRotatedComponentPositive(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                if (this.rotationMatrix.m00 != 0) {
                    return this.rotationMatrix.m00 > 0;
                }
                if (this.rotationMatrix.m10 != 0) {
                    return this.rotationMatrix.m10 > 0;
                }
                return this.rotationMatrix.m20 > 0;
            }
            case Y: {
                if (this.rotationMatrix.m01 != 0) {
                    return this.rotationMatrix.m01 > 0;
                }
                if (this.rotationMatrix.m11 != 0) {
                    return this.rotationMatrix.m11 > 0;
                }
                return this.rotationMatrix.m21 > 0;
            }
            case Z: {
                if (this.rotationMatrix.m02 != 0) {
                    return this.rotationMatrix.m02 > 0;
                }
                if (this.rotationMatrix.m12 != 0) {
                    return this.rotationMatrix.m12 > 0;
                }
                return this.rotationMatrix.m22 > 0;
            }
            default: {
                return true;
            }
        }
    }
    
    public EnumFacing.Axis getRotatedComponent(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                if (this.rotationMatrix.m00 != 0) {
                    return EnumFacing.Axis.X;
                }
                if (this.rotationMatrix.m10 != 0) {
                    return EnumFacing.Axis.Y;
                }
                return EnumFacing.Axis.Z;
            }
            case Y: {
                if (this.rotationMatrix.m01 != 0) {
                    return EnumFacing.Axis.X;
                }
                if (this.rotationMatrix.m11 != 0) {
                    return EnumFacing.Axis.Y;
                }
                return EnumFacing.Axis.Z;
            }
            case Z: {
                if (this.rotationMatrix.m02 != 0) {
                    return EnumFacing.Axis.X;
                }
                if (this.rotationMatrix.m12 != 0) {
                    return EnumFacing.Axis.Y;
                }
                return EnumFacing.Axis.Z;
            }
            default: {
                return axis;
            }
        }
    }
    
    public boolean negativeX() {
        return (this.rotationMatrix.m00 != 0) ? (this.rotationMatrix.m00 < 0) : ((this.rotationMatrix.m01 != 0) ? (this.rotationMatrix.m01 < 0) : (this.rotationMatrix.m02 < 0));
    }
    
    public <T> T getX(final T x, final T y, final T z) {
        return (this.rotationMatrix.m00 != 0) ? x : ((this.rotationMatrix.m01 != 0) ? y : z);
    }
    
    public boolean negativeY() {
        return (this.rotationMatrix.m10 != 0) ? (this.rotationMatrix.m10 < 0) : ((this.rotationMatrix.m11 != 0) ? (this.rotationMatrix.m11 < 0) : (this.rotationMatrix.m12 < 0));
    }
    
    public <T> T getY(final T x, final T y, final T z) {
        return (this.rotationMatrix.m10 != 0) ? x : ((this.rotationMatrix.m11 != 0) ? y : z);
    }
    
    public boolean negativeZ() {
        return (this.rotationMatrix.m20 != 0) ? (this.rotationMatrix.m20 < 0) : ((this.rotationMatrix.m21 != 0) ? (this.rotationMatrix.m21 < 0) : (this.rotationMatrix.m22 < 0));
    }
    
    public <T> T getZ(final T x, final T y, final T z) {
        return (this.rotationMatrix.m20 != 0) ? x : ((this.rotationMatrix.m21 != 0) ? y : z);
    }
    
    public Vector3d getVec() {
        return new Vector3d(this.vec);
    }
    
    public RotationMatrix getMatrix() {
        return this.rotationMatrix;
    }
    
    public abstract Rotation getOpposite();
    
    public static class RotationMatrix
    {
        public int m00;
        public int m01;
        public int m02;
        public int m10;
        public int m11;
        public int m12;
        public int m20;
        public int m21;
        public int m22;
        
        public RotationMatrix(final int m00, final int m01, final int m02, final int m10, final int m11, final int m12, final int m20, final int m21, final int m22) {
            this.m00 = m00;
            this.m01 = m01;
            this.m02 = m02;
            this.m10 = m10;
            this.m11 = m11;
            this.m12 = m12;
            this.m20 = m20;
            this.m21 = m21;
            this.m22 = m22;
        }
        
        public RotationMatrix(final RotationMatrix m1, final RotationMatrix m2) {
            this.m00 = m1.m00 * m2.m00 + m1.m01 * m2.m10 + m1.m02 * m2.m20;
            this.m01 = m1.m00 * m2.m01 + m1.m01 * m2.m11 + m1.m02 * m2.m21;
            this.m02 = m1.m00 * m2.m02 + m1.m01 * m2.m12 + m1.m02 * m2.m22;
            this.m10 = m1.m10 * m2.m00 + m1.m11 * m2.m10 + m1.m12 * m2.m20;
            this.m11 = m1.m10 * m2.m01 + m1.m11 * m2.m11 + m1.m12 * m2.m21;
            this.m12 = m1.m10 * m2.m02 + m1.m11 * m2.m12 + m1.m12 * m2.m22;
            this.m20 = m1.m20 * m2.m00 + m1.m21 * m2.m10 + m1.m22 * m2.m20;
            this.m21 = m1.m20 * m2.m01 + m1.m21 * m2.m11 + m1.m22 * m2.m21;
            this.m22 = m1.m20 * m2.m02 + m1.m21 * m2.m12 + m1.m22 * m2.m22;
        }
        
        public int getX(final int[] vec) {
            return this.getX(vec[0], vec[1], vec[2]);
        }
        
        public int getX(final Vec3i vec) {
            return this.getX(vec.func_177958_n(), vec.func_177956_o(), vec.func_177952_p());
        }
        
        public int getX(final int x, final int y, final int z) {
            return x * this.m00 + y * this.m01 + z * this.m02;
        }
        
        public long getX(final long x, final long y, final long z) {
            return x * this.m00 + y * this.m01 + z * this.m02;
        }
        
        public int getY(final int[] vec) {
            return this.getY(vec[0], vec[1], vec[2]);
        }
        
        public int getY(final Vec3i vec) {
            return this.getY(vec.func_177958_n(), vec.func_177956_o(), vec.func_177952_p());
        }
        
        public int getY(final int x, final int y, final int z) {
            return x * this.m10 + y * this.m11 + z * this.m12;
        }
        
        public long getY(final long x, final long y, final long z) {
            return x * this.m10 + y * this.m11 + z * this.m12;
        }
        
        public int getZ(final int[] vec) {
            return this.getZ(vec[0], vec[1], vec[2]);
        }
        
        public int getZ(final Vec3i vec) {
            return this.getZ(vec.func_177958_n(), vec.func_177956_o(), vec.func_177952_p());
        }
        
        public int getZ(final int x, final int y, final int z) {
            return x * this.m20 + y * this.m21 + z * this.m22;
        }
        
        public long getZ(final long x, final long y, final long z) {
            return x * this.m20 + y * this.m21 + z * this.m22;
        }
        
        public BlockPos transform(final BlockPos vec) {
            final int x = vec.func_177958_n() * this.m00 + vec.func_177956_o() * this.m01 + vec.func_177952_p() * this.m02;
            final int y = vec.func_177958_n() * this.m10 + vec.func_177956_o() * this.m11 + vec.func_177952_p() * this.m12;
            final int z = vec.func_177958_n() * this.m20 + vec.func_177956_o() * this.m21 + vec.func_177952_p() * this.m22;
            return new BlockPos(x, y, z);
        }
        
        public Vec3i transform(final Vec3i vec) {
            final int x = vec.func_177958_n() * this.m00 + vec.func_177956_o() * this.m01 + vec.func_177952_p() * this.m02;
            final int y = vec.func_177958_n() * this.m10 + vec.func_177956_o() * this.m11 + vec.func_177952_p() * this.m12;
            final int z = vec.func_177958_n() * this.m20 + vec.func_177956_o() * this.m21 + vec.func_177952_p() * this.m22;
            return new Vec3i(x, y, z);
        }
        
        public void transform(final Tuple3f triple) {
            final float x = triple.x * this.m00 + triple.y * this.m01 + triple.z * this.m02;
            final float y = triple.x * this.m10 + triple.y * this.m11 + triple.z * this.m12;
            final float z = triple.x * this.m20 + triple.y * this.m21 + triple.z * this.m22;
            triple.set(x, y, z);
        }
        
        public void transform(final Tuple3d triple) {
            final double x = triple.x * this.m00 + triple.y * this.m01 + triple.z * this.m02;
            final double y = triple.x * this.m10 + triple.y * this.m11 + triple.z * this.m12;
            final double z = triple.x * this.m20 + triple.y * this.m21 + triple.z * this.m22;
            triple.set(x, y, z);
        }
        
        @Override
        public boolean equals(final Object object) {
            if (object instanceof RotationMatrix) {
                final RotationMatrix m1 = (RotationMatrix)object;
                return this.m00 == m1.m00 && this.m01 == m1.m01 && this.m02 == m1.m02 && this.m10 == m1.m10 && this.m11 == m1.m11 && this.m12 == m1.m12 && this.m20 == m1.m20 && this.m21 == m1.m21 && this.m22 == m1.m22;
            }
            return false;
        }
        
        @Override
        public String toString() {
            return this.m00 + ", " + this.m01 + ", " + this.m02 + "\n" + this.m10 + ", " + this.m11 + ", " + this.m12 + "\n" + this.m20 + ", " + this.m21 + ", " + this.m22 + "\n";
        }
    }
}
