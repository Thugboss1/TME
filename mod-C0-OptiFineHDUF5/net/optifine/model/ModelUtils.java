// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.model;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class ModelUtils
{
    public static void dbgModel(final cfy model) {
        if (model == null) {
            return;
        }
        Config.dbg("Model: " + model + ", ao: " + model.a() + ", gui3d: " + model.b() + ", builtIn: " + model.c() + ", particle: " + model.d());
        final fa[] faces = fa.n;
        for (int i = 0; i < faces.length; ++i) {
            final fa face = faces[i];
            final List faceQuads = model.a((awt)null, face, 0L);
            dbgQuads(face.m(), faceQuads, "  ");
        }
        final List generalQuads = model.a((awt)null, (fa)null, 0L);
        dbgQuads("General", generalQuads, "  ");
    }
    
    private static void dbgQuads(final String name, final List quads, final String prefix) {
        for (final bvp quad : quads) {
            dbgQuad(name, quad, prefix);
        }
    }
    
    public static void dbgQuad(final String name, final bvp quad, final String prefix) {
        Config.dbg(prefix + "Quad: " + quad.getClass().getName() + ", type: " + name + ", face: " + quad.e() + ", tint: " + quad.d() + ", sprite: " + quad.a());
        dbgVertexData(quad.b(), "  " + prefix);
    }
    
    public static void dbgVertexData(final int[] vd, final String prefix) {
        final int step = vd.length / 4;
        Config.dbg(prefix + "Length: " + vd.length + ", step: " + step);
        for (int i = 0; i < 4; ++i) {
            final int pos = i * step;
            final float x = Float.intBitsToFloat(vd[pos + 0]);
            final float y = Float.intBitsToFloat(vd[pos + 1]);
            final float z = Float.intBitsToFloat(vd[pos + 2]);
            final int col = vd[pos + 3];
            final float u = Float.intBitsToFloat(vd[pos + 4]);
            final float v = Float.intBitsToFloat(vd[pos + 5]);
            Config.dbg(prefix + i + " xyz: " + x + "," + y + "," + z + " col: " + col + " u,v: " + u + "," + v);
        }
    }
    
    public static cfy duplicateModel(final cfy model) {
        final List generalQuads2 = duplicateQuadList(model.a((awt)null, (fa)null, 0L));
        final fa[] faces = fa.n;
        final Map<fa, List<bvp>> faceQuads2 = new HashMap<fa, List<bvp>>();
        for (int i = 0; i < faces.length; ++i) {
            final fa face = faces[i];
            final List quads = model.a((awt)null, face, 0L);
            final List quads2 = duplicateQuadList(quads);
            faceQuads2.put(face, quads2);
        }
        final cgf model2 = new cgf(generalQuads2, (Map)faceQuads2, model.a(), model.b(), model.d(), model.e(), model.f());
        return (cfy)model2;
    }
    
    public static List duplicateQuadList(final List list) {
        final List list2 = new ArrayList();
        for (final bvp quad : list) {
            final bvp quad2 = duplicateQuad(quad);
            list2.add(quad2);
        }
        return list2;
    }
    
    public static bvp duplicateQuad(final bvp quad) {
        final bvp quad2 = new bvp((int[])quad.b().clone(), quad.d(), quad.e(), quad.a());
        return quad2;
    }
}
