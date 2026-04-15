// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import codechicken.lib.vec.ITransformation;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import codechicken.lib.vec.uv.UV;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.util.VectorUtils;
import codechicken.lib.vec.uv.UVTransformation;
import codechicken.lib.vec.Transformation;
import net.minecraft.client.renderer.vertex.VertexFormat;
import codechicken.lib.colour.ColourRGBA;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import codechicken.lib.render.consumer.UnpackingVertexConsumer;
import codechicken.lib.util.ArrayUtils;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import codechicken.lib.colour.Colour;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Vertex5;
import net.minecraftforge.client.model.pipeline.IVertexProducer;
import codechicken.lib.util.Copyable;

public class CCQuad implements Copyable<CCQuad>, IVertexProducer
{
    public Vertex5[] vertices;
    public Vector3[] normals;
    public Colour[] colours;
    public Integer[] lightMaps;
    public EnumFacing face;
    public int tintIndex;
    public boolean applyDifuseLighting;
    public TextureAtlasSprite sprite;
    
    public CCQuad() {
        this.vertices = new Vertex5[4];
        this.normals = new Vector3[4];
        this.colours = new Colour[4];
        this.lightMaps = new Integer[4];
        this.face = null;
        this.tintIndex = -1;
        this.applyDifuseLighting = true;
    }
    
    public CCQuad(final Vertex5... vertices) {
        this.vertices = new Vertex5[4];
        this.normals = new Vector3[4];
        this.colours = new Colour[4];
        this.lightMaps = new Integer[4];
        this.face = null;
        this.tintIndex = -1;
        this.applyDifuseLighting = true;
        if (vertices.length > 4) {
            throw new IllegalArgumentException("CCQuad is a... Quad.. only 3 or 4 vertices allowed!");
        }
        for (int i = 0; i < 4; ++i) {
            this.vertices[i] = vertices[i].copy();
        }
    }
    
    public CCQuad(final BakedQuad quad) {
        this();
        final VertexFormat format = quad.getFormat();
        this.face = quad.func_178210_d();
        this.tintIndex = quad.func_178211_c();
        this.sprite = quad.func_187508_a();
        this.applyDifuseLighting = quad.shouldApplyDiffuseLighting();
        ArrayUtils.fillArray(this.vertices, new Vertex5());
        final UnpackingVertexConsumer consumer = new UnpackingVertexConsumer(quad.getFormat());
        quad.pipe((IVertexConsumer)consumer);
        final float[][][] unpackedData = consumer.getUnpackedData();
        for (int v = 0; v < 4; ++v) {
            for (int e = 0; e < format.func_177345_h(); ++e) {
                final float[] data = unpackedData[v][e];
                switch (format.func_177348_c(e).func_177375_c()) {
                    case POSITION: {
                        this.vertices[v].vec.set(data);
                        break;
                    }
                    case NORMAL: {
                        this.normals[v] = new Vector3(data);
                        break;
                    }
                    case COLOR: {
                        this.colours[v] = new ColourRGBA(data[0], data[1], data[2], data[3]);
                        break;
                    }
                    case UV: {
                        if (format.func_177348_c(e).func_177369_e() == 0) {
                            this.vertices[v].uv.set(data[0], data[1]);
                            break;
                        }
                        this.lightMaps[v] = ((int)(data[1] * 65535.0f / 2.0f) << 16 | (int)(data[0] * 65535.0f / 2.0f));
                        break;
                    }
                }
            }
        }
        if (!format.func_177346_d()) {
            ArrayUtils.fillArray(this.colours, new ColourRGBA(-1));
        }
        if (!format.func_177347_a(1)) {
            ArrayUtils.fillArray(this.lightMaps, 0);
        }
        if (!format.func_177350_b()) {
            this.computeNormals();
        }
    }
    
    public CCQuad(final CCQuad quad) {
        this();
        for (int i = 0; i < this.vertices.length; ++i) {
            this.vertices[i] = quad.vertices[i].copy();
        }
        for (int i = 0; i < this.vertices.length; ++i) {
            this.normals[i] = quad.normals[i].copy();
        }
        for (int i = 0; i < this.vertices.length; ++i) {
            this.colours[i] = quad.colours[i].copy();
        }
        System.arraycopy(quad.lightMaps, 0, this.lightMaps, 0, this.vertices.length);
        this.face = quad.face;
        this.tintIndex = quad.tintIndex;
        this.applyDifuseLighting = quad.applyDifuseLighting;
        this.sprite = quad.sprite;
    }
    
    public void apply(final Transformation... transforms) {
        for (final Transformation t : transforms) {
            this.apply(t);
        }
    }
    
    public void apply(final UVTransformation... transforms) {
        for (final UVTransformation t : transforms) {
            this.apply(t);
        }
    }
    
    public void apply(final Transformation t) {
        this.quadulate();
        if (ArrayUtils.countNoNull(this.normals) != 4) {
            this.computeNormals();
        }
        for (int i = 0; i < 4; ++i) {
            final Vertex5 vert = this.vertices[i];
            final Vector3 normal = this.normals[i];
            ((ITransformation<Vector3, Transformation>)t).apply(vert.vec);
            t.applyN(normal);
        }
    }
    
    public void apply(final UVTransformation t) {
        this.quadulate();
        for (int i = 0; i < 4; ++i) {
            final Vertex5 vert = this.vertices[i];
            ((ITransformation<UV, Transformation>)t).apply(vert.uv);
        }
    }
    
    public boolean isQuads() {
        final int counter = ArrayUtils.countNoNull(this.vertices);
        return counter == 4;
    }
    
    public boolean hasTint() {
        return this.tintIndex != -1;
    }
    
    public void quadulate() {
        final int verticesCount = ArrayUtils.countNoNull(this.vertices);
        final int normalCount = ArrayUtils.countNoNull(this.normals);
        final int colourCount = ArrayUtils.countNoNull(this.colours);
        final int lightMapCount = ArrayUtils.countNoNull(this.lightMaps);
        if (verticesCount == 3) {
            this.vertices[3] = this.vertices[2].copy();
        }
        if (normalCount == 3) {
            this.normals[3] = this.normals[2].copy();
        }
        if (colourCount == 3) {
            this.colours[3] = this.colours[2].copy();
        }
        if (lightMapCount == 3) {
            this.lightMaps[3] = this.lightMaps[2];
        }
    }
    
    public void computeNormals() {
        if (ArrayUtils.countNoNull(this.normals) != 4) {
            this.quadulate();
            final Vector3 normal = VectorUtils.calculateNormal(this.vertices[0].vec, this.vertices[1].vec, this.vertices[3].vec);
            for (int i = 0; i < 4; ++i) {
                this.normals[i] = normal.copy();
            }
        }
    }
    
    public EnumFacing getQuadFace() {
        if (this.face == null) {
            if (ArrayUtils.countNoNull(this.normals) != 4) {
                this.computeNormals();
            }
            this.face = VectorUtils.calcNormalSide(this.normals[0]);
        }
        return this.face;
    }
    
    public BakedQuad bake() {
        return this.bake(DefaultVertexFormats.field_176600_a);
    }
    
    public BakedQuad bake(final VertexFormat format) {
        this.quadulate();
        this.computeNormals();
        final UnpackedBakedQuad.Builder quadBuilder = new UnpackedBakedQuad.Builder(format);
        this.pipe((IVertexConsumer)quadBuilder);
        return (BakedQuad)quadBuilder.build();
    }
    
    public void pipe(final IVertexConsumer consumer) {
        this.quadulate();
        this.computeNormals();
        consumer.setApplyDiffuseLighting(this.applyDifuseLighting);
        consumer.setTexture(this.sprite);
        consumer.setQuadOrientation(this.getQuadFace());
        consumer.setQuadTint(this.tintIndex);
        for (int v = 0; v < 4; ++v) {
            for (int e = 0; e < consumer.getVertexFormat().func_177345_h(); ++e) {
                final VertexFormatElement element = consumer.getVertexFormat().func_177348_c(e);
                switch (element.func_177375_c()) {
                    case POSITION: {
                        final Vector3 pos = this.vertices[v].vec;
                        consumer.put(e, new float[] { (float)pos.x, (float)pos.y, (float)pos.z, 1.0f });
                        break;
                    }
                    case NORMAL: {
                        final Vector3 normal = this.normals[v];
                        consumer.put(e, new float[] { (float)normal.x, (float)normal.y, (float)normal.z, 0.0f });
                        break;
                    }
                    case COLOR: {
                        final Colour colour = this.colours[v];
                        consumer.put(e, new float[] { (colour.r & 0xFF) / 255.0f, (colour.g & 0xFF) / 255.0f, (colour.b & 0xFF) / 255.0f, (colour.a & 0xFF) / 255.0f });
                        break;
                    }
                    case UV: {
                        if (element.func_177369_e() == 0) {
                            final UV uv = this.vertices[v].uv;
                            consumer.put(e, new float[] { (float)uv.u, (float)uv.v, 0.0f, 1.0f });
                            break;
                        }
                        final int brightness = this.lightMaps[v];
                        consumer.put(e, new float[] { (brightness & 0xFFFF) / 65535 * 2.0f, (brightness >> 16 & 0xFFFF) / 65535 * 2.0f, 0.0f, 1.0f });
                        break;
                    }
                    default: {
                        consumer.put(e, new float[0]);
                        break;
                    }
                }
            }
        }
    }
    
    public static List<CCQuad> fromArray(final List<BakedQuad> bakedQuads) {
        final List<CCQuad> quads = new LinkedList<CCQuad>();
        for (final BakedQuad quad : bakedQuads) {
            quads.add(new CCQuad(quad));
        }
        return quads;
    }
    
    @Override
    public CCQuad copy() {
        return new CCQuad(this);
    }
}
