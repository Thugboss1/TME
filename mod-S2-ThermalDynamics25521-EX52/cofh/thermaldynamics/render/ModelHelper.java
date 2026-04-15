// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import cofh.thermaldynamics.init.TDProps;
import codechicken.lib.vec.uv.UV;
import cofh.core.util.helpers.MathHelper;
import codechicken.lib.vec.Rotation;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Predicate;
import java.util.Iterator;
import codechicken.lib.vec.Transformation;
import java.util.LinkedList;
import codechicken.lib.vec.Vertex5;
import codechicken.lib.vec.Cuboid6;
import codechicken.lib.lighting.LightModel;
import codechicken.lib.render.CCModel;
import codechicken.lib.render.BlockRenderer;
import codechicken.lib.vec.Vector3;

public class ModelHelper
{
    static Vector3[] axes;
    static int[] sideMasks;
    static BlockRenderer.BlockFace face;
    static int[][] orthogonals;
    static int[][] edgePairs;
    static int[][] cornerTriplets;
    static int[][] orthogAxes;
    
    public static void finalizeModel(final CCModel model1) {
        finalizeModel(model1, true);
    }
    
    public static void finalizeModel(final CCModel model1, final boolean lighting) {
        if (lighting) {
            model1.shrinkUVs(0.001953125).computeNormals().computeLighting(LightModel.standardLightModel);
        }
        else {
            model1.shrinkUVs(0.001953125).computeNormals();
        }
    }
    
    public static CCModel expandModel(final CCModel model, final double size) {
        return expandModel(model, new Cuboid6(-0.5, -0.5, -0.5, 0.5, 0.5, 0.5), size);
    }
    
    public static CCModel expandModel(final CCModel model, final Cuboid6 bounds, final double size) {
        final CCModel newModel = CCModel.newModel((model.vp == 4) ? 7 : 3, model.verts.length);
        newModel.verts = model.verts.clone();
        for (final Vertex5 v : newModel.verts) {
            v.vec.multiply(size);
            if (v.vec.x < bounds.min.x) {
                v.vec.x = bounds.min.x;
            }
            if (v.vec.y < bounds.min.y) {
                v.vec.y = bounds.min.y;
            }
            if (v.vec.z < bounds.min.z) {
                v.vec.z = bounds.min.z;
            }
            if (v.vec.x > bounds.max.x) {
                v.vec.x = bounds.max.x;
            }
            if (v.vec.y > bounds.max.y) {
                v.vec.y = bounds.max.y;
            }
            if (v.vec.z > bounds.max.z) {
                v.vec.z = bounds.max.z;
            }
        }
        return newModel.computeNormals();
    }
    
    public static void addSideFaces(final LinkedList<Vertex5> vecs, final Cuboid6 bounds, final int sideMask) {
        for (int s = 0; s < 6; ++s) {
            if ((sideMask & 1 << s) == 0x0) {
                addSideFace(vecs, bounds, s);
            }
        }
    }
    
    public static LinkedList<Vertex5> addSideFace(final LinkedList<Vertex5> vecs, final Cuboid6 bounds, final int side) {
        ModelHelper.face.loadCuboidFace(bounds.copy().add(Vector3.center), side);
        for (final Vertex5 v : ModelHelper.face.getVertices()) {
            vecs.add(new Vertex5(v.vec.copy().subtract(Vector3.center), v.uv.copy()));
        }
        return vecs;
    }
    
    public static LinkedList<Vertex5> apply(final LinkedList<Vertex5> vecs, final Transformation transformation) {
        final LinkedList<Vertex5> t = new LinkedList<Vertex5>();
        for (final Vertex5 v : vecs) {
            t.add(v.copy().apply(transformation));
        }
        return t;
    }
    
    public static LinkedList<Vertex5> simplifyModel(final LinkedList<Vertex5> in) {
        final LinkedList<Face> faces = new LinkedList<Face>();
        final Iterator<Vertex5> iter = in.iterator();
        while (iter.hasNext()) {
            final Face f = Face.loadFromIterator(iter);
            faces.removeIf(f::attemptToCombine);
            faces.add(f);
        }
        final LinkedList<Vertex5> out = new LinkedList<Vertex5>();
        for (final Face f2 : faces) {
            Collections.addAll(out, f2.verts);
        }
        return out;
    }
    
    static {
        ModelHelper.axes = new Vector3[] { new Vector3(0.0, -1.0, 0.0), new Vector3(0.0, 1.0, 0.0), new Vector3(0.0, 0.0, -1.0), new Vector3(0.0, 0.0, 1.0), new Vector3(-1.0, 0.0, 0.0), new Vector3(1.0, 0.0, 0.0) };
        ModelHelper.sideMasks = new int[] { 3, 3, 12, 12, 48, 48 };
        ModelHelper.face = new BlockRenderer.BlockFace();
        ModelHelper.orthogonals = new int[][] { { 6, 6, 4, 5, 2, 3 }, { 6, 6, 4, 5, 2, 3 }, { 4, 5, 6, 6, 0, 1 }, { 5, 4, 6, 6, 1, 0 }, { 2, 3, 0, 1, 6, 6 }, { 3, 2, 1, 0, 6, 6 } };
        ModelHelper.edgePairs = new int[][] { { 0, 2 }, { 0, 3 }, { 0, 4 }, { 0, 5 }, { 1, 2 }, { 1, 3 }, { 1, 4 }, { 1, 5 }, { 2, 4 }, { 2, 5 }, { 3, 4 }, { 3, 5 } };
        ModelHelper.cornerTriplets = new int[][] { { 0, 2, 4 }, { 0, 2, 5 }, { 0, 3, 4 }, { 0, 3, 5 }, { 1, 2, 4 }, { 1, 2, 5 }, { 1, 3, 4 }, { 1, 3, 5 } };
        ModelHelper.orthogAxes = new int[][] { { 2, 4 }, { 2, 4 }, { 0, 4 }, { 0, 4 }, { 0, 2 }, { 0, 2 } };
    }
    
    public static class StandardTubes
    {
        public final boolean opaque;
        public final float width;
        static final int[][] orthogs;
        Cuboid6 center;
        Cuboid6[] ductWCenter;
        Cuboid6[] duct;
        Cuboid6[] ductFullLength;
        
        public static Cuboid6[] rotateCuboids(final Cuboid6 downCube) {
            final Cuboid6[] cuboid6s = new Cuboid6[6];
            for (int i = 0; i < 6; ++i) {
                cuboid6s[i] = downCube.copy().apply(Rotation.sideRotations[i]);
            }
            return cuboid6s;
        }
        
        public static CCModel[] genModels(final float w, final boolean opaque) {
            return genModels(w, opaque, true);
        }
        
        public static CCModel[] genModels(final float w, final boolean opaque, final boolean lighting) {
            final StandardTubes tubes = new StandardTubes(w, opaque);
            final CCModel[] models = new CCModel[64];
            for (int i = 0; i < 64; ++i) {
                final LinkedList<Vertex5> model = tubes.createModel(i);
                final int n = model.size();
                models[i] = CCModel.newModel(7, n * 2);
                for (int j = 0; j < n; ++j) {
                    models[i].verts[j] = model.get(j);
                }
                CCModel.generateBackface(models[i], 0, models[i], n, n);
                ModelHelper.finalizeModel(models[i], lighting);
            }
            return models;
        }
        
        public StandardTubes(final int i) {
            this.ductWCenter = new Cuboid6[6];
            this.duct = new Cuboid6[6];
            this.ductFullLength = new Cuboid6[6];
            this.width = 0.36f;
            this.opaque = false;
            final double d1 = 0.47 - 0.025 * i;
            final double d2 = 0.53 + 0.025 * i;
            final double d3 = 0.32 + 0.06 * i;
            final double c1 = 0.32;
            final double c2 = 0.68;
            final double[][] boxes = { { d1, 0.0, d1, d2, c1, d2 }, { d1, d3, d1, d2, 1.0, d2 }, { c1, c1, 0.0, c2, d3, c1 }, { c1, c1, c2, c2, d3, 1.0 }, { 0.0, c1, c1, c1, d3, c2 }, { c2, c1, c1, 1.0, d3, c2 } };
            this.center = new Cuboid6(c1, c1, c1, c2, d3, c2);
            this.duct = new Cuboid6[6];
            for (int s = 0; s < this.duct.length; ++s) {
                this.duct[s] = new Cuboid6(boxes[s][0], boxes[s][1], boxes[s][2], boxes[s][3], boxes[s][4], boxes[s][5]);
            }
        }
        
        public StandardTubes(final float w, final boolean opaque) {
            this.ductWCenter = new Cuboid6[6];
            this.duct = new Cuboid6[6];
            this.ductFullLength = new Cuboid6[6];
            this.width = w;
            this.center = new Cuboid6((double)(-w), (double)(-w), (double)(-w), (double)w, (double)w, (double)w);
            this.duct = rotateCuboids(new Cuboid6((double)(-w), -0.5, (double)(-w), (double)w, (double)(-w), (double)w));
            this.ductWCenter = rotateCuboids(new Cuboid6((double)(-w), -0.5, (double)(-w), (double)w, (double)w, (double)w));
            this.ductFullLength = rotateCuboids(new Cuboid6((double)(-w), -0.5, (double)(-w), (double)w, 0.5, (double)w));
            this.opaque = opaque;
        }
        
        public LinkedList<Vertex5> createModel(final int cMask) {
            final LinkedList<Vertex5> verts = new LinkedList<Vertex5>();
            for (int side = 0; side < 6; ++side) {
                if (!this.opaque && MathHelper.isBitSet(cMask, side)) {
                    for (final int i : StandardTubes.orthogs[side]) {
                        if (MathHelper.isBitSet(cMask, i)) {
                            ModelHelper.addSideFace(verts, this.duct[i], side);
                        }
                    }
                }
                else {
                    int singlePipeIndex = -1;
                    int doublePipeIndex = -1;
                    for (final int j : StandardTubes.orthogs[side]) {
                        if (MathHelper.isBitSet(cMask, j) && this.ductWCenter[j] != null) {
                            singlePipeIndex = j;
                            if (MathHelper.isBitSet(cMask, j ^ 0x1) && this.ductFullLength[j] != null && this.ductFullLength[j ^ 0x1] != null) {
                                doublePipeIndex = j;
                                break;
                            }
                        }
                    }
                    if (doublePipeIndex != -1) {
                        for (final int j : StandardTubes.orthogs[side]) {
                            if (j == doublePipeIndex) {
                                ModelHelper.addSideFace(verts, this.ductFullLength[j], side);
                            }
                            else if (j != (doublePipeIndex ^ 0x1) && MathHelper.isBitSet(cMask, j)) {
                                ModelHelper.addSideFace(verts, this.duct[j], side);
                            }
                        }
                    }
                    else if (singlePipeIndex != -1) {
                        for (final int j : StandardTubes.orthogs[side]) {
                            if (j == singlePipeIndex) {
                                ModelHelper.addSideFace(verts, this.ductWCenter[j], side);
                            }
                            else if (MathHelper.isBitSet(cMask, j)) {
                                ModelHelper.addSideFace(verts, this.duct[j], side);
                            }
                        }
                    }
                    else {
                        if (!MathHelper.isBitSet(cMask, side)) {
                            ModelHelper.addSideFace(verts, this.center, side);
                        }
                        for (final int j : StandardTubes.orthogs[side]) {
                            if (MathHelper.isBitSet(cMask, j)) {
                                ModelHelper.addSideFace(verts, this.duct[j], side);
                            }
                        }
                    }
                }
            }
            return verts;
        }
        
        static {
            orthogs = new int[][] { { 2, 3, 4, 5 }, { 2, 3, 4, 5 }, { 0, 1, 4, 5 }, { 0, 1, 4, 5 }, { 0, 1, 2, 3 }, { 0, 1, 2, 3 } };
        }
    }
    
    public static class Face
    {
        public Vertex5[] verts;
        
        public static Face loadFromIterator(final Iterator<Vertex5> iter) {
            final Face f = new Face(new Vertex5[4]);
            for (int i = 0; i < 4; ++i) {
                f.verts[i] = iter.next();
            }
            return f;
        }
        
        public Vertex5 vec(final int s) {
            return this.verts[s & 0x3];
        }
        
        public void setVec(final int s, final Vertex5 newVec) {
            this.verts[s & 0x3] = newVec;
        }
        
        public Face(final Vertex5... v) {
            assert v.length == 4;
            this.verts = v;
        }
        
        public boolean isPolygon() {
            for (int i = 0; i < 4; ++i) {
                if (this.vec(i).vec.equalsT(this.vec(i + 1).vec)) {
                    return true;
                }
            }
            return false;
        }
        
        public Face reverse() {
            this.verts = new Vertex5[] { this.verts[3], this.verts[2], this.verts[1], this.verts[0] };
            return this;
        }
        
        public boolean attemptToCombine(final Face other) {
            if (this.isPolygon() || other.isPolygon()) {
                return false;
            }
            if (this.attemptToCombineUnflipped(other)) {
                return true;
            }
            this.reverse();
            if (this.attemptToCombineUnflipped(other)) {
                return true;
            }
            this.reverse();
            other.reverse();
            if (this.attemptToCombineUnflipped(other)) {
                return true;
            }
            this.reverse();
            if (this.attemptToCombineUnflipped(other)) {
                return true;
            }
            this.reverse();
            other.reverse();
            return false;
        }
        
        public boolean equalVert(final Vertex5 a, final Vertex5 b) {
            return a.vec.equalsT(b.vec) && a.uv.equals((Object)b.uv);
        }
        
        public boolean attemptToCombineUnflipped(final Face other) {
            for (int i = 0; i < 4; ++i) {
                for (int j = 0; j < 4; ++j) {
                    if (this.equalVert(this.vec(i), this.vec(j)) && this.equalVert(this.vec(i + 1), this.vec(j - 1))) {
                        final Vector3 l1 = this.vec(i - 1).vec.copy().subtract(this.vec(i).vec).normalize();
                        final Vector3 l2 = this.vec(i + 2).vec.copy().subtract(this.vec(i + 1).vec).normalize();
                        final Vector3 l3 = other.vec(j).vec.copy().subtract(other.vec(j + 1).vec).normalize();
                        final Vector3 l4 = other.vec(j - 1).vec.copy().subtract(other.vec(j - 2).vec).normalize();
                        if (l1.equalsT(l3) && l2.equalsT(l4)) {
                            this.setVec(i, other.vec(j + 1));
                            this.setVec(i + 1, other.vec(j - 2));
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }
    
    public static class OctagonalTubeGen
    {
        double size;
        double innerSize;
        static final double outerWidth = 0.5;
        boolean frameOnly;
        Vector3[] octoFace;
        
        public OctagonalTubeGen(final double size, final boolean framesOnly) {
            this(size, size * 0.414, framesOnly);
        }
        
        public static int getBestSide(final Vector3 vector3) {
            int s = 0;
            double m = 0.0;
            for (int i = 2; i < 6; ++i) {
                if (Math.abs(vector3.getSide(i)) > m) {
                    m = Math.abs(vector3.getSide(i));
                    s = i;
                }
            }
            return s;
        }
        
        public static Vertex5 toVertex5(final Vector3 vector3) {
            return toVertex5(vector3, getBestSide(vector3));
        }
        
        public static Vertex5 toVertex5(final Vector3 vector3, final int side) {
            UV uv;
            if (side == 0 || side == 1) {
                uv = new UV(0.5 + vector3.x, 0.5 + vector3.z);
            }
            else if (side == 2 || side == 3) {
                uv = new UV(0.5 + vector3.x, 0.5 + vector3.y);
            }
            else if (side == 4 || side == 5) {
                uv = new UV(0.5 + vector3.z, 0.5 + vector3.y);
            }
            else {
                uv = new UV(0.5, 0.5);
            }
            return new Vertex5(vector3, uv);
        }
        
        public OctagonalTubeGen(final double s, final double t, final boolean framesOnly) {
            this.frameOnly = false;
            this.size = s;
            this.innerSize = t;
            this.frameOnly = framesOnly;
            (this.octoFace = new Vector3[8])[0] = new Vector3(-s, -0.5, -t);
            this.octoFace[1] = new Vector3(-t, -0.5, -s);
            this.octoFace[2] = new Vector3(t, -0.5, -s);
            this.octoFace[3] = new Vector3(s, -0.5, -t);
            this.octoFace[4] = new Vector3(s, -0.5, t);
            this.octoFace[5] = new Vector3(t, -0.5, s);
            this.octoFace[6] = new Vector3(-t, -0.5, s);
            this.octoFace[7] = new Vector3(-s, -0.5, t);
        }
        
        public CCModel generateSideFace() {
            final CCModel model = CCModel.newModel(7, 24);
            model.verts[0] = toVertex5(this.octoFace[0].copy(), 0);
            model.verts[1] = toVertex5(this.octoFace[1].copy(), 0);
            model.verts[2] = toVertex5(this.octoFace[2].copy(), 0);
            model.verts[3] = toVertex5(this.octoFace[3].copy(), 0);
            model.verts[4] = toVertex5(this.octoFace[4].copy(), 0);
            model.verts[5] = toVertex5(this.octoFace[5].copy(), 0);
            model.verts[6] = toVertex5(this.octoFace[6].copy(), 0);
            model.verts[7] = toVertex5(this.octoFace[7].copy(), 0);
            model.verts[8] = toVertex5(this.octoFace[0].copy(), 0);
            model.verts[9] = toVertex5(this.octoFace[3].copy(), 0);
            model.verts[10] = toVertex5(this.octoFace[4].copy(), 0);
            model.verts[11] = toVertex5(this.octoFace[7].copy(), 0);
            for (int i = 0; i < 12; ++i) {
                model.verts[i].vec.y = -0.5 * (this.frameOnly ? 0.75 : 0.99);
            }
            CCModel.generateBackface(model, 0, model, 12, 12);
            return model;
        }
        
        public CCModel generateConnection() {
            final CCModel model = CCModel.newModel(7, 64);
            final double v = 0.375 * TDProps.largeInnerModelScaling;
            final double o = 1.01;
            for (int k = 0; k < 8; ++k) {
                model.verts[k * 4] = new Vertex5(this.octoFace[k].copy().multiply(o, 1.0, o), 0.5 - this.innerSize, 0.0);
                model.verts[k * 4 + 1] = new Vertex5(this.octoFace[k].copy().multiply(o, 1.0, o).setSide(0, -v), 0.5 - this.innerSize, 0.5 - v);
                model.verts[k * 4 + 2] = new Vertex5(this.octoFace[(k + 1) % 8].copy().multiply(o, 1.0, o).setSide(0, -v), 0.5 + this.innerSize, 0.5 - v);
                model.verts[k * 4 + 3] = new Vertex5(this.octoFace[(k + 1) % 8].copy().multiply(o, 1.0, o), 0.5 + this.innerSize, 0.0);
            }
            CCModel.generateBackface(model, 0, model, 32, 32);
            return model;
        }
        
        public CCModel[] generateModels() {
            final CCModel[] models = new CCModel[76];
            for (int i = 0; i < 64; ++i) {
                LinkedList<Vertex5> v = this.generateIntersections(i);
                v = ModelHelper.simplifyModel(v);
                final int n = v.size();
                models[i] = CCModel.newModel(7, n * 2);
                for (int j = 0; j < n; ++j) {
                    final Vertex5 nv = v.get(j);
                    models[i].verts[j] = nv;
                }
                CCModel.generateBackface(models[i], 0, models[i], n, n);
                ModelHelper.finalizeModel(models[i]);
            }
            models[64] = this.generateConnection();
            for (int s = 0; s < 6; ++s) {
                if (s != 0) {
                    models[64 + s] = models[64].sidedCopy(0, s, Vector3.zero);
                }
                ModelHelper.finalizeModel(models[64 + s]);
            }
            models[70] = this.generateSideFace();
            for (int s = 0; s < 6; ++s) {
                if (s != 0) {
                    models[70 + s] = models[70].sidedCopy(0, s, Vector3.zero);
                }
                ModelHelper.finalizeModel(models[70 + s]);
            }
            return models;
        }
        
        public LinkedList<Vertex5> generateIntersections(final int connections) {
            final LinkedList<Vertex5> v = new LinkedList<Vertex5>();
            final LinkedList<Vertex5> center = ModelHelper.addSideFace(new LinkedList<Vertex5>(), new Cuboid6(-this.innerSize, -this.size, -this.innerSize, this.innerSize, this.size, this.innerSize), 0);
            final LinkedList<Vertex5> arm = new LinkedList<Vertex5>();
            for (int k = 0; k < 8; ++k) {
                if (!this.frameOnly || k % 2 != 0) {
                    arm.add(toVertex5(this.octoFace[k].copy()));
                    arm.add(toVertex5(this.octoFace[k].copy().setSide(0, -this.size)));
                    arm.add(toVertex5(this.octoFace[(k + 1) % 8].copy().setSide(0, -this.size)));
                    arm.add(toVertex5(this.octoFace[(k + 1) % 8].copy()));
                }
            }
            for (int i = 0; i < 6; ++i) {
                if ((connections & 1 << i) != 0x0) {
                    v.addAll(ModelHelper.apply(arm, Rotation.sideRotations[i]));
                }
                else {
                    v.addAll(ModelHelper.apply(center, Rotation.sideRotations[i]));
                }
            }
            for (int i = 0; i < 6; ++i) {
                for (int j = i + 1; j < 6; ++j) {
                    if ((i ^ 0x1) != j) {
                        final boolean a = (connections & 1 << i) != 0x0;
                        final boolean b = (connections & 1 << j) != 0x0;
                        final Vector3 v2 = ModelHelper.axes[i].copy();
                        final Vector3 v3 = ModelHelper.axes[j].copy();
                        final Vector3 v4 = v2.copy().crossProduct(v3);
                        if (!a && !b) {
                            v.add(toVertex5(v2.copy().multiply(this.size).add(v3.copy().multiply(this.innerSize)).add(v4.copy().multiply(this.innerSize)), i));
                            v.add(toVertex5(v2.copy().multiply(this.size).add(v3.copy().multiply(this.innerSize)).add(v4.copy().multiply(-this.innerSize)), i));
                            v.add(toVertex5(v2.copy().multiply(this.innerSize).add(v3.copy().multiply(this.size)).add(v4.copy().multiply(-this.innerSize)), i));
                            v.add(toVertex5(v2.copy().multiply(this.innerSize).add(v3.copy().multiply(this.size)).add(v4.copy().multiply(this.innerSize)), i));
                        }
                        else if (!a && b) {
                            v.add(toVertex5(v2.copy().multiply(this.size).add(v3.copy().multiply(this.innerSize)).add(v4.copy().multiply(this.innerSize)), i));
                            v.add(toVertex5(v2.copy().multiply(this.size).add(v3.copy().multiply(this.innerSize)).add(v4.copy().multiply(-this.innerSize)), i));
                            v.add(toVertex5(v2.copy().multiply(this.size).add(v3.copy().multiply(this.size)).add(v4.copy().multiply(-this.innerSize)), i));
                            v.add(toVertex5(v2.copy().multiply(this.size).add(v3.copy().multiply(this.size)).add(v4.copy().multiply(this.innerSize)), i));
                        }
                        else if (a && !b) {
                            v.add(toVertex5(v2.copy().multiply(this.size).add(v3.copy().multiply(this.size)).add(v4.copy().multiply(this.innerSize)), j));
                            v.add(toVertex5(v2.copy().multiply(this.size).add(v3.copy().multiply(this.size)).add(v4.copy().multiply(-this.innerSize)), j));
                            v.add(toVertex5(v2.copy().multiply(this.innerSize).add(v3.copy().multiply(this.size)).add(v4.copy().multiply(-this.innerSize)), j));
                            v.add(toVertex5(v2.copy().multiply(this.innerSize).add(v3.copy().multiply(this.size)).add(v4.copy().multiply(this.innerSize)), j));
                        }
                    }
                }
            }
            if (!this.frameOnly) {
                for (int i = 0; i < 2; ++i) {
                    for (int j = 2; j < 4; ++j) {
                        for (int l = 4; l < 6; ++l) {
                            final boolean up = (connections & 1 << i) != 0x0;
                            final boolean right = (connections & 1 << j) != 0x0;
                            final boolean left = (connections & 1 << l) != 0x0;
                            final int s = (up + right + left) ? 1 : 0;
                            final Vector3 v5 = ModelHelper.axes[i];
                            final Vector3 v6 = ModelHelper.axes[j];
                            final Vector3 v7 = ModelHelper.axes[l];
                            if (s == 3) {
                                final Vector3 a2 = v5.copy().multiply(this.size).add(v6.copy().multiply(this.size).add(v7.copy().multiply(this.innerSize)));
                                final Vector3 a3 = v5.copy().multiply(this.size).add(v6.copy().multiply(this.innerSize).add(v7.copy().multiply(this.size)));
                                final Vector3 a4 = v5.copy().multiply(this.innerSize).add(v6.copy().multiply(this.size).add(v7.copy().multiply(this.size)));
                                v.add(toVertex5(a2, i));
                                v.add(toVertex5(a4, i));
                                v.add(toVertex5(a3, i));
                                v.add(toVertex5(a2, i));
                            }
                            else if (s == 0) {
                                final Vector3 a2 = v5.copy().multiply(this.size).add(v6.copy().multiply(this.innerSize).add(v7.copy().multiply(this.innerSize)));
                                final Vector3 a3 = v5.copy().multiply(this.innerSize).add(v6.copy().multiply(this.innerSize).add(v7.copy().multiply(this.size)));
                                final Vector3 a4 = v5.copy().multiply(this.innerSize).add(v6.copy().multiply(this.size).add(v7.copy().multiply(this.innerSize)));
                                v.add(toVertex5(a2, 0));
                                v.add(toVertex5(a4, 0));
                                v.add(toVertex5(a3, 0));
                                v.add(toVertex5(a2, 0));
                            }
                            else if (s == 1) {
                                Vector3 a2;
                                Vector3 a3;
                                Vector3 a4;
                                if (up) {
                                    a2 = v5;
                                    a3 = v6;
                                    a4 = v7;
                                }
                                else if (right) {
                                    a2 = v6;
                                    a3 = v5;
                                    a4 = v7;
                                }
                                else {
                                    a2 = v7;
                                    a3 = v5;
                                    a4 = v6;
                                }
                                v.add(toVertex5(a2.copy().multiply(this.innerSize).add(a3.copy().multiply(this.size)).add(a4.copy().multiply(this.innerSize)), 0));
                                v.add(toVertex5(a2.copy().multiply(this.size).add(a3.copy().multiply(this.size).add(a4.copy().multiply(this.innerSize))), 0));
                                v.add(toVertex5(a2.copy().multiply(this.size).add(a3.copy().multiply(this.innerSize)).add(a4.copy().multiply(this.size)), 0));
                                v.add(toVertex5(a2.copy().multiply(this.innerSize).add(a3.copy().multiply(this.innerSize)).add(a4.copy().multiply(this.size)), 0));
                            }
                            else if (s == 2) {
                                int dir;
                                Vector3 a5;
                                Vector3 a6;
                                Vector3 a7;
                                if (!up) {
                                    dir = i;
                                    a5 = v5;
                                    a6 = v6;
                                    a7 = v7;
                                }
                                else if (!right) {
                                    dir = j;
                                    a5 = v6;
                                    a6 = v5;
                                    a7 = v7;
                                }
                                else {
                                    dir = l;
                                    a5 = v7;
                                    a6 = v5;
                                    a7 = v6;
                                }
                                v.add(toVertex5(a5.copy().multiply(this.size).add(a6.copy().multiply(this.innerSize)).add(a7.copy().multiply(this.innerSize)), dir));
                                v.add(toVertex5(a5.copy().multiply(this.size).add(a6.copy().multiply(this.size)).add(a7.copy().multiply(this.innerSize)), dir));
                                v.add(toVertex5(a5.copy().multiply(this.innerSize).add(a6.copy().multiply(this.size)).add(a7.copy().multiply(this.size)), dir));
                                v.add(toVertex5(a5.copy().multiply(this.size).add(a6.copy().multiply(this.innerSize)).add(a7.copy().multiply(this.size)), dir));
                            }
                        }
                    }
                }
            }
            return v;
        }
    }
    
    public static class SideTubeGen
    {
        public double s;
        public double s2;
        public double h;
        public static CCModel[] standardTubes;
        public static CCModel[] standardTubesInner;
        
        public SideTubeGen(final double s) {
            this(s, s + 0.09375);
        }
        
        public SideTubeGen(final double s, final double s2) {
            this.h = 1.0;
            this.s = s;
            this.s2 = s2;
        }
        
        public SideTubeGen contract(final double h) {
            this.h = h;
            return this;
        }
        
        public Cuboid6 newCube(final Vector3 min, final Vector3 max) {
            if (min.x > max.x) {
                final double temp = min.x;
                min.x = max.x;
                max.x = temp;
            }
            if (min.y > max.y) {
                final double temp = min.y;
                min.y = max.y;
                max.y = temp;
            }
            if (min.z > max.z) {
                final double temp = min.z;
                min.z = max.z;
                max.z = temp;
            }
            if (this.h < 1.0) {
                final Vector3 mid = min.copy().add(max).multiply(0.5);
                min.x = ((min.x <= -0.5 || min.x >= 0.5) ? min.x : ((min.x - mid.x) * this.h + mid.x));
                min.y = ((min.y <= -0.5 || min.y >= 0.5) ? min.y : ((min.y - mid.y) * this.h + mid.y));
                min.z = ((min.z <= -0.5 || min.z >= 0.5) ? min.z : ((min.z - mid.z) * this.h + mid.z));
                max.x = ((max.x <= -0.5 || max.x >= 0.5) ? max.x : ((max.x - mid.x) * this.h + mid.x));
                max.y = ((max.y <= -0.5 || max.y >= 0.5) ? max.y : ((max.y - mid.y) * this.h + mid.y));
                max.z = ((max.z <= -0.5 || max.z >= 0.5) ? max.z : ((max.z - mid.z) * this.h + mid.z));
            }
            return new Cuboid6(min, max);
        }
        
        private LinkedList<Vertex5> generateConnections(final int i) {
            final LinkedList<Vertex5> vecs = new LinkedList<Vertex5>();
            Vector3 a = ModelHelper.axes[i];
            Vector3 b = ModelHelper.axes[ModelHelper.orthogAxes[i][0]];
            Vector3 c = ModelHelper.axes[ModelHelper.orthogAxes[i][1]];
            for (int x = -1; x <= 1; x += 2) {
                for (int y = -1; y <= 1; y += 2) {
                    final Cuboid6 cube = this.newCube(a.copy().multiply(this.s2).add(b.copy().multiply(this.s * x)).add(c.copy().multiply(this.s * y)), a.copy().multiply(this.h / 2.0).add(b.copy().multiply(this.s2 * x)).add(c.copy().multiply(this.s2 * y)));
                    ModelHelper.addSideFaces(vecs, cube, 1 << i ^ 0x3F);
                }
            }
            for (int j = 0; j < 6; ++j) {
                if (i != j && (i ^ 0x1) != j) {
                    a = ModelHelper.axes[i];
                    b = ModelHelper.axes[j];
                    final int orthog = ModelHelper.orthogonals[i][j];
                    c = ModelHelper.axes[orthog];
                    final Cuboid6 cube = this.newCube(a.copy().multiply(this.h / 2.0 - (this.s2 - this.s)).add(b.copy().multiply(this.s)).add(c.copy().multiply(this.s)), a.copy().multiply(this.h / 2.0).add(b.copy().multiply(this.s2)).add(c.copy().multiply(-this.s)));
                    ModelHelper.addSideFaces(vecs, cube, 1 << orthog | 1 << (orthog ^ 0x1));
                }
            }
            return vecs;
        }
        
        private LinkedList<Vertex5> generateIntersections(final int connections) {
            final LinkedList<Vertex5> vecs = new LinkedList<Vertex5>();
            final boolean cullSides = false;
            for (int i = 0; i < 6; ++i) {
                if ((connections & 1 << i) != 0x0) {
                    final Vector3 a = ModelHelper.axes[i];
                    final Vector3 b = ModelHelper.axes[ModelHelper.orthogAxes[i][0]];
                    final Vector3 c = ModelHelper.axes[ModelHelper.orthogAxes[i][1]];
                    for (int x = -1; x <= 1; x += 2) {
                        for (int y = -1; y <= 1; y += 2) {
                            final Cuboid6 cube = this.newCube(a.copy().multiply(this.s2).add(b.copy().multiply(this.s * x)).add(c.copy().multiply(this.s * y)), a.copy().multiply(this.h / 2.0).add(b.copy().multiply(this.s2 * x)).add(c.copy().multiply(this.s2 * y)));
                            ModelHelper.addSideFaces(vecs, cube, 1 << i | 1 << (i ^ 0x1));
                        }
                    }
                }
            }
            for (final int[] pair : ModelHelper.edgePairs) {
                if (cullSides || (connections & 1 << pair[0]) != 0x0 == ((connections & 1 << pair[1]) != 0x0)) {
                    final Vector3 a = ModelHelper.axes[pair[0]];
                    final Vector3 b = ModelHelper.axes[pair[1]];
                    final int orthog = ModelHelper.orthogonals[pair[0]][pair[1]];
                    final Vector3 c = ModelHelper.axes[orthog];
                    final Cuboid6 cube = this.newCube(a.copy().multiply(this.s).add(b.copy().multiply(this.s)).add(c.copy().multiply(this.s)), a.copy().multiply(this.s2).add(b.copy().multiply(this.s2)).add(c.copy().multiply(-this.s)));
                    ModelHelper.addSideFaces(vecs, cube, 1 << orthog | 1 << (orthog ^ 0x1));
                }
            }
            for (final int[] cr : ModelHelper.cornerTriplets) {
                final Vector3 a = ModelHelper.axes[cr[0]];
                final Vector3 b = ModelHelper.axes[cr[1]];
                final Vector3 c = ModelHelper.axes[cr[2]];
                final Cuboid6 cube = this.newCube(a.copy().multiply(this.s).add(b.copy().multiply(this.s)).add(c.copy().multiply(this.s)), a.copy().multiply(this.s2).add(b.copy().multiply(this.s2)).add(c.copy().multiply(this.s2)));
                int m = (1 << cr[0] & connections) | (1 << cr[1] & connections) | (1 << cr[2] & connections);
                if (cullSides || (connections & 1 << cr[1]) != 0x0 == ((connections & 1 << cr[2]) != 0x0)) {
                    m |= 1 << (cr[0] ^ 0x1);
                }
                if (cullSides || (connections & 1 << cr[0]) != 0x0 == ((connections & 1 << cr[2]) != 0x0)) {
                    m |= 1 << (cr[1] ^ 0x1);
                }
                if (cullSides || (connections & 1 << cr[0]) != 0x0 == ((connections & 1 << cr[1]) != 0x0)) {
                    m |= 1 << (cr[2] ^ 0x1);
                }
                ModelHelper.addSideFaces(vecs, cube, m);
            }
            return vecs;
        }
        
        public CCModel[] generateModels() {
            final CCModel[] models = new CCModel[70];
            for (int i = 0; i < 64; ++i) {
                LinkedList<Vertex5> v = this.generateIntersections(i);
                v = ModelHelper.simplifyModel(v);
                final int n = v.size();
                models[i] = CCModel.newModel(7, n * 2);
                for (int j = 0; j < n; ++j) {
                    final Vertex5 nv = v.get(j);
                    models[i].verts[j] = nv;
                }
                CCModel.generateBackface(models[i], 0, models[i], n, n);
                ModelHelper.finalizeModel(models[i]);
            }
            for (int i = 0; i < 6; ++i) {
                LinkedList<Vertex5> v = this.generateConnections(i);
                v = ModelHelper.simplifyModel(v);
                final int n = v.size();
                models[64 + i] = CCModel.newModel(7, n);
                for (int j = 0; j < n; ++j) {
                    final Vertex5 nv = v.get(j);
                    models[64 + i].verts[j] = nv;
                }
                ModelHelper.finalizeModel(models[64 + i]);
            }
            return models;
        }
        
        static {
            SideTubeGen.standardTubes = new SideTubeGen(0.1876).generateModels();
            SideTubeGen.standardTubesInner = new SideTubeGen(0.1876).contract(0.999).generateModels();
        }
    }
}
