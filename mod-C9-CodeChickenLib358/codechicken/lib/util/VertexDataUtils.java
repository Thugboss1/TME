// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import codechicken.lib.vec.ITransformation;
import java.util.LinkedList;
import java.util.Arrays;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Vertex5;
import codechicken.lib.vec.uv.UVTransformation;
import codechicken.lib.colour.Colour;
import net.minecraftforge.client.model.pipeline.LightUtil;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import java.util.Iterator;
import codechicken.lib.math.MathHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.vec.uv.UV;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class VertexDataUtils
{
    public static int getPositionElement(final VertexFormat format) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            if (format.func_177348_c(e).func_177374_g()) {
                return e;
            }
        }
        return -1;
    }
    
    public static int getNormalElement(final VertexFormat format) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            if (format.func_177348_c(e).func_177375_c() == VertexFormatElement.EnumUsage.NORMAL) {
                return e;
            }
        }
        return -1;
    }
    
    public static int getUVElement(final VertexFormat format) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            if (format.func_177348_c(e).func_177375_c() == VertexFormatElement.EnumUsage.UV && format.func_177348_c(e).func_177369_e() == 0) {
                return e;
            }
        }
        return -1;
    }
    
    public static int getElement(final VertexFormat format, final VertexFormatElement element) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            if (format.func_177348_c(e).equals((Object)element)) {
                return e;
            }
        }
        return -1;
    }
    
    public static TextureAtlasSprite getSpriteForUV(final TextureMap textureMap, final UV uv) {
        for (final TextureAtlasSprite sprite : textureMap.field_94252_e.values()) {
            if (MathHelper.between(sprite.func_94209_e(), uv.u, sprite.func_94212_f()) && MathHelper.between(sprite.func_94206_g(), uv.v, sprite.func_94210_h())) {
                return sprite;
            }
        }
        return textureMap.func_174944_f();
    }
    
    public static BakedQuad copyQuad(final UnpackedBakedQuad quad) {
        return new BakedQuad(quad.func_178209_a(), quad.func_178211_c(), quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat());
    }
    
    public static Map<EnumFacing, List<BakedQuad>> sortFaceData(final List<BakedQuad> quads) {
        final Map<EnumFacing, List<BakedQuad>> faceQuadMap = new HashMap<EnumFacing, List<BakedQuad>>();
        for (final BakedQuad quad : quads) {
            final List<BakedQuad> faceQuads = faceQuadMap.computeIfAbsent(quad.func_178210_d(), k -> new ArrayList());
            faceQuads.add(quad);
        }
        return faceQuadMap;
    }
    
    public static void fullyPackQuads(final int[] packedData, final float[][][] unpackedData, final VertexFormat format) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            for (int v = 0; v < 4; ++v) {
                LightUtil.pack(unpackedData[v][e], packedData, format, v, e);
            }
        }
    }
    
    public static void fullyUnPackQuads(final int[] packedData, final float[][][] unpackedData, final VertexFormat format) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            for (int v = 0; v < 4; ++v) {
                LightUtil.unpack(packedData, unpackedData[v][e], format, v, e);
            }
        }
    }
    
    public static float[][] unpackElements(final int[] packed, final VertexFormat format, final VertexFormatElement element) {
        final float[][] data = new float[4][4];
        final int e = getElement(format, element);
        for (int v = 0; v < 4; ++v) {
            LightUtil.unpack(packed, data[v], format, v, e);
        }
        return data;
    }
    
    public static BakedQuad buildQuad(final VertexFormat format, final TextureAtlasSprite sprite, final EnumFacing face, final Colour colour, final UVTransformation t, final Vertex5 v1, final Vertex5 v2, final Vertex5 v3, final Vertex5 v4) {
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(format);
        builder.setQuadTint(-1);
        builder.setQuadOrientation(face);
        builder.setTexture(sprite);
        ((ITransformation<UV, Transformation>)t).apply(v1.uv);
        ((ITransformation<UV, Transformation>)t).apply(v2.uv);
        ((ITransformation<UV, Transformation>)t).apply(v3.uv);
        ((ITransformation<UV, Transformation>)t).apply(v4.uv);
        putVertex(builder, format, face, v1, colour);
        putVertex(builder, format, face, v2, colour);
        putVertex(builder, format, face, v3, colour);
        putVertex(builder, format, face, v4, colour);
        return copyQuad(builder.build());
    }
    
    private static void putVertex(final UnpackedBakedQuad.Builder builder, final VertexFormat format, final EnumFacing face, final Vertex5 vert, final Colour colour) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            final VertexFormatElement element = format.func_177348_c(e);
            switch (element.func_177375_c()) {
                case POSITION: {
                    final Vector3 vec = vert.vec;
                    builder.put(e, new float[] { (float)vec.x, (float)vec.y, (float)vec.z, 1.0f });
                    break;
                }
                case NORMAL: {
                    builder.put(e, new float[] { (float)face.func_82601_c(), (float)face.func_96559_d(), (float)face.func_82599_e(), 0.0f });
                    break;
                }
                case COLOR: {
                    builder.put(e, new float[] { (colour.r & 0xFF) / 255.0f, (colour.g & 0xFF) / 255.0f, (colour.b & 0xFF) / 255.0f, (colour.a & 0xFF) / 255.0f });
                    break;
                }
                case UV: {
                    final UV uv = vert.uv;
                    builder.put(e, new float[] { (float)uv.u, (float)uv.v, 0.0f, 1.0f });
                    break;
                }
                default: {
                    builder.put(e, new float[0]);
                    break;
                }
            }
        }
    }
    
    public static List<BakedQuad> shadeQuadFaces(final BakedQuad... quads) {
        return shadeQuadFaces(Arrays.asList(quads));
    }
    
    public static List<BakedQuad> shadeQuadFaces(final List<BakedQuad> quads) {
        final LinkedList<BakedQuad> shadedQuads = new LinkedList<BakedQuad>();
        for (final BakedQuad quad : quads) {
            final int[] rawData = quad.func_178209_a();
            for (int v = 0; v < 4; ++v) {
                for (int e = 0; e < quad.getFormat().func_177345_h(); ++e) {
                    final VertexFormatElement element = quad.getFormat().func_177348_c(e);
                    if (element.func_177375_c() == VertexFormatElement.EnumUsage.COLOR) {
                        float[] data = new float[4];
                        LightUtil.unpack(rawData, data, quad.getFormat(), v, e);
                        data = diffuseFaceLight(quad.func_178210_d(), data);
                        LightUtil.pack(data, rawData, quad.getFormat(), v, e);
                    }
                }
            }
            shadedQuads.add(new BakedQuad(rawData, quad.func_178211_c(), quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat()));
        }
        return shadedQuads;
    }
    
    private static float[] diffuseFaceLight(final EnumFacing face, final float[] colour) {
        double diffuse = 0.0;
        switch (face) {
            case DOWN: {
                diffuse = 0.5;
                break;
            }
            case NORTH:
            case SOUTH: {
                diffuse = 0.8;
                break;
            }
            case WEST:
            case EAST: {
                diffuse = 0.6;
                break;
            }
            default: {
                diffuse = 1.0;
                break;
            }
        }
        final int n = 0;
        colour[n] *= (float)diffuse;
        final int n2 = 1;
        colour[n2] *= (float)diffuse;
        final int n3 = 2;
        colour[n3] *= (float)diffuse;
        return colour;
    }
}
