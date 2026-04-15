// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;

public class UV
{
    private static final float[] cornerUs;
    private static final float[] cornerVs;
    public float x;
    public float y;
    public float z;
    public float u;
    public float v;
    
    public UV(final Vec3d pos, final float u, final float v) {
        this((float)pos.field_72450_a, (float)pos.field_72448_b, (float)pos.field_72449_c, u, v);
    }
    
    public UV(final float x, final float y, final float z, final float u, final float v) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.u = u;
        this.v = v;
    }
    
    public UV(final float x, final float y, final float z, final int corner) {
        this(x, y, z, UV.cornerUs[corner], UV.cornerVs[corner]);
    }
    
    public UV(final float x, final float y, final float z, final int corner, final float u1, final float u2, final float v1, final float v2) {
        this(x, y, z, Math.min(u1, u2) + Math.abs(u2 - u1) * UV.cornerUs[corner], Math.min(v1, v2) + Math.abs(v2 - v1) * UV.cornerVs[corner]);
    }
    
    public static UV interpolate(final UV a, final UV b, final float p) {
        final float q = 1.0f - p;
        return new UV(a.x * p + b.x * q, a.y * p + b.y * q, a.z * p + b.z * q, a.u * p + b.u * q, a.v * p + b.v * q);
    }
    
    public static UV interpolateQuad(final UV[] uvs, final float u, final float v) {
        return interpolate(interpolate(uvs[0], uvs[1], u), interpolate(uvs[3], uvs[2], u), v);
    }
    
    public void setUVTextureBounds(final float u1, final float u2, final float v1, final float v2, final int corner) {
        this.u = u1 + (u2 - u1) * UV.cornerUs[corner];
        this.v = v1 + (v2 - v1) * UV.cornerVs[corner];
    }
    
    public UV add(final float d, final EnumFacing side) {
        return new UV(this.x + side.func_82601_c() * d, this.y + side.func_96559_d() * d, this.z + side.func_82599_e() * d, this.u, this.v);
    }
    
    @SideOnly(Side.CLIENT)
    public Vector3f toVector3f() {
        return new Vector3f(this.x, this.y, this.z);
    }
    
    public void offset(final float dx, final float dy, final float dz) {
        this.x += dx;
        this.y += dy;
        this.z += dz;
    }
    
    @Override
    public String toString() {
        return "UV{x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", u=" + this.u + ", v=" + this.v + '}';
    }
    
    public UV copy() {
        return new UV(this.x, this.y, this.z, this.u, this.v);
    }
    
    static {
        cornerUs = new float[] { 0.0f, 0.0f, 1.0f, 1.0f };
        cornerVs = new float[] { 0.0f, 1.0f, 1.0f, 0.0f };
    }
}
