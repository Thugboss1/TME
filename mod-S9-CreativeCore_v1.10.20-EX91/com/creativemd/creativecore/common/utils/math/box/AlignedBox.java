// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.box;

import net.minecraft.util.math.BlockPos;
import javax.vecmath.Matrix3f;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector3f;
import com.creativemd.creativecore.common.utils.math.Rotation;
import net.minecraft.util.math.Vec3i;
import javax.vecmath.Vector3d;
import net.minecraft.util.math.AxisAlignedBB;

public class AlignedBox
{
    public float minX;
    public float minY;
    public float minZ;
    public float maxX;
    public float maxY;
    public float maxZ;
    
    public AlignedBox(final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ) {
        this.minX = minX;
        this.minY = minY;
        this.minZ = minZ;
        this.maxX = maxX;
        this.maxY = maxY;
        this.maxZ = maxZ;
    }
    
    public AlignedBox(final AxisAlignedBB box) {
        this((float)box.field_72340_a, (float)box.field_72338_b, (float)box.field_72339_c, (float)box.field_72336_d, (float)box.field_72337_e, (float)box.field_72334_f);
    }
    
    public AlignedBox() {
        this(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public AlignedBox(final AlignedBox cube) {
        this(cube.minX, cube.minY, cube.minZ, cube.maxX, cube.maxY, cube.maxZ);
    }
    
    public void add(final Vector3d vec) {
        this.minX += (float)vec.x;
        this.minY += (float)vec.y;
        this.minZ += (float)vec.z;
        this.maxX += (float)vec.x;
        this.maxY += (float)vec.y;
        this.maxZ += (float)vec.z;
    }
    
    public void sub(final Vector3d vec) {
        this.minX -= (float)vec.x;
        this.minY -= (float)vec.y;
        this.minZ -= (float)vec.z;
        this.maxX -= (float)vec.x;
        this.maxY -= (float)vec.y;
        this.maxZ -= (float)vec.z;
    }
    
    public void add(final Vec3i vec) {
        this.minX += vec.func_177958_n();
        this.minY += vec.func_177956_o();
        this.minZ += vec.func_177952_p();
        this.maxX += vec.func_177958_n();
        this.maxY += vec.func_177956_o();
        this.maxZ += vec.func_177952_p();
    }
    
    public void sub(final Vec3i vec) {
        this.minX -= vec.func_177958_n();
        this.minY -= vec.func_177956_o();
        this.minZ -= vec.func_177952_p();
        this.maxX -= vec.func_177958_n();
        this.maxY -= vec.func_177956_o();
        this.maxZ -= vec.func_177952_p();
    }
    
    public Vector3d getSize() {
        return new Vector3d((double)(this.maxX - this.minX), (double)(this.maxY - this.minY), (double)(this.maxZ - this.minZ));
    }
    
    @Override
    public String toString() {
        return "cube[" + this.minX + ", " + this.minY + ", " + this.minZ + " -> " + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
    }
    
    public AxisAlignedBB getBB() {
        return new AxisAlignedBB((double)this.minX, (double)this.minY, (double)this.minZ, (double)this.maxX, (double)this.maxY, (double)this.maxZ);
    }
    
    public void rotate(final Rotation rotation, final Vector3f center) {
        final Vector3f low = new Vector3f(this.minX, this.minY, this.minZ);
        final Vector3f high = new Vector3f(this.maxX, this.maxY, this.maxZ);
        low.sub((Tuple3f)center);
        high.sub((Tuple3f)center);
        rotation.getMatrix().transform((Tuple3f)low);
        rotation.getMatrix().transform((Tuple3f)high);
        low.add((Tuple3f)center);
        high.add((Tuple3f)center);
        this.set(low.x, low.y, low.z, high.x, high.y, high.z);
    }
    
    public void rotate(EnumFacing facing, final Vector3f center) {
        final Matrix3f matrix = new Matrix3f();
        if (facing.func_176740_k() == EnumFacing.Axis.X) {
            facing = facing.func_176734_d();
        }
        matrix.rotY((float)Math.toRadians(facing.func_185119_l()));
        this.rotate(matrix, center);
    }
    
    public void rotate(final Matrix3f matrix, final Vector3f center) {
        final Vector3f low = new Vector3f(this.minX, this.minY, this.minZ);
        final Vector3f high = new Vector3f(this.maxX, this.maxY, this.maxZ);
        low.sub((Tuple3f)center);
        high.sub((Tuple3f)center);
        matrix.transform((Tuple3f)low);
        matrix.transform((Tuple3f)high);
        low.add((Tuple3f)center);
        high.add((Tuple3f)center);
        this.set(low.x, low.y, low.z, high.x, high.y, high.z);
    }
    
    public void set(final float x, final float y, final float z, final float x2, final float y2, final float z2) {
        this.minX = Math.min(x, x2);
        this.minY = Math.min(y, y2);
        this.minZ = Math.min(z, z2);
        this.maxX = Math.max(x, x2);
        this.maxY = Math.max(y, y2);
        this.maxZ = Math.max(z, z2);
    }
    
    public BlockPos getOffset() {
        return new BlockPos((double)this.minX, (double)this.minY, (double)this.minZ);
    }
    
    public float getValueOfFacing(final EnumFacing facing) {
        switch (facing) {
            case EAST: {
                return this.maxX;
            }
            case WEST: {
                return this.minX;
            }
            case UP: {
                return this.maxY;
            }
            case DOWN: {
                return this.minY;
            }
            case SOUTH: {
                return this.maxZ;
            }
            case NORTH: {
                return this.minZ;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public float getSize(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return this.maxX - this.minX;
            }
            case Y: {
                return this.maxY - this.minY;
            }
            case Z: {
                return this.maxZ - this.minZ;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public void setMin(final EnumFacing.Axis axis, final float value) {
        switch (axis) {
            case X: {
                this.minX = value;
                break;
            }
            case Y: {
                this.minY = value;
                break;
            }
            case Z: {
                this.minZ = value;
                break;
            }
        }
    }
    
    public float getMin(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return this.minX;
            }
            case Y: {
                return this.minY;
            }
            case Z: {
                return this.minZ;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public void setMax(final EnumFacing.Axis axis, final float value) {
        switch (axis) {
            case X: {
                this.maxX = value;
                break;
            }
            case Y: {
                this.maxY = value;
                break;
            }
            case Z: {
                this.maxZ = value;
                break;
            }
        }
    }
    
    public float getMax(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return this.maxX;
            }
            case Y: {
                return this.maxY;
            }
            case Z: {
                return this.maxZ;
            }
            default: {
                return 0.0f;
            }
        }
    }
}
