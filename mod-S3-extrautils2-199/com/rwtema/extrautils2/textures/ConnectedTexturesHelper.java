// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import java.util.Set;
import gnu.trove.map.hash.TIntIntHashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.HashSet;
import com.rwtema.extrautils2.utils.datastructures.IntArrKey;
import java.util.HashMap;

public class ConnectedTexturesHelper
{
    public static int[] textureFromArrangement;
    public static boolean[] isAdvancedArrangement;
    public static int[] textureIds;
    static int[] sideA;
    static int[] sideB;
    static int[] corner;
    static int[][] cornerTex;
    static int[] trueTextures;
    static int[][][] texBounds;
    
    public static void init() {
        ConnectedTexturesHelper.sideA = new int[] { 1, 4, 4, 1 };
        ConnectedTexturesHelper.sideB = new int[] { 2, 2, 8, 8 };
        ConnectedTexturesHelper.corner = new int[] { 16, 32, 64, 128 };
        ConnectedTexturesHelper.cornerTex = new int[47][4];
        ConnectedTexturesHelper.texBounds = new int[47][][];
        ConnectedTexturesHelper.textureFromArrangement = new int[256];
        ConnectedTexturesHelper.isAdvancedArrangement = new boolean[16];
        ConnectedTexturesHelper.textureIds = new int[47];
        int j = 0;
        final boolean[] validTexture = new boolean[625];
        final int[] revTextureIds = new int[625];
        final int[] k = { 1, 5, 25, 125 };
        final HashMap<IntArrKey, Integer> texToArrangement = new HashMap<IntArrKey, Integer>();
        int i = 0;
        for (int ar = 0; ar < 256; ++ar) {
            int texId = 0;
            final int[] t = new int[4];
            for (i = 0; i < 4; ++i) {
                final boolean sA = (ar & ConnectedTexturesHelper.sideA[i]) != 0x0;
                final boolean sB = (ar & ConnectedTexturesHelper.sideB[i]) != 0x0;
                final boolean c = (ar & ConnectedTexturesHelper.corner[i]) != 0x0;
                final int tex = getTex(sA, sB, c);
                t[i] = tex;
                texId += tex * k[i];
                if (!sA && !sB) {
                    ConnectedTexturesHelper.isAdvancedArrangement[ar & 0xF] = true;
                }
            }
            if (!validTexture[texId]) {
                texToArrangement.put(new IntArrKey(t), ar);
                ConnectedTexturesHelper.textureIds[j] = texId;
                ConnectedTexturesHelper.cornerTex[j] = t;
                revTextureIds[texId] = j;
                validTexture[texId] = true;
                ++j;
            }
            ConnectedTexturesHelper.textureFromArrangement[ar] = revTextureIds[texId];
        }
        final Set<Integer> definites = new HashSet<Integer>();
        for (int l = 0; l < 5; ++l) {
            definites.add(texToArrangement.get(new IntArrKey(new int[] { l, l, l, l })));
        }
        definites.add(texToArrangement.get(new IntArrKey(new int[] { 3, 4, 3, 4 })));
        definites.add(texToArrangement.get(new IntArrKey(new int[] { 4, 3, 4, 3 })));
        definites.add(makeArrangementFull(false, true, true, true));
        definites.add(makeArrangementFull(true, false, true, true));
        definites.add(makeArrangementFull(true, true, false, true));
        definites.add(makeArrangementFull(true, true, true, false));
        definites.add(makeArrangementEmpty(true, false, false, false));
        definites.add(makeArrangementEmpty(false, true, false, false));
        definites.add(makeArrangementEmpty(false, false, true, false));
        definites.add(makeArrangementEmpty(false, false, false, true));
        definites.add(makeArrangementFull(false, true, false, true));
        definites.add(makeArrangementFull(false, true, true, false));
        definites.add(makeArrangementFull(true, false, false, true));
        definites.add(makeArrangementFull(true, false, true, false));
        definites.add(makeArrangementEmpty(false, true, false, true));
        definites.add(makeArrangementEmpty(false, true, true, false));
        definites.add(makeArrangementEmpty(true, false, false, true));
        definites.add(makeArrangementEmpty(true, false, true, false));
        final List<Integer> list = definites.stream().map(i -> ConnectedTexturesHelper.textureFromArrangement[i]).collect((Collector<? super Object, ?, List<Integer>>)Collectors.toList());
        ConnectedTexturesHelper.trueTextures = new int[list.size()];
        for (int m = 0; m < list.size(); ++m) {
            ConnectedTexturesHelper.trueTextures[m] = list.get(m);
        }
        final TIntIntHashMap horizUp = new TIntIntHashMap(16, 0.5f, -1, -1);
        final TIntIntHashMap horizDown = new TIntIntHashMap(16, 0.5f, -1, -1);
        final int ul = 0;
        final int dl = 1;
        final int dr = 2;
        final int ur = 3;
        for (final int trueTexture : ConnectedTexturesHelper.trueTextures) {
            final int[] tex2 = ConnectedTexturesHelper.cornerTex[trueTexture];
            horizUp.putIfAbsent(tex2[ul] * 8 + tex2[ur], trueTexture);
            horizDown.putIfAbsent(tex2[dl] * 8 + tex2[dr], trueTexture);
        }
        for (int i2 = 0; i2 < 47; ++i2) {
            if (list.contains(i2)) {
                ConnectedTexturesHelper.texBounds[i2] = new int[][] { { i2, 0, 0, 16, 16 } };
            }
            else {
                final int[] tex3 = ConnectedTexturesHelper.cornerTex[i2];
                final int hu = horizUp.get(tex3[ul] * 8 + tex3[ur]);
                final int hd = horizDown.get(tex3[dl] * 8 + tex3[dr]);
                if (hu < 0 || hd < 0) {
                    throw new IllegalStateException();
                }
                ConnectedTexturesHelper.texBounds[i2] = new int[][] { { hu, 0, 0, 16, 8 }, { hd, 0, 8, 16, 16 } };
            }
        }
    }
    
    private static int makeArrangementEmpty(final boolean l, final boolean r, final boolean u, final boolean d) {
        return makeArrangement(l, r, u, d, false, false, false, false);
    }
    
    private static int makeArrangementFull(final boolean l, final boolean r, final boolean u, final boolean d) {
        return makeArrangement(l, r, u, d, true, true, true, true);
    }
    
    private static int makeArrangement(final boolean l, final boolean r, final boolean u, final boolean d, final boolean ul, final boolean ur, final boolean dl, final boolean dr) {
        int t = 0;
        if (l) {
            t |= 0x1;
        }
        if (u) {
            t |= 0x2;
        }
        if (r) {
            t |= 0x4;
        }
        if (d) {
            t |= 0x8;
        }
        if (ul) {
            t |= 0x10;
        }
        if (ur) {
            t |= 0x20;
        }
        if (dr) {
            t |= 0x40;
        }
        if (dl) {
            t |= 0x80;
        }
        return t;
    }
    
    private static int getTex(final boolean sideA, final boolean sideB, final boolean corner) {
        return sideA ? (sideB ? 0 : 1) : (sideB ? 2 : (corner ? 3 : 4));
    }
}
