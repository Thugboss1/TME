// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula.baked;

import javax.vecmath.Point2f;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector3f;
import javax.vecmath.Point2i;
import javax.vecmath.Point3f;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaCubeContainer;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import java.util.Optional;
import net.ilexiconn.llibrary.client.util.Matrix;
import com.google.common.collect.Lists;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collection;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.ResourceLocation;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaModelContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.IModel;

@SideOnly(Side.CLIENT)
public class VanillaTabulaModel implements IModel
{
    private TabulaModelContainer model;
    private ResourceLocation particle;
    private ImmutableList<ResourceLocation> textures;
    private ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    
    public VanillaTabulaModel(final TabulaModelContainer model, final ResourceLocation particle, final ImmutableList<ResourceLocation> textures, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms) {
        this.model = model;
        this.particle = particle;
        this.textures = textures;
        this.transforms = transforms;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)ImmutableList.of();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)this.textures;
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final List<ResourceLocation> locations = Lists.newArrayList((Iterable)this.textures);
        if (locations.isEmpty()) {
            locations.add(new ResourceLocation("missingno"));
        }
        final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
        final TextureAtlasSprite particleSprite = bakedTextureGetter.apply((this.particle == null) ? locations.get(0) : this.particle);
        int layer = 0;
        for (final ResourceLocation resourceLocation : locations) {
            final Matrix matrix = new Matrix();
            final TextureAtlasSprite sprite = bakedTextureGetter.apply(resourceLocation);
            final TRSRTransformation transformation = state.apply((Optional)Optional.empty()).orElse(TRSRTransformation.identity());
            matrix.multiply(transformation.getMatrix());
            matrix.translate(0.5, 1.5, 0.5);
            matrix.scale(-0.0625, -0.0625, 0.0625);
            this.build(matrix, builder, format, this.model.getCubes(), sprite, layer++);
        }
        final ImmutableList<BakedQuad> leQuads = (ImmutableList<BakedQuad>)builder.build();
        return (IBakedModel)new BakedTabulaModel(leQuads, particleSprite, this.transforms);
    }
    
    private void build(final Matrix mat, final ImmutableList.Builder<BakedQuad> builder, final VertexFormat format, final List<TabulaCubeContainer> cubeContainerList, final TextureAtlasSprite sprite, final int layer) {
        for (final TabulaCubeContainer cube : cubeContainerList) {
            final int[] dimensions = cube.getDimensions();
            final double[] position = cube.getPosition();
            final double[] offset = cube.getOffset();
            final double[] rotation = cube.getRotation();
            final double[] glScale = cube.getScale();
            final int[] txOffset = cube.getTextureOffset();
            final boolean hasTransparency = this.hasTransparency(cube, sprite);
            mat.push();
            mat.translate(position[0], position[1], position[2]);
            if (glScale[0] != 1.0 || glScale[1] != 1.0 || glScale[2] != 1.0) {
                mat.scale(glScale[0], glScale[1], glScale[2]);
            }
            if (rotation[2] != 0.0) {
                mat.rotate(rotation[2], 0.0, 0.0, 1.0);
            }
            if (rotation[1] != 0.0) {
                mat.rotate(rotation[1], 0.0, 1.0, 0.0);
            }
            if (rotation[0] != 0.0) {
                mat.rotate(rotation[0], 1.0, 0.0, 0.0);
            }
            final float x = (float)offset[0];
            final float y = (float)offset[1];
            final float z = (float)offset[2];
            final float s = (float)cube.getMCScale();
            final int w = dimensions[0];
            final int h = dimensions[1];
            final int d = dimensions[2];
            float x2 = x - s;
            final float y2 = y - s;
            final float z2 = z - s;
            float x3 = x + s + w;
            final float y3 = y + s + h;
            final float z3 = z + s + d;
            final boolean isTxMirror = cube.isTextureMirrorEnabled();
            if (isTxMirror) {
                final float x1_ = x3;
                x3 = x2;
                x2 = x1_;
            }
            final Point3f vertex000 = new Point3f(x2, y2, z2);
            final Point3f vertex2 = new Point3f(x3, y2, z2);
            final Point3f vertex3 = new Point3f(x3, y3, z2);
            final Point3f vertex4 = new Point3f(x2, y3, z2);
            final Point3f vertex5 = new Point3f(x2, y2, z3);
            final Point3f vertex6 = new Point3f(x3, y2, z3);
            final Point3f vertex7 = new Point3f(x3, y3, z3);
            final Point3f vertex8 = new Point3f(x2, y3, z3);
            mat.transform(vertex000);
            mat.transform(vertex2);
            mat.transform(vertex3);
            mat.transform(vertex4);
            mat.transform(vertex5);
            mat.transform(vertex6);
            mat.transform(vertex7);
            mat.transform(vertex8);
            final int u = txOffset[0];
            final int v = txOffset[1];
            final Point2i rightMinUV = new Point2i(u + d + w, v + d);
            final Point2i rightMaxUV = new Point2i(u + d + w + d, v + d + h);
            final Point2i leftMinUV = new Point2i(u, v + d);
            final Point2i leftMaxUV = new Point2i(u + d, v + d + h);
            final Point2i topMinUV = new Point2i(u + d, v);
            final Point2i topMaxUV = new Point2i(u + d + w + w, v);
            final Point2i frontMinUV = new Point2i(u + d, v + d);
            final Point2i frontMaxUV = new Point2i(u + d + w, v + d + h);
            final Point2i backMinUV = new Point2i(u + d + w + d, v + d);
            final Point2i backMaxUV = new Point2i(u + d + w + d + w, v + d + h);
            this.buildQuad(builder, format, isTxMirror, vertex6, vertex2, vertex3, vertex7, rightMinUV, rightMaxUV, sprite, hasTransparency, layer);
            this.buildQuad(builder, format, isTxMirror, vertex000, vertex5, vertex8, vertex4, leftMinUV, leftMaxUV, sprite, hasTransparency, layer);
            this.buildQuad(builder, format, isTxMirror, vertex6, vertex5, vertex000, vertex2, topMinUV, rightMinUV, sprite, hasTransparency, layer);
            this.buildQuad(builder, format, isTxMirror, vertex3, vertex4, vertex8, vertex7, rightMinUV, topMaxUV, sprite, hasTransparency, layer);
            this.buildQuad(builder, format, isTxMirror, vertex2, vertex000, vertex4, vertex3, frontMinUV, frontMaxUV, sprite, hasTransparency, layer);
            this.buildQuad(builder, format, isTxMirror, vertex5, vertex6, vertex7, vertex8, backMinUV, backMaxUV, sprite, hasTransparency, layer);
            this.build(mat, builder, format, cube.getChildren(), sprite, layer);
            mat.pop();
        }
    }
    
    private boolean hasTransparency(final TabulaCubeContainer cube, final TextureAtlasSprite sprite) {
        final int textureWidth = this.model.getTextureWidth();
        final int textureHeight = this.model.getTextureHeight();
        final int width = sprite.func_94211_a();
        final int height = sprite.func_94216_b();
        final int frameCount = sprite.func_110970_k();
        if (frameCount > 0) {
            for (int i = 0; i < frameCount; ++i) {
                final int[] pixels = sprite.func_147965_a(i)[0];
                final int[] textureOffset = cube.getTextureOffset();
                final int[] dimensions = cube.getDimensions();
                final int textureX = textureOffset[0] * width / textureWidth;
                final int textureY = textureOffset[1] * height / textureHeight;
                final int dimensionX = dimensions[0] * width / textureWidth;
                final int dimensionY = dimensions[1] * height / textureHeight;
                final int dimensionZ = dimensions[2] * width / textureWidth;
                final boolean hasTransparencyTop = this.hasTransparency(pixels, textureX + dimensionZ, textureY, dimensionX * 2, dimensionZ, width, height);
                final boolean hasTransparencyBottom = this.hasTransparency(pixels, textureX, textureY + dimensionZ, (dimensionX + dimensionZ) * 2, dimensionY, width, height);
                if (hasTransparencyTop || hasTransparencyBottom) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean hasTransparency(final int[] pixels, final int minX, final int minY, final int dimensionX, final int dimensionY, final int width, final int height) {
        final int maxX = Math.min(width, minX + dimensionX);
        final int maxY = Math.min(height, minY + dimensionY);
        for (int x = Math.max(0, minX); x < maxX; ++x) {
            for (int y = Math.max(0, minY); y < maxY; ++y) {
                final int pixel = pixels[x + y * width];
                final int alpha = pixel >> 24 & 0xFF;
                if (alpha < 255) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private void buildQuad(final ImmutableList.Builder<BakedQuad> builder, final VertexFormat format, final boolean isTxMirror, final Point3f vert0, final Point3f vert1, final Point3f vert2, final Point3f vert3, final Point2i minUV, final Point2i maxUV, final TextureAtlasSprite sprite, final boolean hasTransparency, final int layer) {
        Point3f[] vertices = { vert0, vert1, vert2, vert3 };
        if (this.isQuadOneDimensional(vertices)) {
            return;
        }
        Point2i[] uvs = { new Point2i(maxUV.x, minUV.y), new Point2i(minUV.x, minUV.y), new Point2i(minUV.x, maxUV.y), new Point2i(maxUV.x, maxUV.y) };
        if (isTxMirror) {
            final Point3f[] verticesMirrored = new Point3f[vertices.length];
            final Point2i[] uvsMirrored = new Point2i[vertices.length];
            for (int i = 0, j = vertices.length - 1; i < vertices.length; ++i, --j) {
                verticesMirrored[i] = vertices[j];
                uvsMirrored[i] = uvs[j];
            }
            vertices = verticesMirrored;
            uvs = uvsMirrored;
        }
        final Vector3f v01 = new Vector3f();
        final Vector3f v2 = new Vector3f();
        final Vector3f normal = new Vector3f();
        v01.sub((Tuple3f)vertices[0], (Tuple3f)vertices[1]);
        v2.sub((Tuple3f)vertices[2], (Tuple3f)vertices[1]);
        normal.cross(v2, v01);
        normal.normalize();
        UnpackedBakedQuad.Builder quadBuilder = new UnpackedBakedQuad.Builder(format);
        final EnumFacing quadFacing = EnumFacing.func_176737_a(normal.x, normal.y, normal.z);
        quadBuilder.setQuadOrientation(quadFacing);
        quadBuilder.setTexture(sprite);
        quadBuilder.setQuadTint(layer);
        final float width = (float)this.model.getTextureWidth();
        final float height = (float)this.model.getTextureHeight();
        for (int k = 0; k < vertices.length; ++k) {
            final Point2i uvi = uvs[k];
            final Point2f uv = new Point2f(sprite.func_94214_a((double)(uvi.x / width * 16.0f)), sprite.func_94207_b((double)(uvi.y / height * 16.0f)));
            this.putVertexData(quadBuilder, format, vertices[k], normal, uv);
        }
        builder.add((Object)quadBuilder.build());
        if (hasTransparency) {
            quadBuilder = new UnpackedBakedQuad.Builder(format);
            quadBuilder.setQuadOrientation(quadFacing.func_176734_d());
            quadBuilder.setTexture(sprite);
            for (int k = vertices.length - 1; k >= 0; --k) {
                final Point2i uvi = uvs[k];
                final Point2f uv = new Point2f(sprite.func_94214_a((double)(uvi.x / width * 16.0f)), sprite.func_94207_b((double)(uvi.y / height * 16.0f)));
                this.putVertexData(quadBuilder, format, vertices[k], normal, uv);
            }
            builder.add((Object)quadBuilder.build());
        }
    }
    
    private boolean isQuadOneDimensional(final Point3f[] vertices) {
        for (int i = 0; i < vertices.length; ++i) {
            final Point3f vertex = vertices[i];
            for (int n = i + 1; n < vertices.length; ++n) {
                final float epsilon = 1.0E-4f;
                if (vertex.epsilonEquals((Tuple3f)vertices[n], epsilon)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private void putVertexData(final UnpackedBakedQuad.Builder builder, final VertexFormat format, final Point3f vert, final Vector3f normal, final Point2f uv) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            switch (format.func_177348_c(e).func_177375_c()) {
                case POSITION: {
                    builder.put(e, new float[] { vert.x, vert.y, vert.z });
                    break;
                }
                case COLOR: {
                    builder.put(e, new float[] { 1.0f, 1.0f, 1.0f, 1.0f });
                    break;
                }
                case UV: {
                    builder.put(e, new float[] { uv.x, uv.y, 0.0f, 1.0f });
                    break;
                }
                case NORMAL: {
                    builder.put(e, new float[] { normal.x, normal.y, normal.z });
                    break;
                }
                default: {
                    builder.put(e, new float[0]);
                    break;
                }
            }
        }
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
}
