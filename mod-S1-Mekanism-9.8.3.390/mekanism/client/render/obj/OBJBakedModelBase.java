// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.obj;

import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraftforge.common.model.TRSRTransformation;
import mekanism.client.render.MekanismRenderer;
import java.util.HashMap;
import java.util.Optional;
import java.util.Set;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import mekanism.common.Mekanism;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.model.IModelState;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraftforge.client.model.obj.OBJModel;

public abstract class OBJBakedModelBase extends OBJModel.OBJBakedModel
{
    private static Method m_updateStateVisibilityMap;
    private static Field f_textures;
    protected IBakedModel baseModel;
    protected TextureAtlasSprite tempSprite;
    protected VertexFormat vertexFormat;
    protected ImmutableMap<String, TextureAtlasSprite> textureMap;
    protected Map<ItemCameraTransforms.TransformType, Matrix4f> transformationMap;
    
    public OBJBakedModelBase(final IBakedModel base, final OBJModel model, final IModelState state, final VertexFormat format, final ImmutableMap<String, TextureAtlasSprite> textures, final Map<ItemCameraTransforms.TransformType, Matrix4f> transform) {
        model.getClass();
        super(model, model, state, format, (ImmutableMap)textures);
        this.tempSprite = (TextureAtlasSprite)ModelLoader.White.INSTANCE;
        this.baseModel = base;
        this.transformationMap = transform;
        this.textureMap = textures;
        this.vertexFormat = format;
        if (state instanceof OBJModel.OBJState) {
            this.updateStateVisibilityMap((OBJModel.OBJState)state);
        }
    }
    
    public static void putVertexData(final UnpackedBakedQuad.Builder builder, final OBJModel.Vertex v, final OBJModel.Normal faceNormal, final OBJModel.TextureCoordinate defUV, final TextureAtlasSprite sprite, final VertexFormat format, final float[] color) {
        for (int e = 0; e < format.func_177345_h(); ++e) {
            switch (format.func_177348_c(e).func_177375_c()) {
                case POSITION: {
                    builder.put(e, new float[] { v.getPos().x, v.getPos().y, v.getPos().z, v.getPos().w });
                    break;
                }
                case COLOR: {
                    float d;
                    if (v.hasNormal()) {
                        d = LightUtil.diffuseLight(v.getNormal().x, v.getNormal().y, v.getNormal().z);
                    }
                    else {
                        d = LightUtil.diffuseLight(faceNormal.x, faceNormal.y, faceNormal.z);
                    }
                    builder.put(e, new float[] { d * v.getMaterial().getColor().x * color[0], d * v.getMaterial().getColor().y * color[1], d * v.getMaterial().getColor().z * color[2], v.getMaterial().getColor().w * color[3] });
                    break;
                }
                case UV: {
                    if (!v.hasTextureCoordinate()) {
                        builder.put(e, new float[] { sprite.func_94214_a((double)(defUV.u * 16.0f)), sprite.func_94207_b((double)((1.0f - defUV.v) * 16.0f)), 0.0f, 1.0f });
                        break;
                    }
                    builder.put(e, new float[] { sprite.func_94214_a((double)(v.getTextureCoordinate().u * 16.0f)), sprite.func_94207_b((double)((1.0f - v.getTextureCoordinate().v) * 16.0f)), 0.0f, 1.0f });
                    break;
                }
                case NORMAL: {
                    if (!v.hasNormal()) {
                        builder.put(e, new float[] { faceNormal.x, faceNormal.y, faceNormal.z, 0.0f });
                        break;
                    }
                    builder.put(e, new float[] { v.getNormal().x, v.getNormal().y, v.getNormal().z, 0.0f });
                    break;
                }
                default: {
                    builder.put(e, new float[0]);
                    break;
                }
            }
        }
    }
    
    public static ImmutableMap<String, TextureAtlasSprite> getTexturesForOBJModel(final IBakedModel model) {
        try {
            return (ImmutableMap<String, TextureAtlasSprite>)OBJBakedModelBase.f_textures.get(model);
        }
        catch (final ReflectiveOperationException | ClassCastException e) {
            Mekanism.logger.error("Could not get private field textures", (Throwable)e);
            return (ImmutableMap<String, TextureAtlasSprite>)ImmutableMap.of();
        }
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState blockState, final EnumFacing side, final long rand) {
        if (side != null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        final List<BakedQuad> bakedQuads = new ArrayList<BakedQuad>();
        final Set<OBJModel.Face> faces = Collections.synchronizedSet(new LinkedHashSet<OBJModel.Face>());
        Optional<TRSRTransformation> transform = Optional.empty();
        final Map<OBJModel.Face, String> groupNameMap = new HashMap<OBJModel.Face, String>();
        for (final OBJModel.Group g : this.getModel().getMatLib().getGroups().values()) {
            if (this.getState() instanceof OBJModel.OBJState) {
                final OBJModel.OBJState state = (OBJModel.OBJState)this.getState();
                if (state.parent != null) {
                    transform = state.parent.apply((Optional)Optional.empty());
                }
                this.updateStateVisibilityMap(state);
                if (!state.getGroupsWithVisibility(true).contains(g.getName())) {
                    continue;
                }
                final Set<OBJModel.Face> groupFaces = g.applyTransform((Optional)transform);
                for (final OBJModel.Face f : groupFaces) {
                    groupNameMap.put(f, g.getName());
                    faces.add(f);
                }
            }
            else {
                transform = this.getState().apply((Optional)Optional.empty());
                final Set<OBJModel.Face> groupFaces2 = g.applyTransform((Optional)transform);
                for (final OBJModel.Face f2 : groupFaces2) {
                    groupNameMap.put(f2, g.getName());
                    faces.add(f2);
                }
            }
        }
        for (final OBJModel.Face f3 : faces) {
            final String groupName = groupNameMap.get(f3);
            final TextureAtlasSprite overrideTexture = this.getOverrideTexture(f3, groupName);
            if (overrideTexture != null) {
                this.tempSprite = overrideTexture;
            }
            else if (this.getModel().getMatLib().getMaterial(f3.getMaterialName()).isWhite()) {
                for (final OBJModel.Vertex v : f3.getVertices()) {
                    if (!v.getMaterial().equals(this.getModel().getMatLib().getMaterial(v.getMaterial().getName()))) {
                        v.setMaterial(this.getModel().getMatLib().getMaterial(v.getMaterial().getName()));
                    }
                }
                this.tempSprite = (TextureAtlasSprite)ModelLoader.White.INSTANCE;
            }
            else {
                this.tempSprite = (TextureAtlasSprite)this.textureMap.get((Object)f3.getMaterialName());
            }
            float[] color = { 1.0f, 1.0f, 1.0f, 1.0f };
            final float[] overrideColor = this.getOverrideColor(f3, groupName);
            if (overrideColor != null) {
                color = overrideColor;
            }
            final EnumFacing facing = EnumFacing.func_176737_a(f3.getNormal().x, f3.getNormal().y, f3.getNormal().z);
            final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(this.vertexFormat);
            builder.setContractUVs(true);
            builder.setQuadOrientation(facing);
            builder.setTexture(this.tempSprite);
            builder.setQuadTint(0);
            final OBJModel.Normal faceNormal = f3.getNormal();
            final boolean rotate = this.shouldRotate(f3, groupName);
            putVertexData(builder, f3.getVertices()[0], faceNormal, OBJModel.TextureCoordinate.getDefaultUVs()[0], this.tempSprite, this.vertexFormat, color);
            putVertexData(builder, f3.getVertices()[1], faceNormal, OBJModel.TextureCoordinate.getDefaultUVs()[1], this.tempSprite, this.vertexFormat, color);
            putVertexData(builder, f3.getVertices()[2], faceNormal, OBJModel.TextureCoordinate.getDefaultUVs()[2], this.tempSprite, this.vertexFormat, color);
            putVertexData(builder, f3.getVertices()[3], faceNormal, OBJModel.TextureCoordinate.getDefaultUVs()[3], this.tempSprite, this.vertexFormat, color);
            BakedQuad quad = (BakedQuad)builder.build();
            if (rotate) {
                quad = MekanismRenderer.rotate(quad, 1);
            }
            bakedQuads.add(quad);
        }
        return bakedQuads;
    }
    
    protected void updateStateVisibilityMap(final OBJModel.OBJState state) {
        try {
            OBJBakedModelBase.m_updateStateVisibilityMap.invoke(this, state);
        }
        catch (final ReflectiveOperationException | ClassCastException e) {
            Mekanism.logger.error("Could not get private field updateStateVisibilityMap", (Throwable)e);
        }
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.tempSprite;
    }
    
    protected float[] getOverrideColor(final OBJModel.Face f, final String groupName) {
        return null;
    }
    
    protected TextureAtlasSprite getOverrideTexture(final OBJModel.Face f, final String groupName) {
        return null;
    }
    
    protected boolean shouldRotate(final OBJModel.Face f, final String groupName) {
        return false;
    }
    
    static {
        try {
            (OBJBakedModelBase.f_textures = OBJModel.OBJBakedModel.class.getDeclaredField("textures")).setAccessible(true);
            (OBJBakedModelBase.m_updateStateVisibilityMap = OBJModel.OBJBakedModel.class.getDeclaredMethod("updateStateVisibilityMap", OBJModel.OBJState.class)).setAccessible(true);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException("Could not set up reflection helpers", e);
        }
    }
}
