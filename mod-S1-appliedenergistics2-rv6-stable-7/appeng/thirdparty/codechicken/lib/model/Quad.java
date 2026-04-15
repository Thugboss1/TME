// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model;

import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraft.client.renderer.block.model.BakedQuad;
import javax.vecmath.Tuple3f;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.AxisAlignedBB;
import appeng.thirdparty.codechicken.lib.math.InterpHelper;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import javax.vecmath.Vector3f;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.pipeline.IVertexProducer;

public class Quad implements IVertexProducer, ISmartVertexConsumer
{
    public CachedFormat format;
    public int tintIndex;
    public EnumFacing orientation;
    public boolean diffuseLighting;
    public TextureAtlasSprite sprite;
    public Vertex[] vertices;
    public boolean full;
    private int vertexIndex;
    private Vector3f v1;
    private Vector3f v2;
    private Vector3f t;
    private Vector3f normal;
    
    public Quad() {
        this.tintIndex = -1;
        this.diffuseLighting = true;
        this.vertices = new Vertex[4];
        this.vertexIndex = 0;
        this.v1 = new Vector3f();
        this.v2 = new Vector3f();
        this.t = new Vector3f();
        this.normal = new Vector3f();
    }
    
    public Quad(final CachedFormat format) {
        this.tintIndex = -1;
        this.diffuseLighting = true;
        this.vertices = new Vertex[4];
        this.vertexIndex = 0;
        this.v1 = new Vector3f();
        this.v2 = new Vector3f();
        this.t = new Vector3f();
        this.normal = new Vector3f();
        this.format = format;
    }
    
    public VertexFormat getVertexFormat() {
        return this.format.format;
    }
    
    public void setQuadTint(final int tint) {
        this.tintIndex = tint;
    }
    
    public void setQuadOrientation(final EnumFacing orientation) {
        this.orientation = orientation;
    }
    
    public void setApplyDiffuseLighting(final boolean diffuse) {
        this.diffuseLighting = diffuse;
    }
    
    public void setTexture(final TextureAtlasSprite texture) {
        this.sprite = texture;
    }
    
    public void put(final int element, final float... data) {
        if (this.full) {
            throw new RuntimeException("Unable to add data when full.");
        }
        Vertex v = this.vertices[this.vertexIndex];
        if (v == null) {
            v = new Vertex(this.format);
            this.vertices[this.vertexIndex] = v;
        }
        System.arraycopy(data, 0, v.raw[element], 0, data.length);
        if (element == this.format.elementCount - 1) {
            ++this.vertexIndex;
            if (this.vertexIndex == 4) {
                this.vertexIndex = 0;
                this.full = true;
                if (this.orientation == null) {
                    this.calculateOrientation(false);
                }
            }
        }
    }
    
    public void put(final Quad quad) {
        this.copyFrom(quad);
    }
    
    public void pipe(final IVertexConsumer consumer) {
        if (consumer instanceof ISmartVertexConsumer) {
            ((ISmartVertexConsumer)consumer).put(this);
        }
        else {
            consumer.setQuadTint(this.tintIndex);
            consumer.setQuadOrientation(this.orientation);
            consumer.setApplyDiffuseLighting(this.diffuseLighting);
            consumer.setTexture(this.sprite);
            for (final Vertex v : this.vertices) {
                for (int e = 0; e < this.format.elementCount; ++e) {
                    consumer.put(e, v.raw[e]);
                }
            }
        }
    }
    
    public InterpHelper resetInterp(final InterpHelper helper, final int s) {
        helper.reset(this.vertices[0].dx(s), this.vertices[0].dy(s), this.vertices[1].dx(s), this.vertices[1].dy(s), this.vertices[2].dx(s), this.vertices[2].dy(s), this.vertices[3].dx(s), this.vertices[3].dy(s));
        return helper;
    }
    
    public void clamp(final AxisAlignedBB bb) {
        for (final Vertex vertex : this.vertices) {
            final float[] vec = vertex.vec;
            vec[0] = (float)MathHelper.func_151237_a((double)vec[0], bb.field_72340_a, bb.field_72336_d);
            vec[1] = (float)MathHelper.func_151237_a((double)vec[1], bb.field_72338_b, bb.field_72337_e);
            vec[2] = (float)MathHelper.func_151237_a((double)vec[2], bb.field_72339_c, bb.field_72334_f);
        }
        this.calculateOrientation(true);
    }
    
    public void calculateOrientation(final boolean setNormal) {
        this.v1.set(this.vertices[3].vec);
        this.t.set(this.vertices[1].vec);
        this.v1.sub((Tuple3f)this.t);
        this.v2.set(this.vertices[2].vec);
        this.t.set(this.vertices[0].vec);
        this.v2.sub((Tuple3f)this.t);
        this.normal.cross(this.v2, this.v1);
        this.normal.normalize();
        if (this.format.hasNormal && setNormal) {
            for (final Vertex vertex : this.vertices) {
                vertex.normal[0] = this.normal.x;
                vertex.normal[1] = this.normal.y;
                vertex.normal[2] = this.normal.z;
                vertex.normal[3] = 0.0f;
            }
        }
        this.orientation = EnumFacing.func_176737_a(this.normal.x, this.normal.y, this.normal.z);
    }
    
    public Quad copy() {
        if (!this.full) {
            throw new RuntimeException("Only copying full quads is supported.");
        }
        final Quad quad = new Quad(this.format);
        quad.tintIndex = this.tintIndex;
        quad.orientation = this.orientation;
        quad.diffuseLighting = this.diffuseLighting;
        quad.sprite = this.sprite;
        quad.full = true;
        for (int i = 0; i < 4; ++i) {
            quad.vertices[i] = this.vertices[i].copy();
        }
        return quad;
    }
    
    public Quad copyFrom(final Quad quad) {
        this.tintIndex = quad.tintIndex;
        this.orientation = quad.orientation;
        this.diffuseLighting = quad.diffuseLighting;
        this.sprite = quad.sprite;
        this.full = quad.full;
        for (int v = 0; v < 4; ++v) {
            for (int e = 0; e < this.format.elementCount; ++e) {
                System.arraycopy(quad.vertices[v].raw[e], 0, this.vertices[v].raw[e], 0, 4);
            }
        }
        return this;
    }
    
    public void reset(final CachedFormat format) {
        this.format = format;
        this.tintIndex = -1;
        this.orientation = null;
        this.diffuseLighting = true;
        this.sprite = null;
        for (int i = 0; i < this.vertices.length; ++i) {
            Vertex v = this.vertices[i];
            if (v == null) {
                v = (this.vertices[i] = new Vertex(format));
            }
            v.reset(format);
        }
        this.vertexIndex = 0;
        this.full = false;
    }
    
    public BakedQuad bake() {
        final int[] packedData = new int[this.format.format.func_177338_f()];
        for (int v = 0; v < 4; ++v) {
            for (int e = 0; e < this.format.elementCount; ++e) {
                LightUtil.pack(this.vertices[v].raw[e], packedData, this.format.format, v, e);
            }
        }
        return new BakedQuad(packedData, this.tintIndex, this.orientation, this.sprite, this.diffuseLighting, this.format.format);
    }
    
    public UnpackedBakedQuad bakeUnpacked() {
        final UnpackedBakedQuad.Builder quad = new UnpackedBakedQuad.Builder(this.format.format);
        this.pipe((IVertexConsumer)quad);
        return quad.build();
    }
    
    public static class Vertex
    {
        public CachedFormat format;
        public float[][] raw;
        public float[] vec;
        public float[] normal;
        public float[] color;
        public float[] uv;
        public float[] lightmap;
        
        public Vertex(final CachedFormat format) {
            this.format = format;
            this.raw = new float[format.elementCount][4];
            this.preProcess();
        }
        
        public Vertex(final Vertex other) {
            this.format = other.format;
            this.raw = other.raw.clone();
            for (int v = 0; v < this.format.elementCount; ++v) {
                this.raw[v] = other.raw[v].clone();
            }
            this.preProcess();
        }
        
        public void preProcess() {
            if (this.format.hasPosition) {
                this.vec = this.raw[this.format.positionIndex];
            }
            if (this.format.hasNormal) {
                this.normal = this.raw[this.format.normalIndex];
            }
            if (this.format.hasColor) {
                this.color = this.raw[this.format.colorIndex];
            }
            if (this.format.hasUV) {
                this.uv = this.raw[this.format.uvIndex];
            }
            if (this.format.hasLightMap) {
                this.lightmap = this.raw[this.format.lightMapIndex];
            }
        }
        
        public float dx(final int s) {
            if (s <= 1) {
                return this.vec[0];
            }
            return this.vec[2];
        }
        
        public float dy(final int s) {
            if (s > 0) {
                return this.vec[1];
            }
            return this.vec[2];
        }
        
        public Vertex interpColorFrom(final InterpHelper interpHelper, final Vertex[] others) {
            for (int e = 0; e < 4; ++e) {
                final float p1 = others[0].color[e];
                final float p2 = others[1].color[e];
                final float p3 = others[2].color[e];
                final float p4 = others[3].color[e];
                if (p1 != p2 || p2 != p3 || p3 != p4) {
                    this.color[e] = interpHelper.interpolate(p1, p2, p3, p4);
                }
            }
            return this;
        }
        
        public Vertex interpUVFrom(final InterpHelper interpHelper, final Vertex[] others) {
            for (int e = 0; e < 2; ++e) {
                final float p1 = others[0].uv[e];
                final float p2 = others[1].uv[e];
                final float p3 = others[2].uv[e];
                final float p4 = others[3].uv[e];
                if (p1 != p2 || p2 != p3 || p3 != p4) {
                    this.uv[e] = interpHelper.interpolate(p1, p2, p3, p4);
                }
            }
            return this;
        }
        
        public Vertex interpLightMapFrom(final InterpHelper interpHelper, final Vertex[] others) {
            for (int e = 0; e < 2; ++e) {
                final float p1 = others[0].lightmap[e];
                final float p2 = others[1].lightmap[e];
                final float p3 = others[2].lightmap[e];
                final float p4 = others[3].lightmap[e];
                if (p1 != p2 || p2 != p3 || p3 != p4) {
                    this.lightmap[e] = interpHelper.interpolate(p1, p2, p3, p4);
                }
            }
            return this;
        }
        
        public Vertex copy() {
            return new Vertex(this);
        }
        
        public void reset(final CachedFormat format) {
            if (!this.format.equals(format) && format.elementCount > this.raw.length) {
                this.raw = new float[format.elementCount][4];
            }
            this.format = format;
            this.vec = null;
            this.normal = null;
            this.color = null;
            this.uv = null;
            this.lightmap = null;
            this.preProcess();
        }
    }
}
