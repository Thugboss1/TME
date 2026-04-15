// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.render;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import java.util.ConcurrentModificationException;

public class ChunkVisibility
{
    public static final int MASK_FACINGS = 63;
    public static final fa[][] enumFacingArrays;
    public static final fa[][] enumFacingOppositeArrays;
    private static int counter;
    private static int iMaxStatic;
    private static int iMaxStaticFinal;
    private static amu worldLast;
    private static int pcxLast;
    private static int pczLast;
    
    public static int getMaxChunkY(final amu world, final vg viewEntity, final int renderDistanceChunks) {
        final int pcx = rk.c(viewEntity.p) >> 4;
        final int pcy = rk.c(viewEntity.q) >> 4;
        final int pcz = rk.c(viewEntity.r) >> 4;
        final axw playerChunk = world.a(pcx, pcz);
        int cxStart = pcx - renderDistanceChunks;
        int cxEnd = pcx + renderDistanceChunks;
        int czStart = pcz - renderDistanceChunks;
        int czEnd = pcz + renderDistanceChunks;
        if (world != ChunkVisibility.worldLast || pcx != ChunkVisibility.pcxLast || pcz != ChunkVisibility.pczLast) {
            ChunkVisibility.counter = 0;
            ChunkVisibility.iMaxStaticFinal = 16;
            ChunkVisibility.worldLast = world;
            ChunkVisibility.pcxLast = pcx;
            ChunkVisibility.pczLast = pcz;
        }
        if (ChunkVisibility.counter == 0) {
            ChunkVisibility.iMaxStatic = -1;
        }
        int iMax = ChunkVisibility.iMaxStatic;
        switch (ChunkVisibility.counter) {
            case 0: {
                cxEnd = pcx;
                czEnd = pcz;
                break;
            }
            case 1: {
                cxStart = pcx;
                czEnd = pcz;
                break;
            }
            case 2: {
                cxEnd = pcx;
                czStart = pcz;
                break;
            }
            case 3: {
                cxStart = pcx;
                czStart = pcz;
                break;
            }
        }
        for (int cx = cxStart; cx < cxEnd; ++cx) {
            for (int cz = czStart; cz < czEnd; ++cz) {
                final axw chunk = world.a(cx, cz);
                if (!chunk.f()) {
                    final axx[] ebss = chunk.h();
                    int i = ebss.length - 1;
                    while (i > iMax) {
                        final axx ebs = ebss[i];
                        if (ebs != null && !ebs.a()) {
                            if (i > iMax) {
                                iMax = i;
                                break;
                            }
                            break;
                        }
                        else {
                            --i;
                        }
                    }
                    try {
                        final Map<et, avj> mapTileEntities = chunk.s();
                        if (!mapTileEntities.isEmpty()) {
                            final Set<et> keys = mapTileEntities.keySet();
                            for (final et pos : keys) {
                                final int j = pos.q() >> 4;
                                if (j > iMax) {
                                    iMax = j;
                                }
                            }
                        }
                    }
                    catch (final ConcurrentModificationException ex) {}
                    final qx<vg>[] cimms = (qx<vg>[])chunk.t();
                    for (int k = cimms.length - 1; k > iMax; --k) {
                        final qx<vg> cimm = cimms[k];
                        if (!cimm.isEmpty()) {
                            if (chunk != playerChunk || k != pcy || cimm.size() != 1) {
                                if (k > iMax) {
                                    iMax = k;
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (ChunkVisibility.counter < 3) {
            ChunkVisibility.iMaxStatic = iMax;
            iMax = ChunkVisibility.iMaxStaticFinal;
        }
        else {
            ChunkVisibility.iMaxStaticFinal = iMax;
            ChunkVisibility.iMaxStatic = -1;
        }
        ChunkVisibility.counter = (ChunkVisibility.counter + 1) % 4;
        return iMax << 4;
    }
    
    public static boolean isFinished() {
        return ChunkVisibility.counter == 0;
    }
    
    private static fa[][] makeEnumFacingArrays(final boolean opposite) {
        final int count = 64;
        final fa[][] arrs = new fa[count][];
        for (int i = 0; i < count; ++i) {
            final List<fa> list = new ArrayList<fa>();
            for (int ix = 0; ix < fa.n.length; ++ix) {
                final fa facing = fa.n[ix];
                final fa facingMask = opposite ? facing.d() : facing;
                final int mask = 1 << facingMask.ordinal();
                if ((i & mask) != 0x0) {
                    list.add(facing);
                }
            }
            final fa[] fs = list.toArray(new fa[list.size()]);
            arrs[i] = fs;
        }
        return arrs;
    }
    
    public static fa[] getFacingsNotOpposite(final int setDisabled) {
        final int index = ~setDisabled & 0x3F;
        return ChunkVisibility.enumFacingOppositeArrays[index];
    }
    
    public static void reset() {
        ChunkVisibility.worldLast = null;
    }
    
    static {
        enumFacingArrays = makeEnumFacingArrays(false);
        enumFacingOppositeArrays = makeEnumFacingArrays(true);
        ChunkVisibility.counter = 0;
        ChunkVisibility.iMaxStatic = -1;
        ChunkVisibility.iMaxStaticFinal = 16;
        ChunkVisibility.worldLast = null;
        ChunkVisibility.pcxLast = Integer.MIN_VALUE;
        ChunkVisibility.pczLast = Integer.MIN_VALUE;
    }
}
