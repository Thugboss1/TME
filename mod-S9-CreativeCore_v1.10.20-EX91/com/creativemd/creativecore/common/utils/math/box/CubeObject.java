// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.box;

import com.google.common.annotations.VisibleForTesting;
import javax.annotation.Nullable;
import net.minecraft.util.math.RayTraceResult;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.EnumFaceDirection;
import net.minecraft.util.math.BlockPos;
import javax.vecmath.Matrix3f;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector3f;
import com.creativemd.creativecore.common.utils.math.Rotation;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.AxisAlignedBB;

public class CubeObject
{
    public float minX;
    public float minY;
    public float minZ;
    public float maxX;
    public float maxY;
    public float maxZ;
    
    public CubeObject(final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ) {
        this.minX = minX;
        this.minY = minY;
        this.minZ = minZ;
        this.maxX = maxX;
        this.maxY = maxY;
        this.maxZ = maxZ;
    }
    
    public CubeObject(final AxisAlignedBB box) {
        this((float)box.field_72340_a, (float)box.field_72338_b, (float)box.field_72339_c, (float)box.field_72336_d, (float)box.field_72337_e, (float)box.field_72334_f);
    }
    
    public CubeObject() {
        this(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public CubeObject(final CubeObject cube) {
        this(cube.minX, cube.minY, cube.minZ, cube.maxX, cube.maxY, cube.maxZ, cube);
    }
    
    public CubeObject(final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ, final CubeObject cube) {
        this(minX, minY, minZ, maxX, maxY, maxZ);
        this.applyExtraCubeData(cube);
    }
    
    protected void applyExtraCubeData(final CubeObject cube) {
    }
    
    public void add(final Vec3d vec) {
        this.minX += (float)vec.field_72450_a;
        this.minY += (float)vec.field_72448_b;
        this.minZ += (float)vec.field_72449_c;
        this.maxX += (float)vec.field_72450_a;
        this.maxY += (float)vec.field_72448_b;
        this.maxZ += (float)vec.field_72449_c;
    }
    
    public void sub(final Vec3d vec) {
        this.minX -= (float)vec.field_72450_a;
        this.minY -= (float)vec.field_72448_b;
        this.minZ -= (float)vec.field_72449_c;
        this.maxX -= (float)vec.field_72450_a;
        this.maxY -= (float)vec.field_72448_b;
        this.maxZ -= (float)vec.field_72449_c;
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
    
    public Vec3d getSize() {
        return new Vec3d((double)(this.maxX - this.minX), (double)(this.maxY - this.minY), (double)(this.maxZ - this.minZ));
    }
    
    @Override
    public String toString() {
        return "cube[" + this.minX + ", " + this.minY + ", " + this.minZ + " -> " + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
    }
    
    public AxisAlignedBB getAxis() {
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
    
    public CubeObject offset(final BlockPos pos) {
        return new CubeObject(this.minX - pos.func_177958_n(), this.minY - pos.func_177956_o(), this.minZ - pos.func_177952_p(), this.maxX - pos.func_177958_n(), this.maxY - pos.func_177956_o(), this.maxZ - pos.func_177952_p(), this);
    }
    
    @SideOnly(Side.CLIENT)
    public Vector3f get(final EnumFaceDirection.VertexInformation info, final Vector3f output) {
        output.set(this.getVertexInformationPosition(info.field_179184_a), this.getVertexInformationPosition(info.field_179182_b), this.getVertexInformationPosition(info.field_179183_c));
        return output;
    }
    
    public float getVertexInformationPositionOffset(final int index, final Vec3i pos) {
        return this.getVertexInformationPosition(index) - RotationUtils.get(EnumFacing.func_82600_a(index).func_176740_k(), pos);
    }
    
    public float getVertexInformationPosition(final int index) {
        switch (EnumFacing.func_82600_a(index)) {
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
    
    public static CubeObject rotateCube(final CubeObject cube, final EnumFacing direction) {
        return rotateCube(cube, direction, new Vec3d(0.5, 0.5, 0.5));
    }
    
    public static CubeObject rotateCube(final CubeObject cube, final EnumFacing direction, final Vec3d center) {
        final CubeObject rotateCube = new CubeObject(cube);
        applyCubeRotation(rotateCube, direction, center);
        return rotateCube;
    }
    
    public static Vec3d applyVectorRotation(final Vec3d vector, final EnumFacing EnumFacing) {
        final double tempX = vector.field_72450_a;
        final double tempY = vector.field_72448_b;
        final double tempZ = vector.field_72449_c;
        double posX = tempX;
        double posY = tempY;
        double posZ = tempZ;
        switch (EnumFacing) {
            case UP: {
                posX = -tempY;
                posY = tempX;
                break;
            }
            case DOWN: {
                posX = tempY;
                posY = -tempX;
                break;
            }
            case SOUTH: {
                posX = -tempZ;
                posZ = tempX;
                break;
            }
            case NORTH: {
                posX = tempZ;
                posZ = -tempX;
                break;
            }
            case WEST: {
                posX = -tempX;
                posZ = -tempZ;
                break;
            }
        }
        return new Vec3d(posX, posY, posZ);
    }
    
    public static void applyCubeRotation(final CubeObject cube, final EnumFacing EnumFacing) {
        applyCubeRotation(cube, EnumFacing, new Vec3d(0.5, 0.5, 0.5));
    }
    
    public static void applyCubeRotation(final CubeObject cube, final EnumFacing EnumFacing, final Vec3d center) {
        float minX = cube.minX;
        float minY = cube.minY;
        float minZ = cube.minZ;
        float maxX = cube.maxX;
        float maxY = cube.maxY;
        float maxZ = cube.maxZ;
        if (center != null) {
            minX -= (float)center.field_72450_a;
            minY -= (float)center.field_72448_b;
            minZ -= (float)center.field_72449_c;
            maxX -= (float)center.field_72450_a;
            maxY -= (float)center.field_72448_b;
            maxZ -= (float)center.field_72449_c;
        }
        Vec3d min = applyVectorRotation(new Vec3d((double)minX, (double)minY, (double)minZ), EnumFacing);
        Vec3d max = applyVectorRotation(new Vec3d((double)maxX, (double)maxY, (double)maxZ), EnumFacing);
        if (center != null) {
            min = min.func_72441_c(center.field_72450_a, center.field_72448_b, center.field_72449_c);
            max = max.func_72441_c(center.field_72450_a, center.field_72448_b, center.field_72449_c);
        }
        if (min.field_72450_a < max.field_72450_a) {
            cube.minX = (float)min.field_72450_a;
            cube.maxX = (float)max.field_72450_a;
        }
        else {
            cube.minX = (float)max.field_72450_a;
            cube.maxX = (float)min.field_72450_a;
        }
        if (min.field_72448_b < max.field_72448_b) {
            cube.minY = (float)min.field_72448_b;
            cube.maxY = (float)max.field_72448_b;
        }
        else {
            cube.minY = (float)max.field_72448_b;
            cube.maxY = (float)min.field_72448_b;
        }
        if (min.field_72449_c < max.field_72449_c) {
            cube.minZ = (float)min.field_72449_c;
            cube.maxZ = (float)max.field_72449_c;
        }
        else {
            cube.minZ = (float)max.field_72449_c;
            cube.maxZ = (float)min.field_72449_c;
        }
    }
    
    @Nullable
    public RayTraceResult calculateIntercept(final Vec3d vecA, final Vec3d vecB) {
        Vec3d vec3d = this.collideWithXPlane(this.minX, vecA, vecB);
        EnumFacing enumfacing = EnumFacing.WEST;
        Vec3d vec3d2 = this.collideWithXPlane(this.maxX, vecA, vecB);
        if (vec3d2 != null && this.isClosest(vecA, vec3d, vec3d2)) {
            vec3d = vec3d2;
            enumfacing = EnumFacing.EAST;
        }
        vec3d2 = this.collideWithYPlane(this.minY, vecA, vecB);
        if (vec3d2 != null && this.isClosest(vecA, vec3d, vec3d2)) {
            vec3d = vec3d2;
            enumfacing = EnumFacing.DOWN;
        }
        vec3d2 = this.collideWithYPlane(this.maxY, vecA, vecB);
        if (vec3d2 != null && this.isClosest(vecA, vec3d, vec3d2)) {
            vec3d = vec3d2;
            enumfacing = EnumFacing.UP;
        }
        vec3d2 = this.collideWithZPlane(this.minZ, vecA, vecB);
        if (vec3d2 != null && this.isClosest(vecA, vec3d, vec3d2)) {
            vec3d = vec3d2;
            enumfacing = EnumFacing.NORTH;
        }
        vec3d2 = this.collideWithZPlane(this.maxZ, vecA, vecB);
        if (vec3d2 != null && this.isClosest(vecA, vec3d, vec3d2)) {
            vec3d = vec3d2;
            enumfacing = EnumFacing.SOUTH;
        }
        return (vec3d == null) ? null : new RayTraceResult(vec3d, enumfacing);
    }
    
    @VisibleForTesting
    boolean isClosest(final Vec3d p_186661_1_, @Nullable final Vec3d p_186661_2_, final Vec3d p_186661_3_) {
        return p_186661_2_ == null || p_186661_1_.func_72436_e(p_186661_3_) < p_186661_1_.func_72436_e(p_186661_2_);
    }
    
    @Nullable
    @VisibleForTesting
    Vec3d collideWithXPlane(final double p_186671_1_, final Vec3d p_186671_3_, final Vec3d p_186671_4_) {
        final Vec3d vec3d = p_186671_3_.func_72429_b(p_186671_4_, p_186671_1_);
        return (vec3d != null && this.intersectsWithYZ(vec3d)) ? vec3d : null;
    }
    
    @Nullable
    @VisibleForTesting
    Vec3d collideWithYPlane(final double p_186663_1_, final Vec3d p_186663_3_, final Vec3d p_186663_4_) {
        final Vec3d vec3d = p_186663_3_.func_72435_c(p_186663_4_, p_186663_1_);
        return (vec3d != null && this.intersectsWithXZ(vec3d)) ? vec3d : null;
    }
    
    @Nullable
    @VisibleForTesting
    Vec3d collideWithZPlane(final double p_186665_1_, final Vec3d p_186665_3_, final Vec3d p_186665_4_) {
        final Vec3d vec3d = p_186665_3_.func_72434_d(p_186665_4_, p_186665_1_);
        return (vec3d != null && this.intersectsWithXY(vec3d)) ? vec3d : null;
    }
    
    @VisibleForTesting
    public boolean intersectsWithYZ(final Vec3d vec) {
        return vec.field_72448_b >= this.minY && vec.field_72448_b <= this.maxY && vec.field_72449_c >= this.minZ && vec.field_72449_c <= this.maxZ;
    }
    
    @VisibleForTesting
    public boolean intersectsWithXZ(final Vec3d vec) {
        return vec.field_72450_a >= this.minX && vec.field_72450_a <= this.maxX && vec.field_72449_c >= this.minZ && vec.field_72449_c <= this.maxZ;
    }
    
    @VisibleForTesting
    public boolean intersectsWithXY(final Vec3d vec) {
        return vec.field_72450_a >= this.minX && vec.field_72450_a <= this.maxX && vec.field_72448_b >= this.minY && vec.field_72448_b <= this.maxY;
    }
}
