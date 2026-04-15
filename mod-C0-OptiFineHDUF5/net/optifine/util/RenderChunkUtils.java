// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

public class RenderChunkUtils
{
    public static int getCountBlocks(final bxr renderChunk) {
        final axx[] ebss = renderChunk.getChunk().h();
        if (ebss == null) {
            return 0;
        }
        final int indexEbs = renderChunk.k().q() >> 4;
        final axx ebs = ebss[indexEbs];
        if (ebs == null) {
            return 0;
        }
        return ebs.getBlockRefCount();
    }
    
    public static double getRelativeBufferSize(final bxr renderChunk) {
        final int blockCount = getCountBlocks(renderChunk);
        final double vertexCountRel = getRelativeBufferSize(blockCount);
        return vertexCountRel;
    }
    
    public static double getRelativeBufferSize(final int blockCount) {
        double countRel = blockCount / 4096.0;
        countRel *= 0.995;
        double weight = countRel * 2.0 - 1.0;
        weight = rk.a(weight, -1.0, 1.0);
        return rk.a(1.0 - weight * weight);
    }
}
