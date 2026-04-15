// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.util.tesseract;

import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.thaumicadditions.client.util.planemath.Matrix4f;
import com.zeitheron.thaumicadditions.client.util.planemath.TrigMath;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import javax.vecmath.Vector4f;

public class Plane
{
    Vector4f[] vectors;
    
    public Plane(final Vector4f vec1, final Vector4f vec2, final Vector4f vec3, final Vector4f vec4) {
        this.vectors = new Vector4f[] { vec1, vec2, vec3, vec4 };
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final int color, final double radian) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        worldRenderer.func_181668_a(2, DefaultVertexFormats.field_181709_i);
        project(worldRenderer, rotYW(this.vectors[0], radian), 0, 0, color);
        project(worldRenderer, rotYW(this.vectors[1], radian), 0, 1, color);
        project(worldRenderer, rotYW(this.vectors[2], radian), 1, 1, color);
        project(worldRenderer, rotYW(this.vectors[3], radian), 1, 0, color);
        tessellator.func_78381_a();
    }
    
    private static Vector4f rotXW(final Vector4f v, final double angle) {
        return Matrix4f.from(TrigMath.cos(angle), 0.0f, 0.0f, TrigMath.sin(angle), 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, -TrigMath.sin(angle), 0.0f, 0.0f, TrigMath.cos(angle)).transform(v);
    }
    
    private static Vector4f rotZW(final Vector4f v, final double angle) {
        return Matrix4f.from(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, TrigMath.cos(angle), -TrigMath.sin(angle), 0.0f, 0.0f, TrigMath.sin(angle), TrigMath.cos(angle)).transform(v);
    }
    
    private static Vector4f rotYW(final Vector4f v, final double angle) {
        return Matrix4f.from(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, TrigMath.cos(angle), 0.0f, TrigMath.sin(angle), 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, -TrigMath.sin(angle), 0.0f, TrigMath.cos(angle)).transform(v);
    }
    
    private static Vector4f rotXY(final Vector4f v, final double angle) {
        return Matrix4f.from(TrigMath.cos(angle), -TrigMath.sin(angle), 0.0f, 0.0f, TrigMath.sin(angle), TrigMath.cos(angle), 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f).transform(v);
    }
    
    @SideOnly(Side.CLIENT)
    private static void project(final BufferBuilder buffer, final Vector4f vector, final int u, final int v, final int color) {
        final double scalar = 1.0 / (vector.getW() + 1.0f);
        final Vec3d vector2 = new Vec3d((double)vector.getX(), (double)vector.getY(), (double)vector.getZ()).func_186678_a(scalar);
        buffer.func_181662_b(vector2.field_72450_a, vector2.field_72448_b, vector2.field_72449_c).func_187315_a((double)u, (double)v).func_181666_a(ColorHelper.getRed(color), ColorHelper.getGreen(color), ColorHelper.getBlue(color), ColorHelper.getAlpha(color)).func_181675_d();
    }
}
