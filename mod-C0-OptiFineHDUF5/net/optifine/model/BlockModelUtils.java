// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.model;

import java.util.Iterator;
import org.lwjgl.util.vector.Vector3f;
import java.util.Collection;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

public class BlockModelUtils
{
    private static final float VERTEX_COORD_ACCURACY = 1.0E-6f;
    
    public static cfy makeModelCube(final String spriteName, final int tintIndex) {
        final cdq sprite = Config.getMinecraft().R().a(spriteName);
        return makeModelCube(sprite, tintIndex);
    }
    
    public static cfy makeModelCube(final cdq sprite, final int tintIndex) {
        final List generalQuads = new ArrayList();
        final fa[] facings = fa.n;
        final Map<fa, List<bvp>> faceQuads = new HashMap<fa, List<bvp>>();
        for (int i = 0; i < facings.length; ++i) {
            final fa facing = facings[i];
            final List quads = new ArrayList();
            quads.add(makeBakedQuad(facing, sprite, tintIndex));
            faceQuads.put(facing, quads);
        }
        final bwa itemOverrideList = new bwa((List)new ArrayList());
        final cfy bakedModel = (cfy)new cgf(generalQuads, (Map)faceQuads, true, true, sprite, bwc.a, itemOverrideList);
        return bakedModel;
    }
    
    public static cfy joinModelsCube(final cfy modelBase, final cfy modelAdd) {
        final List<bvp> generalQuads = new ArrayList<bvp>();
        generalQuads.addAll(modelBase.a((awt)null, (fa)null, 0L));
        generalQuads.addAll(modelAdd.a((awt)null, (fa)null, 0L));
        final fa[] facings = fa.n;
        final Map<fa, List<bvp>> faceQuads = new HashMap<fa, List<bvp>>();
        for (int i = 0; i < facings.length; ++i) {
            final fa facing = facings[i];
            final List quads = new ArrayList();
            quads.addAll(modelBase.a((awt)null, facing, 0L));
            quads.addAll(modelAdd.a((awt)null, facing, 0L));
            faceQuads.put(facing, quads);
        }
        final boolean ao = modelBase.a();
        final boolean builtIn = modelBase.c();
        final cdq sprite = modelBase.d();
        final bwc transforms = modelBase.e();
        final bwa itemOverrideList = modelBase.f();
        final cfy bakedModel = (cfy)new cgf((List)generalQuads, (Map)faceQuads, ao, builtIn, sprite, transforms, itemOverrideList);
        return bakedModel;
    }
    
    public static bvp makeBakedQuad(final fa facing, final cdq sprite, final int tintIndex) {
        final Vector3f posFrom = new Vector3f(0.0f, 0.0f, 0.0f);
        final Vector3f posTo = new Vector3f(16.0f, 16.0f, 16.0f);
        final bvt uv = new bvt(new float[] { 0.0f, 0.0f, 16.0f, 16.0f }, 0);
        final bvr face = new bvr(facing, tintIndex, "#" + facing.m(), uv);
        final cfz modelRotation = cfz.a;
        final bvs partRotation = null;
        final boolean uvLocked = false;
        final boolean shade = true;
        final bvx faceBakery = new bvx();
        final bvp quad = faceBakery.a(posFrom, posTo, face, sprite, facing, modelRotation, partRotation, uvLocked, shade);
        return quad;
    }
    
    public static cfy makeModel(final String modelName, final String spriteOldName, final String spriteNewName) {
        final cdp textureMap = Config.getMinecraft().R();
        final cdq spriteOld = textureMap.getSpriteSafe(spriteOldName);
        final cdq spriteNew = textureMap.getSpriteSafe(spriteNewName);
        return makeModel(modelName, spriteOld, spriteNew);
    }
    
    public static cfy makeModel(final String modelName, final cdq spriteOld, final cdq spriteNew) {
        if (spriteOld == null || spriteNew == null) {
            return null;
        }
        final cgc modelManager = Config.getModelManager();
        if (modelManager == null) {
            return null;
        }
        final cgd mrl = new cgd(modelName, "normal");
        final cfy model = modelManager.a(mrl);
        if (model == null || model == modelManager.a()) {
            return null;
        }
        final cfy modelNew = ModelUtils.duplicateModel(model);
        final fa[] faces = fa.n;
        for (int i = 0; i < faces.length; ++i) {
            final fa face = faces[i];
            final List<bvp> quads = modelNew.a((awt)null, face, 0L);
            replaceTexture(quads, spriteOld, spriteNew);
        }
        final List<bvp> quadsGeneral = modelNew.a((awt)null, (fa)null, 0L);
        replaceTexture(quadsGeneral, spriteOld, spriteNew);
        return modelNew;
    }
    
    private static void replaceTexture(final List<bvp> quads, final cdq spriteOld, final cdq spriteNew) {
        final List<bvp> quadsNew = new ArrayList<bvp>();
        for (bvp quad : quads) {
            if (quad.a() == spriteOld) {
                quad = (bvp)new bvw(quad, spriteNew);
            }
            quadsNew.add(quad);
        }
        quads.clear();
        quads.addAll(quadsNew);
    }
    
    public static void snapVertexPosition(final Vector3f pos) {
        pos.setX(snapVertexCoord(pos.getX()));
        pos.setY(snapVertexCoord(pos.getY()));
        pos.setZ(snapVertexCoord(pos.getZ()));
    }
    
    private static float snapVertexCoord(final float x) {
        if (x > -1.0E-6f && x < 1.0E-6f) {
            return 0.0f;
        }
        if (x > 0.999999f && x < 1.000001f) {
            return 1.0f;
        }
        return x;
    }
    
    public static bhb getOffsetBoundingBox(final bhb aabb, final aow.a offsetType, final et pos) {
        final int x = pos.p();
        final int z = pos.r();
        long k = (long)(x * 3129871) ^ z * 116129781L;
        k = k * k * 42317861L + k * 11L;
        final double dx = ((k >> 16 & 0xFL) / 15.0f - 0.5) * 0.5;
        final double dz = ((k >> 24 & 0xFL) / 15.0f - 0.5) * 0.5;
        double dy = 0.0;
        if (offsetType == aow.a.c) {
            dy = ((k >> 20 & 0xFL) / 15.0f - 1.0) * 0.2;
        }
        return aabb.d(dx, dy, dz);
    }
}
