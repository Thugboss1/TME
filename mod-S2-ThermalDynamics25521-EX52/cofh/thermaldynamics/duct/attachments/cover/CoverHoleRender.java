// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.cover;

import codechicken.lib.colour.Colour;
import codechicken.lib.vec.Vertex5;
import cofh.core.util.helpers.MathHelper;
import codechicken.lib.vec.Vector3;
import java.util.ArrayList;
import cofh.thermaldynamics.init.TDProps;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import codechicken.lib.render.CCQuad;
import java.util.List;

public class CoverHoleRender
{
    public static final CoverTransformer hollowDuct;
    public static final CoverTransformer hollowDuctLarge;
    public static final CoverTransformer hollowDuctTile;
    public static final CoverTransformer hollowDuctCryo;
    public static final CoverTransformer hollowDuctTransport;
    
    public static List<CCQuad> holify(final List<CCQuad> quads, final int side, final CoverTransformer transformer) {
        return quads.stream().map((Function<? super Object, ?>)Quad::new).flatMap(quad -> quad.sliceStretchBake(side, transformer).stream()).collect((Collector<? super Object, ?, List<CCQuad>>)Collectors.toList());
    }
    
    public static CoverTransformer hollowCover(final float w) {
        return new CoverTransformer(new ITransformer[] { new TransformSquare(0.0f, w, 0.0f, 1.0f), new TransformSquare(1.0f - w, 1.0f, 0.0f, 1.0f), new TransformSquare(w, 1.0f - w, 0.0f, w), new TransformSquare(w, 1.0f - w, 1.0f - w, 1.0f) });
    }
    
    public static CoverTransformer octaCover(final float w, final float k) {
        return new CoverTransformer(new ITransformer[] { new TransformSquare(0.0f, w, 0.0f, 1.0f), new TransformSquare(1.0f - w, 1.0f, 0.0f, 1.0f), new TransformSquare(w, 1.0f - w, 0.0f, w), new TransformSquare(w, 1.0f - w, 1.0f - w, 1.0f), new TriTransformer(w, w + 0.5f - k, false, false), new TriTransformer(w, w + 0.5f - k, false, true), new TriTransformer(w, w + 0.5f - k, true, false), new TriTransformer(w, w + 0.5f - k, true, true) });
    }
    
    public static CoverTransformer octaCover(final float k) {
        return new CoverTransformer(new ITransformer[] { new TriTransformer(0.0f, 0.5f - k, false, false), new TriTransformer(0.0f, 0.5f - k, false, true), new TriTransformer(0.0f, 0.5f - k, true, false), new TriTransformer(0.0f, 0.5f - k, true, true) });
    }
    
    static {
        hollowDuct = hollowCover(0.3125f);
        hollowDuctLarge = hollowCover(0.28125f);
        hollowDuctTile = hollowCover(0.25f);
        hollowDuctCryo = octaCover(0.125f, 0.1812f);
        hollowDuctTransport = octaCover(0.5f * (1.0f - TDProps.largeInnerModelScaling), 0.1812f);
    }
    
    public static class Quad
    {
        protected CCQuad quad;
        
        public Quad(final CCQuad quad) {
            this.quad = quad;
        }
        
        public List<CCQuad> sliceStretchBake(final int side, final CoverTransformer transformer) {
            final float[][] uvTransform = this.getUVTransform(this.quad, side);
            final List<CCQuad> quads = new ArrayList<CCQuad>();
            if (uvTransform == null) {
                quads.add(this.bake());
                return quads;
            }
            for (final ITransformer trans : transformer.getTransformers()) {
                final Quad slice = this.slice(side, trans, uvTransform);
                if (slice.notEmpty()) {
                    quads.add(slice.bake());
                }
            }
            return quads;
        }
        
        private boolean notEmpty() {
            final Vector3 a = this.quad.vertices[0].vec;
            byte f = 0;
            boolean flagX = true;
            boolean flagY = true;
            boolean flagZ = true;
            for (int i = 1; i < 4; ++i) {
                final Vector3 b = this.quad.vertices[i].vec;
                if (flagX && Math.abs(a.x - b.x) > 9.999999747378752E-5) {
                    flagX = false;
                    ++f;
                }
                if (flagY && Math.abs(a.y - b.y) > 9.999999747378752E-5) {
                    flagY = false;
                    ++f;
                }
                if (flagZ && Math.abs(a.z - b.z) > 9.999999747378752E-5) {
                    flagZ = false;
                    ++f;
                }
                if (f > 1) {
                    return true;
                }
            }
            return false;
        }
        
        public Quad slice(final int side, final ITransformer transformer, final float[][] uvTransform) {
            final CCQuad v = this.quad.copy();
            final int s = side >> 1;
            for (int i = 0; i < 4; ++i) {
                final Vector3 vec = v.vertices[i].vec;
                float dx;
                float dy;
                if (s == 0) {
                    dx = (float)vec.x;
                    dy = (float)vec.z;
                }
                else if (s == 1) {
                    dx = (float)vec.x;
                    dy = (float)vec.y;
                }
                else {
                    dx = (float)vec.z;
                    dy = (float)vec.y;
                }
                if (transformer.shouldTransform(dx, dy)) {
                    final float dx2 = transformer.transformX(dx, dy);
                    final float dy2 = transformer.transformY(dx, dy);
                    if (s == 0) {
                        vec.x = dx2;
                        vec.z = dy2;
                    }
                    else if (s == 1) {
                        vec.x = dx2;
                        vec.y = dy2;
                    }
                    else {
                        vec.z = dx2;
                        vec.y = dy2;
                    }
                    if (uvTransform != null) {
                        final float[] newTex = new float[8];
                        for (int j = 0; j < 8; ++j) {
                            newTex[j] = uvTransform[0][j] + uvTransform[1][j] * dx2 + uvTransform[2][j] * dy2;
                        }
                        v.vertices[i].uv.u = newTex[0];
                        v.vertices[i].uv.v = newTex[1];
                        v.colours[i].set((int)MathHelper.clamp(newTex[2], 0.0f, 255.0f), (int)MathHelper.clamp(newTex[3], 0.0f, 255.0f), (int)MathHelper.clamp(newTex[4], 0.0f, 255.0f), (int)MathHelper.clamp(newTex[5], 0.0f, 255.0f));
                        v.lightMaps[i] = ((int)MathHelper.clamp(newTex[6], 0.0f, 65535.0f) | (int)MathHelper.clamp(newTex[7], 0.0f, 65535.0f) << 16);
                    }
                }
            }
            return new Quad(v);
        }
        
        public CCQuad bake() {
            return this.quad;
        }
        
        public float[][] getUVTransform(final CCQuad quad, final int side) {
            final int s = side >> 1;
            float n = 0.0f;
            float sx = 0.0f;
            float sy = 0.0f;
            float sxy = 0.0f;
            float sxx = 0.0f;
            float syy = 0.0f;
            final float[][] XY = new float[3][8];
            for (int v = 0; v < 4; ++v) {
                final Vertex5 vert = quad.vertices[v];
                final Colour colour = quad.colours[v];
                ++n;
                float dx;
                float dy;
                if (s == 0) {
                    dx = (float)vert.vec.x;
                    dy = (float)vert.vec.z;
                }
                else if (s == 1) {
                    dx = (float)vert.vec.x;
                    dy = (float)vert.vec.y;
                }
                else {
                    dx = (float)vert.vec.z;
                    dy = (float)vert.vec.y;
                }
                sx += dx;
                sy += dy;
                sxy += dx * dy;
                syy += dy * dy;
                sxx += dx * dx;
                final float[] tex = { (float)vert.uv.u, (float)vert.uv.v, (float)(colour.r & 0xFF), (float)(colour.g & 0xFF), (float)(colour.b & 0xFF), (float)(colour.a & 0xFF), (float)(quad.lightMaps[v] & 0xFFFF), (float)(quad.lightMaps[v] >>> 16 & 0xFFFF) };
                for (int j = 0; j < tex.length; ++j) {
                    final float[] array = XY[0];
                    final int n2 = j;
                    array[n2] += tex[j];
                    final float[] array2 = XY[1];
                    final int n3 = j;
                    array2[n3] += tex[j] * dx;
                    final float[] array3 = XY[2];
                    final int n4 = j;
                    array3[n4] += tex[j] * dy;
                }
            }
            final float v2 = sxx * syy - sxy * sxy;
            float determinant = n * v2 - (sxx * sy * sy + syy * sx * sx) + 2.0f * (sxy * sx * sy);
            if (Math.abs(determinant) <= 1.0E-4f) {
                return null;
            }
            determinant = 1.0f / determinant;
            final float cy_xy = (sxy * sy - syy * sx) * determinant;
            final float cx_xy = (sxy * sx - sxx * sy) * determinant;
            final float cx_y = (sx * sy - sxy * n) * determinant;
            final float[][] XXI = { { v2 * determinant, cy_xy, cx_xy }, { cy_xy, (syy * n - sy * sy) * determinant, cx_y }, { cx_xy, cx_y, (sxx * n - sx * sx) * determinant } };
            final float[][] beta = new float[3][8];
            for (int i = 0; i < 3; ++i) {
                for (int k = 0; k < 8; ++k) {
                    for (int l = 0; l < 3; ++l) {
                        final float[] array4 = beta[i];
                        final int n5 = k;
                        array4[n5] += XXI[i][l] * XY[l][k];
                    }
                }
            }
            return beta;
        }
    }
    
    public static class CoverTransformer
    {
        private ITransformer[] transformers;
        
        public CoverTransformer(final ITransformer... transformers) {
            this.transformers = transformers;
        }
        
        public ITransformer[] getTransformers() {
            return this.transformers;
        }
    }
    
    public static class TransformSquare implements ITransformer
    {
        float x0;
        float x1;
        float y0;
        float y1;
        
        public TransformSquare(final float x0, final float x1, final float y0, final float y1) {
            this.x0 = x0;
            this.x1 = x1;
            this.y0 = y0;
            this.y1 = y1;
        }
        
        @Override
        public boolean shouldTransform(final float dx, final float dy) {
            return dx < this.x0 || dx > this.x1 || dy < this.y0 || dy > this.y1;
        }
        
        @Override
        public float transformX(final float dx, final float dy) {
            return MathHelper.clamp(dx, this.x0, this.x1);
        }
        
        @Override
        public float transformY(final float dx, final float dy) {
            return MathHelper.clamp(dy, this.y0, this.y1);
        }
        
        @Override
        public String toString() {
            return "TransformSquare{x0=" + this.x0 + ", x1=" + this.x1 + ", y0=" + this.y0 + ", y1=" + this.y1 + '}';
        }
    }
    
    public static class TriTransformer implements ITransformer
    {
        float m;
        float k;
        boolean flipX;
        boolean flipY;
        
        @Override
        public String toString() {
            return "TriTransformer{m=" + this.m + ", k=" + this.k + ", flipX=" + this.flipX + ", flipY=" + this.flipY + '}';
        }
        
        public TriTransformer(final float m, final float k, final boolean flipX, final boolean flipY) {
            this.m = m;
            this.k = k;
            this.flipX = flipX;
            this.flipY = flipY;
        }
        
        @Override
        public boolean shouldTransform(float dx, float dy) {
            if (this.flipX) {
                dx = 1.0f - dx;
            }
            if (this.flipY) {
                dy = 1.0f - dy;
            }
            return dx < this.m || dy < this.m || dx + dy > this.k;
        }
        
        @Override
        public float transformX(float dx, float dy) {
            if (this.flipX) {
                dx = 1.0f - dx;
            }
            if (dx < this.m) {
                return this.flipX ? (1.0f - this.m) : this.m;
            }
            if (this.flipY) {
                dy = 1.0f - dy;
            }
            if (dy < this.m) {
                final float d = MathHelper.clamp(dx, this.m, this.k - this.m);
                return this.flipX ? (1.0f - d) : d;
            }
            final float d = this.k * dx / (dx + dy);
            return this.flipX ? (1.0f - d) : d;
        }
        
        @Override
        public float transformY(float dx, float dy) {
            if (this.flipY) {
                dy = 1.0f - dy;
            }
            if (dy < this.m) {
                return this.flipY ? (1.0f - this.m) : this.m;
            }
            if (this.flipX) {
                dx = 1.0f - dx;
            }
            if (dx < this.m) {
                final float d = MathHelper.clamp(dy, this.m, this.k - this.m);
                return this.flipY ? (1.0f - d) : d;
            }
            final float d = this.k * dy / (dy + dx);
            return this.flipY ? (1.0f - d) : d;
        }
    }
    
    public interface ITransformer
    {
        boolean shouldTransform(final float p0, final float p1);
        
        float transformX(final float p0, final float p1);
        
        float transformY(final float p0, final float p1);
    }
}
