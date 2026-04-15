// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models.baker;

import javax.vecmath.Matrix4f;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.Minecraft;
import java.util.EnumMap;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import javax.annotation.Nullable;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelBakerModel;

@SideOnly(Side.CLIENT)
public class ModelBakerModel implements IModelBakerModel
{
    private boolean isGui3d;
    private boolean isAmbientOcclusion;
    private TextureAtlasSprite particleSprite;
    @Nullable
    private IModelState modelState;
    @Nullable
    private ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    private final Map<EnumFacing, List<BakedQuad>> faceQuads;
    private final List<BakedQuad> generalQuads;
    private final List<Pair<IBlockState, IBakedModel>> models;
    private final List<Pair<IBlockState, IBakedModel>> modelsPost;
    private float[] rotation;
    private float[] translation;
    private float[] scale;
    
    public ModelBakerModel(final IModelState modelState) {
        this.rotation = getDefaultRotation();
        this.translation = getDefaultTranslation();
        this.scale = getDefaultScale();
        this.models = new ArrayList<Pair<IBlockState, IBakedModel>>();
        this.modelsPost = new ArrayList<Pair<IBlockState, IBakedModel>>();
        this.faceQuads = new EnumMap<EnumFacing, List<BakedQuad>>(EnumFacing.class);
        this.generalQuads = new ArrayList<BakedQuad>();
        this.particleSprite = Minecraft.func_71410_x().func_147117_R().field_94249_f;
        this.isGui3d = true;
        this.isAmbientOcclusion = false;
        this.setModelState(modelState);
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            this.faceQuads.put(face, new ArrayList<BakedQuad>());
        }
    }
    
    private ModelBakerModel(final List<Pair<IBlockState, IBakedModel>> models, final List<Pair<IBlockState, IBakedModel>> modelsPost, final Map<EnumFacing, List<BakedQuad>> faceQuads, final List<BakedQuad> generalQuads, final boolean isGui3d, final boolean isAmbientOcclusion, final IModelState modelState, final float[] rotation, final float[] translation, final float[] scale, final TextureAtlasSprite particleSprite) {
        this.rotation = getDefaultRotation();
        this.translation = getDefaultTranslation();
        this.scale = getDefaultScale();
        this.models = models;
        this.modelsPost = modelsPost;
        this.faceQuads = faceQuads;
        this.generalQuads = generalQuads;
        this.isGui3d = isGui3d;
        this.isAmbientOcclusion = isAmbientOcclusion;
        this.rotation = rotation;
        this.translation = translation;
        this.scale = scale;
        this.particleSprite = particleSprite;
        this.setModelState(modelState);
    }
    
    @Override
    public void setGui3d(final boolean gui3d) {
        this.isGui3d = gui3d;
    }
    
    public boolean func_177556_c() {
        return this.isGui3d;
    }
    
    @Override
    public void setAmbientOcclusion(final boolean ambientOcclusion) {
        this.isAmbientOcclusion = ambientOcclusion;
    }
    
    public boolean func_177555_b() {
        return this.isAmbientOcclusion;
    }
    
    @Override
    public void setParticleSprite(final TextureAtlasSprite particleSprite) {
        this.particleSprite = particleSprite;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.particleSprite;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    private static float[] getDefaultRotation() {
        return new float[] { -80.0f, -45.0f, 170.0f };
    }
    
    private static float[] getDefaultTranslation() {
        return new float[] { 0.0f, 1.5f, -2.75f };
    }
    
    private static float[] getDefaultScale() {
        return new float[] { 0.375f, 0.375f, 0.375f };
    }
    
    @Override
    public void setRotation(final float[] rotation) {
        this.rotation = rotation;
    }
    
    @Override
    public void setTranslation(final float[] translation) {
        this.translation = translation;
    }
    
    @Override
    public void setScale(final float[] scale) {
        this.scale = scale;
    }
    
    @Override
    public float[] getRotation() {
        return this.rotation;
    }
    
    @Override
    public float[] getTranslation() {
        return this.translation;
    }
    
    @Override
    public float[] getScale() {
        return this.scale;
    }
    
    public void setModelState(@Nullable final IModelState modelState) {
        this.modelState = modelState;
        this.transforms = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)PerspectiveMapWrapper.getTransforms(modelState);
    }
    
    public void addModelQuads(final Pair<IBlockState, IBakedModel> model) {
        this.models.add(model);
    }
    
    public void addModelQuadsPost(final Pair<IBlockState, IBakedModel> model) {
        this.modelsPost.add(model);
    }
    
    @Override
    public void addQuad(@Nullable final EnumFacing facing, final BakedQuad quad) {
        if (facing != null) {
            this.faceQuads.get(facing).add(quad);
        }
        else {
            this.generalQuads.add(quad);
        }
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        for (final Pair<IBlockState, IBakedModel> model : this.models) {
            final List<BakedQuad> modelQuads = ((IBakedModel)model.getRight()).func_188616_a((IBlockState)model.getLeft(), side, rand);
            if (!modelQuads.isEmpty()) {
                quads.addAll(modelQuads);
            }
        }
        if (side != null) {
            quads.addAll(this.faceQuads.get(side));
        }
        quads.addAll(this.generalQuads);
        for (final Pair<IBlockState, IBakedModel> model : this.modelsPost) {
            final List<BakedQuad> modelQuads = ((IBakedModel)model.getRight()).func_188616_a((IBlockState)model.getLeft(), side, rand);
            if (!modelQuads.isEmpty()) {
                quads.addAll(modelQuads);
            }
        }
        return quads;
    }
    
    public ModelBakerModel copy() {
        return new ModelBakerModel(this.models, this.modelsPost, this.faceQuads, this.generalQuads, this.isGui3d, this.isAmbientOcclusion, this.modelState, this.rotation, this.translation, this.scale, this.particleSprite);
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, cameraTransformType);
    }
}
