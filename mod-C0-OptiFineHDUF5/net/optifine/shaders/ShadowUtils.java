// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import java.util.List;
import java.util.Arrays;
import java.util.Iterator;

public class ShadowUtils
{
    public static Iterator<bxr> makeShadowChunkIterator(final bsb world, final double partialTicks, final vg viewEntity, final int renderDistanceChunks, final bvh viewFrustum) {
        final float shadowRenderDistance = Shaders.getShadowRenderDistance();
        if (shadowRenderDistance <= 0.0f || shadowRenderDistance >= (renderDistanceChunks - 1) * 16) {
            final List<bxr> listChunks = Arrays.asList(viewFrustum.f);
            final Iterator<bxr> it = listChunks.iterator();
            return it;
        }
        final int shadowDistanceChunks = rk.f(shadowRenderDistance / 16.0f) + 1;
        final float car = world.d((float)partialTicks);
        final float sunTiltRad = Shaders.sunPathRotation * rk.deg2Rad;
        final float sar = (car > rk.PId2 && car < 3.0f * rk.PId2) ? (car + rk.PI) : car;
        final float dx = -rk.a(sar);
        final float dy = rk.b(sar) * rk.b(sunTiltRad);
        final float dz = -rk.b(sar) * rk.a(sunTiltRad);
        final et posEntity = new et(rk.c(viewEntity.p) >> 4, rk.c(viewEntity.q) >> 4, rk.c(viewEntity.r) >> 4);
        final et posStart = posEntity.a((double)(-dx * shadowDistanceChunks), (double)(-dy * shadowDistanceChunks), (double)(-dz * shadowDistanceChunks));
        final et posEnd = posEntity.a((double)(dx * renderDistanceChunks), (double)(dy * renderDistanceChunks), (double)(dz * renderDistanceChunks));
        final IteratorRenderChunks it2 = new IteratorRenderChunks(viewFrustum, posStart, posEnd, shadowDistanceChunks, shadowDistanceChunks);
        return it2;
    }
}
