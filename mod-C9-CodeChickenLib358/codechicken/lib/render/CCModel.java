// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import codechicken.lib.vec.ITransformation;
import java.util.LinkedList;
import codechicken.lib.util.VectorUtils;
import java.util.Collection;
import codechicken.lib.util.ArrayUtils;
import codechicken.lib.vec.TransformationList;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.uv.UV;
import java.util.List;
import codechicken.lib.vec.uv.UVTranslation;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.pipeline.VertexAttribute;
import codechicken.lib.vec.uv.UVTransformation;
import codechicken.lib.vec.Transformation;
import java.util.Iterator;
import codechicken.lib.render.pipeline.attribute.LightCoordAttribute;
import codechicken.lib.lighting.LC;
import codechicken.lib.render.pipeline.attribute.ColourAttribute;
import java.util.Arrays;
import codechicken.lib.render.pipeline.attribute.LightingAttribute;
import codechicken.lib.lighting.LightModel;
import codechicken.lib.vec.Cuboid6;
import codechicken.lib.render.pipeline.attribute.AttributeKey;
import codechicken.lib.render.pipeline.attribute.NormalAttribute;
import codechicken.lib.vec.Vector3;
import java.util.ArrayList;
import codechicken.lib.vec.Vertex5;
import codechicken.lib.util.Copyable;
import codechicken.lib.render.pipeline.IVertexSource;

public class CCModel implements IVertexSource, Copyable<CCModel>
{
    public final int vertexMode;
    public final int vp;
    public Vertex5[] verts;
    public ArrayList<Object> attributes;
    
    protected CCModel(final int vertexMode) {
        this.attributes = new ArrayList<Object>();
        if (vertexMode != 7 && vertexMode != 4) {
            throw new IllegalArgumentException("Models must be GL_QUADS or GL_TRIANGLES");
        }
        this.vp = (((this.vertexMode = vertexMode) == 7) ? 4 : 3);
    }
    
    public Vector3[] normals() {
        return this.getAttributes(NormalAttribute.attributeKey);
    }
    
    @Override
    public Vertex5[] getVertices() {
        return this.verts;
    }
    
    @Override
    public <T> T getAttributes(final AttributeKey<T> attr) {
        if (attr.attributeKeyIndex < this.attributes.size()) {
            return (T)this.attributes.get(attr.attributeKeyIndex);
        }
        return null;
    }
    
    @Override
    public boolean hasAttribute(final AttributeKey<?> attr) {
        return attr.attributeKeyIndex < this.attributes.size() && this.attributes.get(attr.attributeKeyIndex) != null;
    }
    
    @Override
    public void prepareVertex(final CCRenderState state) {
    }
    
    public <T> T getOrAllocate(final AttributeKey<T> attr) {
        T array = (T)this.getAttributes((AttributeKey<Object>)attr);
        if (array == null) {
            while (this.attributes.size() <= attr.attributeKeyIndex) {
                this.attributes.add(null);
            }
            this.attributes.set(attr.attributeKeyIndex, array = attr.newArray(this.verts.length));
        }
        return array;
    }
    
    public CCModel generateBox(int i, double x1, double y1, double z1, final double w, final double h, final double d, final double tx, final double ty, final double tw, final double th, final double f) {
        double x2 = x1 + w;
        double y2 = y1 + h;
        double z2 = z1 + d;
        x1 /= f;
        x2 /= f;
        y1 /= f;
        y2 /= f;
        z1 /= f;
        z2 /= f;
        double u1 = (tx + d + w) / tw;
        double v1 = (ty + d) / th;
        double u2 = (tx + d * 2.0 + w) / tw;
        double v2 = ty / th;
        this.verts[i++] = new Vertex5(x1, y1, z2, u1, v2);
        this.verts[i++] = new Vertex5(x1, y1, z1, u1, v1);
        this.verts[i++] = new Vertex5(x2, y1, z1, u2, v1);
        this.verts[i++] = new Vertex5(x2, y1, z2, u2, v2);
        u1 = (tx + d) / tw;
        v1 = (ty + d) / th;
        u2 = (tx + d + w) / tw;
        v2 = ty / th;
        this.verts[i++] = new Vertex5(x2, y2, z2, u2, v2);
        this.verts[i++] = new Vertex5(x2, y2, z1, u2, v1);
        this.verts[i++] = new Vertex5(x1, y2, z1, u1, v1);
        this.verts[i++] = new Vertex5(x1, y2, z2, u1, v2);
        u1 = (tx + d + w) / tw;
        v1 = (ty + d) / th;
        u2 = (tx + d) / tw;
        v2 = (ty + d + h) / th;
        this.verts[i++] = new Vertex5(x1, y2, z1, u2, v1);
        this.verts[i++] = new Vertex5(x2, y2, z1, u1, v1);
        this.verts[i++] = new Vertex5(x2, y1, z1, u1, v2);
        this.verts[i++] = new Vertex5(x1, y1, z1, u2, v2);
        u1 = (tx + d * 2.0 + w * 2.0) / tw;
        v1 = (ty + d) / th;
        u2 = (tx + d * 2.0 + w) / tw;
        v2 = (ty + d + h) / th;
        this.verts[i++] = new Vertex5(x1, y2, z2, u1, v1);
        this.verts[i++] = new Vertex5(x1, y1, z2, u1, v2);
        this.verts[i++] = new Vertex5(x2, y1, z2, u2, v2);
        this.verts[i++] = new Vertex5(x2, y2, z2, u2, v1);
        u1 = (tx + d) / tw;
        v1 = (ty + d) / th;
        u2 = tx / tw;
        v2 = (ty + d + h) / th;
        this.verts[i++] = new Vertex5(x1, y2, z2, u2, v1);
        this.verts[i++] = new Vertex5(x1, y2, z1, u1, v1);
        this.verts[i++] = new Vertex5(x1, y1, z1, u1, v2);
        this.verts[i++] = new Vertex5(x1, y1, z2, u2, v2);
        u1 = (tx + d * 2.0 + w) / tw;
        v1 = (ty + d) / th;
        u2 = (tx + d + w) / tw;
        v2 = (ty + d + h) / th;
        this.verts[i++] = new Vertex5(x2, y1, z2, u1, v2);
        this.verts[i++] = new Vertex5(x2, y1, z1, u2, v2);
        this.verts[i++] = new Vertex5(x2, y2, z1, u2, v1);
        this.verts[i++] = new Vertex5(x2, y2, z2, u1, v1);
        return this;
    }
    
    public CCModel generateBlock(final int i, final Cuboid6 bounds) {
        return this.generateBlock(i, bounds, 0);
    }
    
    public CCModel generateBlock(final int i, final Cuboid6 bounds, final int mask) {
        return this.generateBlock(i, bounds.min.x, bounds.min.y, bounds.min.z, bounds.max.x, bounds.max.y, bounds.max.z, mask);
    }
    
    public CCModel generateBlock(final int i, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        return this.generateBlock(i, x1, y1, z1, x2, y2, z2, 0);
    }
    
    public CCModel generateBlock(int i, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2, final int mask) {
        if ((mask & 0x1) == 0x0) {
            final double u1 = x1;
            final double v1 = z1;
            final double u2 = x2;
            final double v2 = z2;
            this.verts[i++] = new Vertex5(x1, y1, z2, u1, v2, 0);
            this.verts[i++] = new Vertex5(x1, y1, z1, u1, v1, 0);
            this.verts[i++] = new Vertex5(x2, y1, z1, u2, v1, 0);
            this.verts[i++] = new Vertex5(x2, y1, z2, u2, v2, 0);
        }
        if ((mask & 0x2) == 0x0) {
            final double u1 = x1;
            final double v1 = z1;
            final double u2 = x2;
            final double v2 = z2;
            this.verts[i++] = new Vertex5(x2, y2, z2, u2, v2, 1);
            this.verts[i++] = new Vertex5(x2, y2, z1, u2, v1, 1);
            this.verts[i++] = new Vertex5(x1, y2, z1, u1, v1, 1);
            this.verts[i++] = new Vertex5(x1, y2, z2, u1, v2, 1);
        }
        if ((mask & 0x4) == 0x0) {
            final double u1 = 1.0 - x1;
            final double v1 = 1.0 - y2;
            final double u2 = 1.0 - x2;
            final double v2 = 1.0 - y1;
            this.verts[i++] = new Vertex5(x1, y1, z1, u1, v2, 2);
            this.verts[i++] = new Vertex5(x1, y2, z1, u1, v1, 2);
            this.verts[i++] = new Vertex5(x2, y2, z1, u2, v1, 2);
            this.verts[i++] = new Vertex5(x2, y1, z1, u2, v2, 2);
        }
        if ((mask & 0x8) == 0x0) {
            final double u1 = x1;
            final double v1 = 1.0 - y2;
            final double u2 = x2;
            final double v2 = 1.0 - y1;
            this.verts[i++] = new Vertex5(x2, y1, z2, u2, v2, 3);
            this.verts[i++] = new Vertex5(x2, y2, z2, u2, v1, 3);
            this.verts[i++] = new Vertex5(x1, y2, z2, u1, v1, 3);
            this.verts[i++] = new Vertex5(x1, y1, z2, u1, v2, 3);
        }
        if ((mask & 0x10) == 0x0) {
            final double u1 = z1;
            final double v1 = 1.0 - y2;
            final double u2 = z2;
            final double v2 = 1.0 - y1;
            this.verts[i++] = new Vertex5(x1, y1, z2, u2, v2, 4);
            this.verts[i++] = new Vertex5(x1, y2, z2, u2, v1, 4);
            this.verts[i++] = new Vertex5(x1, y2, z1, u1, v1, 4);
            this.verts[i++] = new Vertex5(x1, y1, z1, u1, v2, 4);
        }
        if ((mask & 0x20) == 0x0) {
            final double u1 = 1.0 - z1;
            final double v1 = 1.0 - y2;
            final double u2 = 1.0 - z2;
            final double v2 = 1.0 - y1;
            this.verts[i++] = new Vertex5(x2, y1, z1, u1, v2, 5);
            this.verts[i++] = new Vertex5(x2, y2, z1, u1, v1, 5);
            this.verts[i++] = new Vertex5(x2, y2, z2, u2, v1, 5);
            this.verts[i++] = new Vertex5(x2, y1, z2, u2, v2, 5);
        }
        return this;
    }
    
    public CCModel computeNormals() {
        return this.computeNormals(0, this.verts.length);
    }
    
    public CCModel computeNormals(final int start, final int length) {
        if (length % this.vp != 0 || start % this.vp != 0) {
            throw new IllegalArgumentException("Cannot generate normals across polygons");
        }
        final Vector3[] normals = this.getOrAllocate(NormalAttribute.attributeKey);
        for (int k = 0; k < length; k += this.vp) {
            final int i = k + start;
            final Vector3 diff1 = this.verts[i + 1].vec.copy().subtract(this.verts[i].vec);
            final Vector3 diff2 = this.verts[i + this.vp - 1].vec.copy().subtract(this.verts[i].vec);
            normals[i] = diff1.crossProduct(diff2).normalize();
            for (int d = 1; d < this.vp; ++d) {
                normals[i + d] = normals[i].copy();
            }
        }
        return this;
    }
    
    public CCModel computeLighting(final LightModel light) {
        final Vector3[] normals = this.normals();
        int[] colours = this.getAttributes(LightingAttribute.attributeKey);
        if (colours == null) {
            colours = this.getOrAllocate(LightingAttribute.attributeKey);
            Arrays.fill(colours, -1);
        }
        for (int k = 0; k < this.verts.length; ++k) {
            colours[k] = light.apply(colours[k], normals[k]);
        }
        return this;
    }
    
    public CCModel setColour(final int c) {
        final int[] colours = this.getOrAllocate(ColourAttribute.attributeKey);
        Arrays.fill(colours, c);
        return this;
    }
    
    public CCModel computeLightCoords() {
        final LC[] lcs = this.getOrAllocate(LightCoordAttribute.attributeKey);
        final Vector3[] normals = this.normals();
        for (int i = 0; i < this.verts.length; ++i) {
            lcs[i] = new LC().compute(this.verts[i].vec, normals[i]);
        }
        return this;
    }
    
    public CCModel smoothNormals() {
        final ArrayList<PositionNormalEntry> map = new ArrayList<PositionNormalEntry>();
        final Vector3[] normals = this.normals();
        int k = 0;
    Label_0015:
        while (k < this.verts.length) {
            final Vector3 vec = this.verts[k].vec;
            while (true) {
                for (final PositionNormalEntry e : map) {
                    if (e.positionEqual(vec)) {
                        e.addNormal(normals[k]);
                        ++k;
                        continue Label_0015;
                    }
                }
                map.add(new PositionNormalEntry(vec).addNormal(normals[k]));
                continue;
            }
        }
        for (final PositionNormalEntry e2 : map) {
            if (e2.normals.size() <= 1) {
                continue;
            }
            final Vector3 new_n = new Vector3();
            for (final Vector3 n : e2.normals) {
                new_n.add(n);
            }
            new_n.normalize();
            for (final Vector3 n : e2.normals) {
                n.set(new_n);
            }
        }
        return this;
    }
    
    public CCModel apply(final Transformation t) {
        for (final Vertex5 vert : this.verts) {
            vert.apply(t);
        }
        final Vector3[] normals = this.normals();
        if (normals != null) {
            for (final Vector3 normal : normals) {
                t.applyN(normal);
            }
        }
        return this;
    }
    
    public CCModel apply(final UVTransformation uvt) {
        for (final Vertex5 vert : this.verts) {
            vert.apply(uvt);
        }
        return this;
    }
    
    public CCModel expand(final int extraVerts) {
        final int newLen = this.verts.length + extraVerts;
        this.verts = Arrays.copyOf(this.verts, newLen);
        for (int i = 0; i < this.attributes.size(); ++i) {
            if (this.attributes.get(i) != null) {
                this.attributes.set(i, VertexAttribute.copyOf(AttributeKey.AttributeKeyRegistry.getAttributeKey(i), this.attributes.get(i), newLen));
            }
        }
        return this;
    }
    
    public void render(final CCRenderState state, final double x, final double y, final double z, final double u, final double v) {
        this.render(state, new Vector3(x, y, z).translation(), new UVTranslation(u, v));
    }
    
    public void render(final CCRenderState state, final double x, final double y, final double z, final UVTransformation u) {
        this.render(state, new Vector3(x, y, z).translation(), u);
    }
    
    public void render(final CCRenderState state, final Transformation t, final double u, final double v) {
        this.render(state, t, new UVTranslation(u, v));
    }
    
    public void render(final CCRenderState state, final IVertexOperation... ops) {
        this.render(state, 0, this.verts.length, ops);
    }
    
    public void render(final CCRenderState state, final int start, final int end, final IVertexOperation... ops) {
        state.setPipeline(this, start, end, ops);
        state.render();
    }
    
    public static CCModel quadModel(final int numVerts) {
        return newModel(7, numVerts);
    }
    
    public static CCModel triModel(final int numVerts) {
        return newModel(4, numVerts);
    }
    
    public static CCModel newModel(final int vertexMode, final int numVerts) {
        final CCModel model = newModel(vertexMode);
        model.verts = new Vertex5[numVerts];
        return model;
    }
    
    public static CCModel newModel(final int vertexMode) {
        return new CCModel(vertexMode);
    }
    
    public static CCModel createModel(final List<Vector3> verts, final List<Vector3> uvs, final List<Vector3> normals, final int vertexMode, final List<int[]> polys) {
        final int vp = (vertexMode == 7) ? 4 : 3;
        if (polys.size() < vp || polys.size() % vp != 0) {
            throw new IllegalArgumentException("Invalid number of vertices for model: " + polys.size());
        }
        final boolean hasNormals = polys.get(0)[2] > 0;
        final CCModel model = newModel(vertexMode, polys.size());
        if (hasNormals) {
            model.getOrAllocate(NormalAttribute.attributeKey);
        }
        for (int i = 0; i < polys.size(); ++i) {
            final int[] ai = polys.get(i);
            final Vector3 vert = verts.get(ai[0] - 1).copy();
            final Vector3 uv = (ai[1] <= 0) ? new Vector3() : uvs.get(ai[1] - 1).copy();
            if (ai[2] > 0 != hasNormals) {
                throw new IllegalArgumentException("Normals are an all or nothing deal here.");
            }
            model.verts[i] = new Vertex5(vert, uv.x, uv.y);
            if (hasNormals) {
                model.normals()[i] = normals.get(ai[2] - 1).copy();
            }
        }
        return model;
    }
    
    public CCModel shrinkUVs(final double d) {
        for (int k = 0; k < this.verts.length; k += this.vp) {
            final UV uv = new UV();
            for (int i = 0; i < this.vp; ++i) {
                uv.add(this.verts[k + i].uv);
            }
            uv.multiply(1.0 / this.vp);
            for (int i = 0; i < this.vp; ++i) {
                final Vertex5 vert = this.verts[k + i];
                final UV uv2 = vert.uv;
                uv2.u += ((vert.uv.u < uv.u) ? d : (-d));
                final UV uv3 = vert.uv;
                uv3.v += ((vert.uv.v < uv.v) ? d : (-d));
            }
        }
        return this;
    }
    
    public CCModel sidedCopy(final int side1, final int side2, final Vector3 point) {
        return this.copy().apply(new TransformationList(new Transformation[] { ((ITransformation<Vector, Transformation>)Rotation.sideRotations[side1]).inverse(), Rotation.sideRotations[side2] }).at(point));
    }
    
    public static void copy(final CCModel src, final int srcpos, final CCModel dst, final int destpos, final int length) {
        for (int k = 0; k < length; ++k) {
            dst.verts[destpos + k] = src.verts[srcpos + k].copy();
        }
        for (int i = 0; i < src.attributes.size(); ++i) {
            if (src.attributes.get(i) != null) {
                ArrayUtils.arrayCopy(src.attributes.get(i), srcpos, dst.getOrAllocate(AttributeKey.AttributeKeyRegistry.getAttributeKey(i)), destpos, length);
            }
        }
    }
    
    public static void generateSidedModels(final CCModel[] models, final int side, final Vector3 point) {
        for (int s = 0; s < 6; ++s) {
            if (s != side) {
                models[s] = models[side].sidedCopy(side, s, point);
            }
        }
    }
    
    public static void generateSidedModelsH(final CCModel[] models, final int side, final Vector3 point) {
        for (int s = 2; s < 6; ++s) {
            if (s != side) {
                models[s] = models[side].sidedCopy(side, s, point);
            }
        }
    }
    
    public CCModel backfacedCopy() {
        return generateBackface(this, 0, this.copy(), 0, this.verts.length);
    }
    
    public static CCModel generateBackface(final CCModel src, final int srcpos, final CCModel dst, final int destpos, final int length) {
        final int vp = src.vp;
        if (srcpos % vp != 0 || destpos % vp != 0 || length % vp != 0) {
            throw new IllegalArgumentException("Vertices do not align with polygons");
        }
        final int[][] o = { { 0, 0 }, { 1, vp - 1 }, { 2, vp - 2 }, { 3, vp - 3 } };
        for (int i = 0; i < length; ++i) {
            final int b = i / vp * vp;
            final int d = i % vp;
            final int di = destpos + b + o[d][1];
            final int si = srcpos + b + o[d][0];
            dst.verts[di] = src.verts[si].copy();
            for (int a = 0; a < src.attributes.size(); ++a) {
                if (src.attributes.get(a) != null) {
                    ArrayUtils.arrayCopy(src.attributes.get(a), si, dst.getOrAllocate(AttributeKey.AttributeKeyRegistry.getAttributeKey(a)), di, 1);
                }
            }
            if (dst.normals() != null && dst.normals()[di] != null) {
                dst.normals()[di].negate();
            }
        }
        return dst;
    }
    
    public CCModel generateSidedParts(final int side, final Vector3 point) {
        if (this.verts.length % (6 * this.vp) != 0) {
            throw new IllegalArgumentException("Invalid number of vertices for sided part generation");
        }
        final int length = this.verts.length / 6;
        for (int s = 0; s < 6; ++s) {
            if (s != side) {
                this.generateSidedPart(side, s, point, length * side, length * s, length);
            }
        }
        return this;
    }
    
    public CCModel generateSidedPartsH(final int side, final Vector3 point) {
        if (this.verts.length % (4 * this.vp) != 0) {
            throw new IllegalArgumentException("Invalid number of vertices for sided part generation");
        }
        final int length = this.verts.length / 4;
        for (int s = 2; s < 6; ++s) {
            if (s != side) {
                this.generateSidedPart(side, s, point, length * (side - 2), length * (s - 2), length);
            }
        }
        return this;
    }
    
    public CCModel generateSidedPart(final int side1, final int side2, final Vector3 point, final int srcpos, final int destpos, final int length) {
        return this.apply(new TransformationList(new Transformation[] { ((ITransformation<Vector, Transformation>)Rotation.sideRotations[side1]).inverse(), Rotation.sideRotations[side2] }).at(point), srcpos, destpos, length);
    }
    
    public CCModel apply(final Transformation t, final int srcpos, final int destpos, final int length) {
        for (int k = 0; k < length; ++k) {
            this.verts[destpos + k] = this.verts[srcpos + k].copy();
            this.verts[destpos + k].vec.apply(t);
        }
        final Vector3[] normals = this.normals();
        if (normals != null) {
            for (int i = 0; i < length; ++i) {
                t.applyN(normals[destpos + i] = normals[srcpos + i].copy());
            }
        }
        return this;
    }
    
    public static CCModel combine(final Collection<CCModel> models) {
        if (models.isEmpty()) {
            return null;
        }
        int numVerts = 0;
        int vertexMode = -1;
        for (final CCModel model : models) {
            if (vertexMode == -1) {
                vertexMode = model.vertexMode;
            }
            if (vertexMode != model.vertexMode) {
                throw new IllegalArgumentException("Cannot combine models with different vertex modes");
            }
            numVerts += model.verts.length;
        }
        final CCModel c_model = newModel(vertexMode, numVerts);
        int i = 0;
        for (final CCModel model2 : models) {
            copy(model2, 0, c_model, i, model2.verts.length);
            i += model2.verts.length;
        }
        return c_model;
    }
    
    public CCModel twoFacedCopy() {
        final CCModel model = newModel(this.vertexMode, this.verts.length * 2);
        copy(this, 0, model, 0, this.verts.length);
        return generateBackface(model, 0, model, this.verts.length, this.verts.length);
    }
    
    @Override
    public CCModel copy() {
        final CCModel model = newModel(this.vertexMode, this.verts.length);
        copy(this, 0, model, 0, this.verts.length);
        return model;
    }
    
    public Vector3 collapse() {
        final Vector3 v = new Vector3();
        for (final Vertex5 vert : this.verts) {
            v.add(vert.vec);
        }
        v.multiply(1.0 / this.verts.length);
        return v;
    }
    
    public CCModel zOffset(final Cuboid6 offsets) {
        for (int k = 0; k < this.verts.length; ++k) {
            final Vertex5 vert = this.verts[k];
            final Vector3 normal = this.normals()[k];
            switch (VectorUtils.findSide(normal)) {
                case 0: {
                    final Vector3 vec = vert.vec;
                    vec.y += offsets.min.y;
                    break;
                }
                case 1: {
                    final Vector3 vec2 = vert.vec;
                    vec2.y += offsets.max.y;
                    break;
                }
                case 2: {
                    final Vector3 vec3 = vert.vec;
                    vec3.z += offsets.min.z;
                    break;
                }
                case 3: {
                    final Vector3 vec4 = vert.vec;
                    vec4.z += offsets.max.z;
                    break;
                }
                case 4: {
                    final Vector3 vec5 = vert.vec;
                    vec5.x += offsets.min.x;
                    break;
                }
                case 5: {
                    final Vector3 vec6 = vert.vec;
                    vec6.x += offsets.max.x;
                    break;
                }
            }
        }
        return this;
    }
    
    public Cuboid6 bounds() {
        final Vector3 vec1 = this.verts[0].vec;
        final Cuboid6 c = new Cuboid6(vec1.copy(), vec1.copy());
        for (int i = 1; i < this.verts.length; ++i) {
            c.enclose(this.verts[i].vec);
        }
        return c;
    }
    
    private static class PositionNormalEntry
    {
        public Vector3 pos;
        public LinkedList<Vector3> normals;
        
        public PositionNormalEntry(final Vector3 position) {
            this.normals = new LinkedList<Vector3>();
            this.pos = position;
        }
        
        public boolean positionEqual(final Vector3 v) {
            return this.pos.x == v.x && this.pos.y == v.y && this.pos.z == v.z;
        }
        
        public PositionNormalEntry addNormal(final Vector3 normal) {
            this.normals.add(normal);
            return this;
        }
    }
}
