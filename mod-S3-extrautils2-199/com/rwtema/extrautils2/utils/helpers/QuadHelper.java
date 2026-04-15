// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.List;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuadRetextured;
import java.util.Collection;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.ForgeHooksClient;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.util.vector.Vector3f;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector4f;
import java.util.Arrays;
import javax.vecmath.Matrix4f;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import com.rwtema.extrautils2.backend.model.UV;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class QuadHelper
{
    public static BakedQuad buildBoxQuad(final VertexFormat format, final float x0, final float y0, final float z0, final float u0, final float v0, final float x1, final float y1, final float z1, final float u1, final float v1, final float x2, final float y2, final float z2, final float u2, final float v2, final float x3, final float y3, final float z3, final float u3, final float v3, final TextureAtlasSprite texture) {
        final Vec3d c = new Vec3d((double)((x2 + x3) / 2.0f), (double)((y2 + y3) / 2.0f), (double)((z2 + z3) / 2.0f));
        final Vec3d a = new Vec3d((double)x0, (double)y0, (double)z0).func_178788_d(c);
        final Vec3d b = new Vec3d((double)x1, (double)y1, (double)z1).func_178788_d(c);
        final Vec3d normal = a.func_72431_c(b);
        final EnumFacing side = EnumFacing.func_176737_a((float)normal.field_72450_a, (float)normal.field_72448_b, (float)normal.field_72449_c);
        return buildQuad(format, TRSRTransformation.identity(), side, -1, x0, y0, z0, u0, v0, x1, y1, z1, u1, v1, x2, y2, z2, u2, v2, x3, y3, z3, u3, v3, texture);
    }
    
    public static BakedQuad buildQuad(final VertexFormat format, final TRSRTransformation transform, final EnumFacing side, final int tint, final UV uv0, final UV uv1, final UV uv2, final UV uv3, final int c0, final int c1, final int c2, final int c3, final TextureAtlasSprite texture) {
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(format);
        putQuad(format, transform, side, tint, uv0.x, uv0.y, uv0.z, texture.func_94214_a((double)(16.0f * uv0.u)), texture.func_94207_b((double)(16.0f * uv0.v)), c0, uv1.x, uv1.y, uv1.z, texture.func_94214_a((double)(16.0f * uv1.u)), texture.func_94207_b((double)(16.0f * uv1.v)), c1, uv2.x, uv2.y, uv2.z, texture.func_94214_a((double)(16.0f * uv2.u)), texture.func_94207_b((double)(16.0f * uv2.v)), c2, uv3.x, uv3.y, uv3.z, texture.func_94214_a((double)(16.0f * uv3.u)), texture.func_94207_b((double)(16.0f * uv3.v)), c3, builder, texture);
        return (BakedQuad)builder.build();
    }
    
    public static BakedQuad buildQuad(final VertexFormat format, final TRSRTransformation transform, final EnumFacing side, final int tint, final float x0, final float y0, final float z0, final float u0, final float v0, final int c0, final float x1, final float y1, final float z1, final float u1, final float v1, final int c1, final float x2, final float y2, final float z2, final float u2, final float v2, final int c2, final float x3, final float y3, final float z3, final float u3, final float v3, final int c3, final TextureAtlasSprite texture) {
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(format);
        putQuad(format, transform, side, tint, x0, y0, z0, u0, v0, c0, x1, y1, z1, u1, v1, c1, x2, y2, z2, u2, v2, c2, x3, y3, z3, u3, v3, c3, builder, texture);
        return (BakedQuad)builder.build();
    }
    
    private static void putQuad(final VertexFormat format, final TRSRTransformation transform, final EnumFacing side, final int tint, final float x0, final float y0, final float z0, final float u0, final float v0, final int c0, final float x1, final float y1, final float z1, final float u1, final float v1, final int c1, final float x2, final float y2, final float z2, final float u2, final float v2, final int c2, final float x3, final float y3, final float z3, final float u3, final float v3, final int c3, final UnpackedBakedQuad.Builder builder, final TextureAtlasSprite texture) {
        builder.setTexture(texture);
        builder.setQuadTint(tint);
        builder.setQuadOrientation(side);
        putVertex(builder, format, transform, side, x0, y0, z0, u0, v0, c0);
        putVertex(builder, format, transform, side, x1, y1, z1, u1, v1, c1);
        putVertex(builder, format, transform, side, x2, y2, z2, u2, v2, c2);
        putVertex(builder, format, transform, side, x3, y3, z3, u3, v3, c3);
    }
    
    public static BakedQuad applyMatrixTransform(final BakedQuad input, final Matrix4f rotation) {
        final int[] vertexData = Arrays.copyOf(input.func_178209_a(), 28);
        final Vector4f vec = new Vector4f();
        for (int i = 0; i < 4; ++i) {
            vec.x = Float.intBitsToFloat(vertexData[i * 7 + 0]);
            vec.y = Float.intBitsToFloat(vertexData[i * 7 + 1]);
            vec.z = Float.intBitsToFloat(vertexData[i * 7 + 2]);
            vec.w = 1.0f;
            rotation.transform((Tuple4f)vec);
            vertexData[i * 7 + 0] = Float.floatToRawIntBits(vec.x);
            vertexData[i * 7 + 1] = Float.floatToRawIntBits(vec.y);
            vertexData[i * 7 + 2] = Float.floatToRawIntBits(vec.z);
        }
        return new BakedQuad(vertexData, input.func_178211_c(), input.func_178210_d(), input.func_187508_a(), input.shouldApplyDiffuseLighting(), input.getFormat());
    }
    
    public static void putVertex(final UnpackedBakedQuad.Builder builder, final VertexFormat format, final TRSRTransformation transform, final EnumFacing side, final float x, final float y, final float z, final float u, final float v, final int c) {
        final Vector4f vec = new Vector4f();
        for (int e = 0; e < format.func_177345_h(); ++e) {
            switch (format.func_177348_c(e).func_177375_c()) {
                case POSITION: {
                    vec.x = x;
                    vec.y = y;
                    vec.z = z;
                    vec.w = 1.0f;
                    transform.getMatrix().transform((Tuple4f)vec);
                    builder.put(e, new float[] { vec.x, vec.y, vec.z, vec.w });
                    break;
                }
                case COLOR: {
                    builder.put(e, new float[] { ColorHelper.getR(c) / 255.0f, ColorHelper.getG(c) / 255.0f, ColorHelper.getB(c) / 255.0f, ColorHelper.getA(c) / 255.0f });
                    break;
                }
                case UV: {
                    if (format.func_177348_c(e).func_177369_e() == 0) {
                        builder.put(e, new float[] { u, v, 0.0f, 1.0f });
                        break;
                    }
                }
                case NORMAL: {
                    builder.put(e, new float[] { (float)side.func_82601_c(), (float)side.func_96559_d(), (float)side.func_82599_e(), 0.0f });
                    break;
                }
                default: {
                    builder.put(e, new float[0]);
                    break;
                }
            }
        }
    }
    
    public static TRSRTransformation rotate(final float angle, final Vector3f axis, final TRSRTransformation transform) {
        final Matrix4f matrix = transform.getMatrix();
        return new TRSRTransformation(rotate(angle, axis, matrix, matrix));
    }
    
    public static Matrix4f rotate(final float angle, final Vector3f axis, final Matrix4f src, final Matrix4f dest) {
        return rotate(angle, axis.x, axis.y, axis.z, src, dest);
    }
    
    public static Matrix4f translate(final Matrix4f m, final float x, final float y, final float z) {
        m.m03 += x;
        m.m13 += y;
        m.m23 += z;
        return m;
    }
    
    public static Matrix4f scale(final Matrix4f m, final float scale) {
        m.m00 *= scale;
        m.m01 *= scale;
        m.m02 *= scale;
        m.m10 *= scale;
        m.m11 *= scale;
        m.m12 *= scale;
        m.m20 *= scale;
        m.m21 *= scale;
        m.m22 *= scale;
        m.m03 *= scale;
        m.m13 *= scale;
        m.m23 *= scale;
        return m;
    }
    
    public static Matrix4f rotate(final float angle, final float x_axis, final float y_axis, final float z_axis, final Matrix4f src, Matrix4f dest) {
        if (dest == null) {
            dest = new Matrix4f();
        }
        final float c = (float)Math.cos(angle);
        final float s = (float)Math.sin(angle);
        final float oneminusc = 1.0f - c;
        final float xy = x_axis * y_axis;
        final float yz = y_axis * z_axis;
        final float xz = x_axis * z_axis;
        final float xs = x_axis * s;
        final float ys = y_axis * s;
        final float zs = z_axis * s;
        final float f00 = x_axis * x_axis * oneminusc + c;
        final float f2 = xy * oneminusc + zs;
        final float f3 = xz * oneminusc - ys;
        final float f4 = xy * oneminusc - zs;
        final float f5 = y_axis * y_axis * oneminusc + c;
        final float f6 = yz * oneminusc + xs;
        final float f7 = xz * oneminusc + ys;
        final float f8 = yz * oneminusc - xs;
        final float f9 = z_axis * z_axis * oneminusc + c;
        final float t00 = src.m00 * f00 + src.m10 * f2 + src.m20 * f3;
        final float t2 = src.m01 * f00 + src.m11 * f2 + src.m21 * f3;
        final float t3 = src.m02 * f00 + src.m12 * f2 + src.m22 * f3;
        final float t4 = src.m03 * f00 + src.m13 * f2 + src.m23 * f3;
        final float t5 = src.m00 * f4 + src.m10 * f5 + src.m20 * f6;
        final float t6 = src.m01 * f4 + src.m11 * f5 + src.m21 * f6;
        final float t7 = src.m02 * f4 + src.m12 * f5 + src.m22 * f6;
        final float t8 = src.m03 * f4 + src.m13 * f5 + src.m23 * f6;
        final float t9 = src.m00 * f7 + src.m10 * f8 + src.m20 * f9;
        final float t10 = src.m01 * f7 + src.m11 * f8 + src.m21 * f9;
        final float t11 = src.m02 * f7 + src.m12 * f8 + src.m22 * f9;
        final float t12 = src.m03 * f7 + src.m13 * f8 + src.m23 * f9;
        dest.m00 = t00;
        dest.m01 = t2;
        dest.m02 = t3;
        dest.m03 = t4;
        dest.m10 = t5;
        dest.m11 = t6;
        dest.m12 = t7;
        dest.m13 = t8;
        dest.m20 = t9;
        dest.m21 = t10;
        dest.m22 = t11;
        dest.m23 = t12;
        return dest;
    }
    
    public static BakedQuad buildQuad(final VertexFormat format, final TRSRTransformation transform, final EnumFacing face, final int tint, final float x0, final float y0, final float z0, final float u0, final float v0, final float x1, final float y1, final float z1, final float u1, final float v1, final float x2, final float y2, final float z2, final float u2, final float v2, final float x3, final float y3, final float z3, final float u3, final float v3, final TextureAtlasSprite texture) {
        return buildQuad(format, transform, face, tint, x0, y0, z0, u0, v0, x1, y1, z1, u1, v1, x2, y2, z2, u2, v2, x3, y3, z3, u3, v3, -1, texture);
    }
    
    public static BakedQuad buildQuad(final VertexFormat format, final TRSRTransformation transform, final EnumFacing face, final int tint, final float x0, final float y0, final float z0, final float u0, final float v0, final float x1, final float y1, final float z1, final float u1, final float v1, final float x2, final float y2, final float z2, final float u2, final float v2, final float x3, final float y3, final float z3, final float u3, final float v3, final int color, final TextureAtlasSprite texture) {
        return buildQuad(format, transform, face, tint, x0, y0, z0, u0, v0, color, x1, y1, z1, u1, v1, color, x2, y2, z2, u2, v2, color, x3, y3, z3, u3, v3, color, texture);
    }
    
    public static BakedQuad reverse(final BakedQuad input) {
        final int[] vertexData = input.func_178209_a();
        final int[] v = new int[28];
        int col;
        if (input.func_178210_d() == EnumFacing.UP) {
            col = -8355712;
        }
        else if (input.func_178210_d() == EnumFacing.DOWN) {
            col = -1;
        }
        else {
            col = 0;
        }
        for (int i = 0; i < 4; ++i) {
            System.arraycopy(vertexData, (3 - i) * 7, v, i * 7, 7);
            if (col != 0) {
                v[i * 7 + 3] = col;
            }
        }
        return new BakedQuad(v, input.func_178211_c(), input.func_178210_d(), input.func_187508_a(), input.shouldApplyDiffuseLighting(), input.getFormat());
    }
    
    public static float getFaceBrightness(final float x, final float y, final float z) {
        final float[] norm = LightMathHelper.norm(x, y, z);
        return getFaceBrightnessNorm(norm[0], norm[1], norm[2]);
    }
    
    public static float getFaceBrightnessNorm(final float a, final float b, final float c) {
        return a * a * 0.6f + b * b * 0.75f + 0.25f * b + c * c * 0.8f;
    }
    
    public static int getFaceShadeColor(final float x, final float y, final float z) {
        final float f = getFaceBrightness(x, y, z);
        final int i = MathHelper.func_76125_a((int)(f * 255.0f), 0, 255);
        return 0xFF000000 | i << 16 | i << 8 | i;
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public static BakedQuad createBakedQuad(final UV[] vecs, final String texture, final boolean addShading, final int tint) {
        final Vector3f a = new Vector3f();
        final Vector3f b = new Vector3f();
        final Vector3f c = new Vector3f();
        Vector3f.sub(vecs[1].toVector3f(), vecs[0].toVector3f(), a);
        Vector3f.sub(vecs[2].toVector3f(), vecs[0].toVector3f(), b);
        Vector3f.cross(a, b, c);
        final EnumFacing facing = EnumFacing.func_176737_a(c.x, c.y, c.z);
        TextureAtlasSprite sprite = (TextureAtlasSprite)Textures.sprites.get((Object)texture);
        if (sprite == null) {
            sprite = Textures.MISSING_SPRITE;
        }
        final int col = addShading ? getFaceShadeColor(c.x, c.y, c.z) : -1;
        final int[] vertex = new int[28];
        for (int i = 0; i < 4; ++i) {
            vertex[i * 7] = Float.floatToRawIntBits(vecs[i].x);
            vertex[i * 7 + 1] = Float.floatToRawIntBits(vecs[i].y);
            vertex[i * 7 + 2] = Float.floatToRawIntBits(vecs[i].z);
            vertex[i * 7 + 3] = col;
            vertex[i * 7 + 4] = Float.floatToRawIntBits(sprite.func_94214_a((double)(vecs[i].u * 16.0f)));
            vertex[i * 7 + 5] = Float.floatToRawIntBits(sprite.func_94207_b((double)(16.0f - vecs[i].v * 16.0f)));
        }
        ForgeHooksClient.fillNormal(vertex, facing);
        return new BakedQuad(vertex, tint, facing, sprite, false, DefaultVertexFormats.field_176599_b);
    }
    
    public static void rotate(final float ang, final javax.vecmath.Vector3f orbit_axis, final Matrix4f mat) {
        rotate(ang, orbit_axis.x, orbit_axis.y, orbit_axis.z, mat, mat);
    }
    
    public static Collection<? extends BakedQuad> trySplitQuad(final BakedQuad quad, final TextureAtlasSprite newsprite) {
        final TextureAtlasSprite sprite = quad.func_187508_a();
        if (NullHelper.nullable(sprite) == null) {
            return (Collection<? extends BakedQuad>)ImmutableList.of((Object)new BakedQuadRetextured(quad, newsprite));
        }
        final int uMax = sprite.func_94211_a();
        final int vMax = sprite.func_94216_b();
        final VertexFormat format = quad.getFormat();
        int[] pixels = sprite.func_147965_a(0)[0];
        int offset_position = format.func_177343_g().indexOf(DefaultVertexFormats.field_181713_m);
        int offset_color = format.func_177343_g().indexOf(DefaultVertexFormats.field_181714_n);
        int offset_tex = format.func_177343_g().indexOf(DefaultVertexFormats.field_181715_o);
        if (offset_position == -1 || offset_color == -1 || offset_tex == -1) {
            return (Collection<? extends BakedQuad>)ImmutableList.of((Object)new BakedQuadRetextured(quad, newsprite));
        }
        offset_position = format.func_181720_d(offset_position) / 4;
        offset_color = format.func_181720_d(offset_color) / 4;
        offset_tex = format.func_181720_d(offset_tex) / 4;
        final int[] vertexData = quad.func_178209_a();
        final UV[] vecs = new UV[4];
        final float uh = 1.0f / (sprite.func_94212_f() - sprite.func_94209_e());
        final float vh = 1.0f / (sprite.func_94210_h() - sprite.func_94206_g());
        for (int i = 0; i < 4; ++i) {
            final int nextOffset = format.func_181719_f() * i;
            vecs[i] = new UV(Float.intBitsToFloat(vertexData[offset_position + nextOffset]), Float.intBitsToFloat(vertexData[offset_position + 1 + nextOffset]), Float.intBitsToFloat(vertexData[offset_position + 2 + nextOffset]), MathHelper.func_76131_a((Float.intBitsToFloat(vertexData[offset_tex + nextOffset]) - sprite.func_94209_e()) * uh, 0.0f, 1.0f), MathHelper.func_76131_a((Float.intBitsToFloat(vertexData[offset_tex + 1 + nextOffset]) - sprite.func_94206_g()) * vh, 0.0f, 1.0f));
        }
        float umin = Float.POSITIVE_INFINITY;
        float vmin = Float.POSITIVE_INFINITY;
        float umax = Float.NEGATIVE_INFINITY;
        float vmax = Float.NEGATIVE_INFINITY;
        for (final UV vec : vecs) {
            umin = Math.min(umin, vec.u);
            vmin = Math.min(vmin, vec.v);
            umax = Math.max(umax, vec.u);
            vmax = Math.max(vmax, vec.v);
        }
        final int u_lower = MathHelper.func_76141_d(umin * 16.0f);
        final int u_upper = MathHelper.func_76123_f(umax * 16.0f);
        final int v_lower = MathHelper.func_76141_d(vmin * 16.0f);
        final int v_upper = MathHelper.func_76123_f(vmax * 16.0f);
        if (u_upper - umax * 16.0f < 0.001) {
            umax = u_upper / 16.0f;
        }
        if (v_upper - vmax * 16.0f < 0.001) {
            vmax = v_upper / 16.0f;
        }
        if (u_lower == u_upper || v_lower == v_upper) {
            return (Collection<? extends BakedQuad>)ImmutableList.of((Object)new BakedQuadRetextured(quad, newsprite));
        }
        final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
        final int j = Math.max(u_upper - u_lower, v_upper - v_lower);
        final int u_m = MathHelper.func_76123_f(Math.max(Math.abs(vecs[1].u - vecs[0].u), Math.abs(vecs[1].v - vecs[0].v)) * 16.0f);
        final int v_m = MathHelper.func_76123_f(Math.max(Math.abs(vecs[2].u - vecs[3].u), Math.abs(vecs[2].v - vecs[3].v)) * 16.0f);
        for (int du = 0; du < u_m; ++du) {
            for (int dv = 0; dv < v_m; ++dv) {
                final float u0 = du / (float)u_m;
                final float v0 = dv / (float)j;
                final float u2 = (du + 1) / (float)u_m;
                final float v2 = (dv + 1) / (float)v_m;
                final UV[] uvs = { UV.interpolateQuad(vecs, u0, v0), UV.interpolateQuad(vecs, u2, v0), UV.interpolateQuad(vecs, u2, v2), UV.interpolateQuad(vecs, u0, v2) };
                final UV center_uv = UV.interpolateQuad(uvs, 0.5f, 0.5f);
                final int center_u = MathHelper.func_76125_a(MathHelper.func_76125_a(Math.round(center_uv.u * 16.0f - 0.05f), u_lower, u_upper), 0, uMax - 1);
                final int center_v = MathHelper.func_76125_a(MathHelper.func_76125_a(Math.round(center_uv.v * 16.0f - 0.05f), v_lower, v_upper), 0, vMax - 1);
                final int i2 = center_u + center_v * uMax;
                if (i2 < 0 || i2 >= pixels.length) {
                    pixels = pixels;
                }
                else {
                    final int color = pixels[i2];
                    final int alpha = color >> 24 & 0xFF;
                    if (alpha > 4) {
                        final int b = ColorHelper.brightness(color) * 120 / 256 + 136;
                        final int new_color = ColorHelper.color(b, b, b, alpha);
                        builder.add((Object)buildQuad(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), quad.func_178210_d(), quad.func_178211_c(), uvs[0], uvs[1], uvs[2], uvs[3], new_color, new_color, new_color, new_color, newsprite));
                    }
                }
            }
        }
        return (Collection<? extends BakedQuad>)builder.build();
    }
    
    public static List<BakedQuad> buildFrontQuads(final TextureAtlasSprite sprite, final TextureAtlasSprite override) {
        final int uMax = sprite.func_94211_a();
        final int vMax = sprite.func_94216_b();
        final VertexFormat format = DefaultVertexFormats.field_176599_b;
        final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
        final int[] pixels = sprite.func_147965_a(0)[0];
        for (int v = 0; v < vMax; ++v) {
            for (int u = 0; u < uMax; ++u) {
                int color = pixels[u + (vMax - 1 - v) * uMax];
                final int alpha = color >> 24 & 0xFF;
                if (alpha != 0) {
                    final float u2 = u / (float)uMax;
                    final float u3 = (u + 1.0f) / uMax;
                    final float v2 = v / (float)vMax;
                    final float v3 = (v + 1.0f) / vMax;
                    final float ou0 = override.func_94214_a((double)(16.0f * u2));
                    final float ou2 = override.func_94214_a((double)(16.0f * u3));
                    final float ov0 = override.func_94207_b((double)(16.0f * v2));
                    final float ov2 = override.func_94207_b((double)(16.0f * v3));
                    int b = 255;
                    Label_0279: {
                        if (u != 0 && v != 0 && u != uMax - 1 && v != vMax - 1) {
                            for (int du = -1; du <= 1; ++du) {
                                for (int dv = -1; dv <= 1; ++dv) {
                                    if ((pixels[u + du + (vMax - 1 - v + dv) * uMax] >> 24 & 0xFF) == 0x0) {
                                        if (du == 0 || dv == 0) {
                                            b = 120;
                                            break Label_0279;
                                        }
                                        b = 200;
                                    }
                                }
                            }
                        }
                    }
                    b = (ColorHelper.brightness(color) * 40 + b * 216) / 256;
                    color = ColorHelper.color(b, b, b, alpha);
                    builder.add((Object)buildQuad(format, TRSRTransformation.identity(), EnumFacing.NORTH, -1, u2, v2, 0.46875f, ou0, ov2, u3, v2, 0.46875f, ou2, ov2, u3, v3, 0.46875f, ou2, ov0, u2, v3, 0.46875f, ou0, ov0, color, sprite));
                    builder.add((Object)buildQuad(format, TRSRTransformation.identity(), EnumFacing.SOUTH, -1, u2, v2, 0.53125f, ou0, ov2, u2, v3, 0.53125f, ou0, ov0, u3, v3, 0.53125f, ou2, ov0, u3, v2, 0.53125f, ou2, ov2, color, sprite));
                }
            }
        }
        return (List<BakedQuad>)builder.build();
    }
}
