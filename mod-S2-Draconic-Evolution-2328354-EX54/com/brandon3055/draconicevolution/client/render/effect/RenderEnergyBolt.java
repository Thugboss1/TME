// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.effect;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Random;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.brandonscore.lib.Vec3D;

public class RenderEnergyBolt
{
    public static void renderBoltBetween(final Vec3D point1, final Vec3D point2, final double scale, final double maxDeflection, final int maxSegments, final long boltSeed, final boolean corona) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final Random random = new Random(boltSeed);
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 200.0f, 200.0f);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        final double distance = Utils.getDistanceAtoB(point1, point2);
        final Vec3D dirVec = Vec3D.getDirectionVec(point1, point2);
        final Vec3D invDir = new Vec3D(1.0, 1.0, 1.0).subtract(dirVec);
        final Vec3D[] vectors = new Vec3D[maxSegments / 2 + random.nextInt(maxSegments / 2)];
        vectors[0] = point1;
        vectors[vectors.length - 1] = point2;
        for (int i = 1; i < vectors.length - 1; ++i) {
            final double pos = i / (double)vectors.length * distance;
            final Vec3D point3 = point1.copy();
            point3.add(dirVec.copy().multiply(pos, pos, pos));
            final double randX = (-0.5 + random.nextDouble()) * maxDeflection * invDir.x;
            final double randY = (-0.5 + random.nextDouble()) * maxDeflection * invDir.y;
            final double randZ = (-0.5 + random.nextDouble()) * maxDeflection * invDir.z;
            point3.add(randX, randY, randZ);
            vectors[i] = point3;
        }
        final double rScale = scale * (0.5 + random.nextDouble() * 0.5);
        for (int j = 1; j < vectors.length; ++j) {
            drawBoltSegment(tessellator, vectors[j - 1], vectors[j], (float)rScale);
        }
        if (corona) {
            final Vec3D[][] coronaVecs = new Vec3D[2 + random.nextInt(4)][2 + random.nextInt(3)];
            for (int k = 0; k < coronaVecs.length; ++k) {
                coronaVecs[k][0] = point1;
                final double d = distance / (2.0 + random.nextDouble() * 2.0);
                for (int v = 1; v < coronaVecs[k].length; ++v) {
                    final double pos2 = v / (double)coronaVecs[k].length * d;
                    final Vec3D point4 = point1.copy();
                    point4.add(dirVec.copy().multiply(pos2, pos2, pos2));
                    final double randX2 = (-0.5 + random.nextDouble()) * maxDeflection * invDir.x * 0.5;
                    final double randY2 = (-0.5 + random.nextDouble()) * maxDeflection * invDir.y * 0.5;
                    final double randZ2 = (-0.5 + random.nextDouble()) * maxDeflection * invDir.z * 0.5;
                    point4.add(randX2, randY2, randZ2);
                    coronaVecs[k][v] = point4;
                }
            }
            for (int k = 0; k < coronaVecs.length; ++k) {
                final float f = 0.1f + random.nextFloat() * 0.5f;
                for (int v2 = 1; v2 < coronaVecs[k].length; ++v2) {
                    drawBoltSegment(tessellator, coronaVecs[k][v2 - 1], coronaVecs[k][v2], (float)scale * f);
                }
            }
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179145_e();
        GlStateManager.func_179098_w();
    }
    
    public static void renderCorona(final Vec3D source, final Vec3D target, final double scale, final double maxDeflection, final int maxSegments, final long boltSeed) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final Random random = new Random(boltSeed);
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        GlStateManager.func_179147_l();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 200.0f, 200.0f);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        final double distance = Utils.getDistanceAtoB(source, target);
        final Vec3D dirVec = Vec3D.getDirectionVec(source, target);
        final Vec3D invDir = new Vec3D(1.0, 1.0, 1.0).subtract(dirVec);
        final Vec3D[][] coronaVecs = new Vec3D[2 + random.nextInt(maxSegments * 2)][2 + random.nextInt(2)];
        for (int i = 0; i < coronaVecs.length; ++i) {
            coronaVecs[i][0] = source;
            final Vec3D newDir = invDir.copy();
            newDir.multiply(0.9 + random.nextDouble() * 0.5, 0.9 + random.nextDouble() * 0.5, 0.9 + random.nextDouble() * 0.5);
            for (int v = 1; v < coronaVecs[i].length; ++v) {
                final double pos = v / (double)coronaVecs[i].length * distance;
                final Vec3D point = source.copy();
                point.add(dirVec.copy().multiply(pos, pos, pos));
                final double randX = (-0.5 + random.nextDouble()) * maxDeflection * newDir.x;
                final double randY = (-0.5 + random.nextDouble()) * maxDeflection * newDir.y;
                final double randZ = (-0.5 + random.nextDouble()) * maxDeflection * newDir.z;
                point.add(randX, randY, randZ);
                coronaVecs[i][v] = point;
            }
        }
        for (int i = 0; i < coronaVecs.length; ++i) {
            final float f = 0.1f + random.nextFloat() * 0.5f;
            for (int v = 1; v < coronaVecs[i].length; ++v) {
                drawBoltSegment(tessellator, coronaVecs[i][v - 1], coronaVecs[i][v], (float)scale * f);
            }
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179145_e();
        GlStateManager.func_179098_w();
    }
    
    private static void drawBoltSegment(final Tessellator tessellator, final Vec3D p1, final Vec3D p2, final float scale) {
        final BufferBuilder buffer = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(p1.x, p1.y, p1.z);
        final double dist = Utils.getDistanceAtoB(p1, p2);
        final float xd = (float)(p1.x - p2.x);
        final float yd = (float)(p1.y - p2.y);
        final float zd = (float)(p1.z - p2.z);
        final double var7 = MathHelper.func_76133_a((double)(xd * xd + zd * zd));
        final float rotYaw = (float)(Math.atan2(xd, zd) * 180.0 / 3.141592653589793);
        final float rotPitch = (float)(Math.atan2(yd, var7) * 180.0 / 3.141592653589793);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(180.0f + rotYaw, 0.0f, 0.0f, -1.0f);
        GlStateManager.func_179114_b(rotPitch, 1.0f, 0.0f, 0.0f);
        buffer.func_181668_a(5, DefaultVertexFormats.field_181706_f);
        for (int i = 0; i <= 9; ++i) {
            final float f = (i + 1.0f) / 9.0f;
            final float verX = MathHelper.func_76126_a(i % 3 * 3.1415927f * 2.0f / 3.0f) * f * scale;
            final float verZ = MathHelper.func_76134_b(i % 3 * 3.1415927f * 2.0f / 3.0f) * f * scale;
            buffer.func_181662_b((double)verX, dist, (double)verZ).func_181666_a(0.35f, 0.65f, 0.9f, 0.3f).func_181675_d();
            buffer.func_181662_b((double)verX, 0.0, (double)verZ).func_181666_a(0.35f, 0.65f, 0.9f, 0.3f).func_181675_d();
        }
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
    }
}
