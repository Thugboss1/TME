// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.repack.codechicken.lib.render;

import codechicken.lib.vec.Vector3;
import java.util.function.Predicate;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import codechicken.lib.vec.Vertex5;
import java.util.LinkedList;
import codechicken.lib.render.CCModel;

public class ModelHelper
{
    public static CCModel quadulate(final CCModel inModel) {
        if (inModel.vertexMode == 7) {
            throw new IllegalArgumentException("Cannot quadulate a quad model. Check if the model is triangles before calling this");
        }
        final LinkedList<Vertex5> inVerts = new LinkedList<Vertex5>();
        Collections.addAll(inVerts, inModel.getVertices());
        final List<Vertex5> verts = new LinkedList<Vertex5>();
        final Iterator<Vertex5> iter = inVerts.iterator();
        while (iter.hasNext()) {
            verts.add(iter.next());
            verts.add(iter.next());
            final Vertex5 copy = iter.next();
            verts.add(copy);
            verts.add(copy.copy());
        }
        final CCModel outModel = CCModel.quadModel(verts.size());
        outModel.verts = verts.toArray(new Vertex5[0]);
        return outModel;
    }
    
    public static CCModel simplifyModel(final CCModel model) {
        final List<Vertex5> verts = new LinkedList<Vertex5>();
        Collections.addAll(verts, model.getVertices());
        final List<Vertex5> combinedVerts = simplifyModel(verts);
        final CCModel outModel = CCModel.quadModel(combinedVerts.size());
        outModel.verts = combinedVerts.toArray(new Vertex5[0]);
        return outModel;
    }
    
    public static LinkedList<Vertex5> simplifyModel(final List<Vertex5> in) {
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
    
    private static class Face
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
}
