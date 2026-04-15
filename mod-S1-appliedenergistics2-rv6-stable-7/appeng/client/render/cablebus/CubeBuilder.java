// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import com.google.common.base.Preconditions;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.util.Iterator;
import appeng.client.render.VertexFormats;
import java.util.ArrayList;
import javax.vecmath.Vector4f;
import java.util.EnumSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class CubeBuilder
{
    private VertexFormat format;
    private final List<BakedQuad> output;
    private final EnumMap<EnumFacing, TextureAtlasSprite> textures;
    private EnumSet<EnumFacing> drawFaces;
    private final EnumMap<EnumFacing, Vector4f> customUv;
    private byte[] uvRotations;
    private int color;
    private boolean useStandardUV;
    private boolean renderFullBright;
    
    public CubeBuilder(final VertexFormat format, final List<BakedQuad> output) {
        this.textures = new EnumMap<EnumFacing, TextureAtlasSprite>(EnumFacing.class);
        this.drawFaces = EnumSet.allOf(EnumFacing.class);
        this.customUv = new EnumMap<EnumFacing, Vector4f>(EnumFacing.class);
        this.uvRotations = new byte[EnumFacing.values().length];
        this.color = -1;
        this.useStandardUV = false;
        this.output = output;
        this.format = format;
    }
    
    public CubeBuilder(final VertexFormat format) {
        this(format, new ArrayList<BakedQuad>(6));
    }
    
    public void addCube(float x1, float y1, float z1, float x2, float y2, float z2) {
        x1 /= 16.0f;
        y1 /= 16.0f;
        z1 /= 16.0f;
        x2 /= 16.0f;
        y2 /= 16.0f;
        z2 /= 16.0f;
        VertexFormat savedFormat = null;
        if (this.renderFullBright) {
            savedFormat = this.format;
            this.format = VertexFormats.getFormatWithLightMap(this.format);
        }
        for (final EnumFacing face : this.drawFaces) {
            this.putFace(face, x1, y1, z1, x2, y2, z2);
        }
        if (savedFormat != null) {
            this.format = savedFormat;
        }
    }
    
    public void addQuad(final EnumFacing face, final float x1, final float y1, final float z1, final float x2, final float y2, final float z2) {
        VertexFormat savedFormat = null;
        if (this.renderFullBright) {
            savedFormat = this.format;
            this.format = new VertexFormat(savedFormat);
            if (!this.format.func_177343_g().contains(DefaultVertexFormats.field_181716_p)) {
                this.format.func_181721_a(DefaultVertexFormats.field_181716_p);
            }
        }
        this.putFace(face, x1, y1, z1, x2, y2, z2);
        if (savedFormat != null) {
            this.format = savedFormat;
        }
    }
    
    private void putFace(final EnumFacing face, final float x1, final float y1, final float z1, final float x2, final float y2, final float z2) {
        final TextureAtlasSprite texture = this.textures.get(face);
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(this.format);
        builder.setTexture(texture);
        builder.setQuadOrientation(face);
        builder.setQuadTint(-1);
        builder.setApplyDiffuseLighting(true);
        UvVector uv = new UvVector();
        final Vector4f customUv = this.customUv.get(face);
        if (customUv != null) {
            uv.u1 = texture.func_94214_a((double)customUv.x);
            uv.v1 = texture.func_94207_b((double)customUv.y);
            uv.u2 = texture.func_94214_a((double)customUv.z);
            uv.v2 = texture.func_94207_b((double)customUv.w);
        }
        else if (this.useStandardUV) {
            uv = this.getStandardUv(face, texture, x1, y1, z1, x2, y2, z2);
        }
        else {
            uv = this.getDefaultUv(face, texture, x1, y1, z1, x2, y2, z2);
        }
        switch (face) {
            case DOWN: {
                this.putVertexTR(builder, face, x2, y1, z1, uv);
                this.putVertexBR(builder, face, x2, y1, z2, uv);
                this.putVertexBL(builder, face, x1, y1, z2, uv);
                this.putVertexTL(builder, face, x1, y1, z1, uv);
                break;
            }
            case UP: {
                this.putVertexTL(builder, face, x1, y2, z1, uv);
                this.putVertexBL(builder, face, x1, y2, z2, uv);
                this.putVertexBR(builder, face, x2, y2, z2, uv);
                this.putVertexTR(builder, face, x2, y2, z1, uv);
                break;
            }
            case NORTH: {
                this.putVertexBR(builder, face, x2, y2, z1, uv);
                this.putVertexTR(builder, face, x2, y1, z1, uv);
                this.putVertexTL(builder, face, x1, y1, z1, uv);
                this.putVertexBL(builder, face, x1, y2, z1, uv);
                break;
            }
            case SOUTH: {
                this.putVertexBL(builder, face, x1, y2, z2, uv);
                this.putVertexTL(builder, face, x1, y1, z2, uv);
                this.putVertexTR(builder, face, x2, y1, z2, uv);
                this.putVertexBR(builder, face, x2, y2, z2, uv);
                break;
            }
            case WEST: {
                this.putVertexTL(builder, face, x1, y1, z1, uv);
                this.putVertexTR(builder, face, x1, y1, z2, uv);
                this.putVertexBR(builder, face, x1, y2, z2, uv);
                this.putVertexBL(builder, face, x1, y2, z1, uv);
                break;
            }
            case EAST: {
                this.putVertexBR(builder, face, x2, y2, z1, uv);
                this.putVertexBL(builder, face, x2, y2, z2, uv);
                this.putVertexTL(builder, face, x2, y1, z2, uv);
                this.putVertexTR(builder, face, x2, y1, z1, uv);
                break;
            }
        }
        this.output.add((BakedQuad)builder.build());
    }
    
    private UvVector getDefaultUv(final EnumFacing face, final TextureAtlasSprite texture, final float x1, final float y1, final float z1, final float x2, final float y2, final float z2) {
        final UvVector uv = new UvVector();
        switch (face) {
            case DOWN: {
                uv.u1 = texture.func_94214_a((double)(x1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(z1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(x2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(z2 * 16.0f));
                break;
            }
            case UP: {
                uv.u1 = texture.func_94214_a((double)(x1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(z1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(x2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(z2 * 16.0f));
                break;
            }
            case NORTH: {
                uv.u1 = texture.func_94214_a((double)(x1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - y1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(x2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - y2 * 16.0f));
                break;
            }
            case SOUTH: {
                uv.u1 = texture.func_94214_a((double)(x1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - y1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(x2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - y2 * 16.0f));
                break;
            }
            case WEST: {
                uv.u1 = texture.func_94214_a((double)(z1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - y1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(z2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - y2 * 16.0f));
                break;
            }
            case EAST: {
                uv.u1 = texture.func_94214_a((double)(z2 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - y1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(z1 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - y2 * 16.0f));
                break;
            }
        }
        return uv;
    }
    
    private UvVector getStandardUv(final EnumFacing face, final TextureAtlasSprite texture, final float x1, final float y1, final float z1, final float x2, final float y2, final float z2) {
        final UvVector uv = new UvVector();
        switch (face) {
            case DOWN: {
                uv.u1 = texture.func_94214_a((double)(x1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - z1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(x2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - z2 * 16.0f));
                break;
            }
            case UP: {
                uv.u1 = texture.func_94214_a((double)(x1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(z1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(x2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(z2 * 16.0f));
                break;
            }
            case NORTH: {
                uv.u1 = texture.func_94214_a((double)(16.0f - x1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - y1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(16.0f - x2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - y2 * 16.0f));
                break;
            }
            case SOUTH: {
                uv.u1 = texture.func_94214_a((double)(x1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - y1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(x2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - y2 * 16.0f));
                break;
            }
            case WEST: {
                uv.u1 = texture.func_94214_a((double)(z1 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - y1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(z2 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - y2 * 16.0f));
                break;
            }
            case EAST: {
                uv.u1 = texture.func_94214_a((double)(16.0f - z2 * 16.0f));
                uv.v1 = texture.func_94207_b((double)(16.0f - y1 * 16.0f));
                uv.u2 = texture.func_94214_a((double)(16.0f - z1 * 16.0f));
                uv.v2 = texture.func_94207_b((double)(16.0f - y2 * 16.0f));
                break;
            }
        }
        return uv;
    }
    
    private void putVertexTL(final UnpackedBakedQuad.Builder builder, final EnumFacing face, final float x, final float y, final float z, final UvVector uv) {
        float u = 0.0f;
        float v = 0.0f;
        switch (this.uvRotations[face.ordinal()]) {
            default: {
                u = uv.u1;
                v = uv.v1;
                break;
            }
            case 1: {
                u = uv.u1;
                v = uv.v2;
                break;
            }
            case 2: {
                u = uv.u2;
                v = uv.v2;
                break;
            }
            case 3: {
                u = uv.u2;
                v = uv.v1;
                break;
            }
        }
        this.putVertex(builder, face, x, y, z, u, v);
    }
    
    private void putVertexTR(final UnpackedBakedQuad.Builder builder, final EnumFacing face, final float x, final float y, final float z, final UvVector uv) {
        float u = 0.0f;
        float v = 0.0f;
        switch (this.uvRotations[face.ordinal()]) {
            default: {
                u = uv.u2;
                v = uv.v1;
                break;
            }
            case 1: {
                u = uv.u1;
                v = uv.v1;
                break;
            }
            case 2: {
                u = uv.u1;
                v = uv.v2;
                break;
            }
            case 3: {
                u = uv.u2;
                v = uv.v2;
                break;
            }
        }
        this.putVertex(builder, face, x, y, z, u, v);
    }
    
    private void putVertexBR(final UnpackedBakedQuad.Builder builder, final EnumFacing face, final float x, final float y, final float z, final UvVector uv) {
        float u = 0.0f;
        float v = 0.0f;
        switch (this.uvRotations[face.ordinal()]) {
            default: {
                u = uv.u2;
                v = uv.v2;
                break;
            }
            case 1: {
                u = uv.u2;
                v = uv.v1;
                break;
            }
            case 2: {
                u = uv.u1;
                v = uv.v1;
                break;
            }
            case 3: {
                u = uv.u1;
                v = uv.v2;
                break;
            }
        }
        this.putVertex(builder, face, x, y, z, u, v);
    }
    
    private void putVertexBL(final UnpackedBakedQuad.Builder builder, final EnumFacing face, final float x, final float y, final float z, final UvVector uv) {
        float u = 0.0f;
        float v = 0.0f;
        switch (this.uvRotations[face.ordinal()]) {
            default: {
                u = uv.u1;
                v = uv.v2;
                break;
            }
            case 1: {
                u = uv.u2;
                v = uv.v2;
                break;
            }
            case 2: {
                u = uv.u2;
                v = uv.v1;
                break;
            }
            case 3: {
                u = uv.u1;
                v = uv.v1;
                break;
            }
        }
        this.putVertex(builder, face, x, y, z, u, v);
    }
    
    private void putVertex(final UnpackedBakedQuad.Builder builder, final EnumFacing face, final float x, final float y, final float z, final float u, final float v) {
        final VertexFormat format = builder.getVertexFormat();
        for (int i = 0; i < format.func_177345_h(); ++i) {
            final VertexFormatElement e = format.func_177348_c(i);
            switch (e.func_177375_c()) {
                case POSITION: {
                    builder.put(i, new float[] { x, y, z });
                    break;
                }
                case NORMAL: {
                    builder.put(i, new float[] { (float)face.func_82601_c(), (float)face.func_96559_d(), (float)face.func_82599_e() });
                    break;
                }
                case COLOR: {
                    final float r = (this.color >> 16 & 0xFF) / 255.0f;
                    final float g = (this.color >> 8 & 0xFF) / 255.0f;
                    final float b = (this.color & 0xFF) / 255.0f;
                    final float a = (this.color >> 24 & 0xFF) / 255.0f;
                    builder.put(i, new float[] { r, g, b, a });
                    break;
                }
                case UV: {
                    if (e.func_177369_e() == 0) {
                        builder.put(i, new float[] { u, v });
                        break;
                    }
                    final float lightMapU = 0.0073243305f;
                    final float lightMapV = 0.0073243305f;
                    builder.put(i, new float[] { 0.0073243305f, 0.0073243305f });
                    break;
                }
                default: {
                    builder.put(i, new float[0]);
                    break;
                }
            }
        }
    }
    
    public void setTexture(final TextureAtlasSprite texture) {
        for (final EnumFacing face : EnumFacing.values()) {
            this.textures.put(face, texture);
        }
    }
    
    public void setTextures(final TextureAtlasSprite up, final TextureAtlasSprite down, final TextureAtlasSprite north, final TextureAtlasSprite south, final TextureAtlasSprite east, final TextureAtlasSprite west) {
        this.textures.put(EnumFacing.UP, up);
        this.textures.put(EnumFacing.DOWN, down);
        this.textures.put(EnumFacing.NORTH, north);
        this.textures.put(EnumFacing.SOUTH, south);
        this.textures.put(EnumFacing.EAST, east);
        this.textures.put(EnumFacing.WEST, west);
    }
    
    public void setTexture(final EnumFacing facing, final TextureAtlasSprite sprite) {
        this.textures.put(facing, sprite);
    }
    
    public void setDrawFaces(final EnumSet<EnumFacing> drawFaces) {
        this.drawFaces = drawFaces;
    }
    
    public void setColor(final int color) {
        this.color = color;
    }
    
    public void setColorRGB(final int color) {
        this.setColor(color | 0xFF000000);
    }
    
    public void setColorRGB(final float r, final float g, final float b) {
        this.setColorRGB((int)(r * 255.0f) << 16 | (int)(g * 255.0f) << 8 | (int)(b * 255.0f));
    }
    
    public void setRenderFullBright(final boolean renderFullBright) {
        this.renderFullBright = renderFullBright;
    }
    
    public void setCustomUv(final EnumFacing facing, final float u1, final float v1, final float u2, final float v2) {
        this.customUv.put(facing, new Vector4f(u1, v1, u2, v2));
    }
    
    public void setUvRotation(final EnumFacing facing, int rotation) {
        if (rotation == 2) {
            rotation = 3;
        }
        else if (rotation == 3) {
            rotation = 2;
        }
        Preconditions.checkArgument(rotation >= 0 && rotation <= 3, (Object)"rotation");
        this.uvRotations[facing.ordinal()] = (byte)rotation;
    }
    
    public void useStandardUV() {
        this.useStandardUV = true;
    }
    
    public List<BakedQuad> getOutput() {
        return this.output;
    }
    
    private static final class UvVector
    {
        float u1;
        float u2;
        float v1;
        float v2;
    }
}
