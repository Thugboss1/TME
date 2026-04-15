// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client;

import java.util.Collections;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import java.lang.ref.SoftReference;
import pl.asie.foamfix.util.MethodHandleHelper;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.lang.invoke.MethodHandles;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import java.util.List;
import java.util.Optional;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collection;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.client.model.ItemLayerModel;
import java.lang.invoke.MethodHandle;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class FoamyItemLayerModel implements IModel
{
    private static final ResourceLocation MISSINGNO;
    private static final MethodHandle OVERRIDES_GET;
    private static final MethodHandle BUILD_QUAD;
    private final ItemLayerModel parent;
    
    public FoamyItemLayerModel(final ItemLayerModel parent) {
        this.parent = parent;
    }
    
    public IModel retexture(final ImmutableMap<String, String> textures) {
        return (IModel)new FoamyItemLayerModel(this.parent.retexture((ImmutableMap)textures));
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return this.parent.getDependencies();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return this.parent.getTextures();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return bakeStatic(this.parent, state, format, bakedTextureGetter);
    }
    
    public static IBakedModel bakeStatic(final ItemLayerModel parent, final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> map = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)PerspectiveMapWrapper.getTransforms(state);
        final TRSRTransformation guiTransform = (TRSRTransformation)map.get((Object)ItemCameraTransforms.TransformType.GUI);
        final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
        final Optional<TRSRTransformation> transform = state.apply((Optional)Optional.empty());
        final List<ResourceLocation> textures = (List<ResourceLocation>)parent.getTextures();
        final ImmutableList.Builder<TextureAtlasSprite> textureAtlas = (ImmutableList.Builder<TextureAtlasSprite>)new ImmutableList.Builder();
        final TextureAtlasSprite particle = bakedTextureGetter.apply(textures.isEmpty() ? FoamyItemLayerModel.MISSINGNO : textures.get(0));
        ItemOverrideList list;
        try {
            list = FoamyItemLayerModel.OVERRIDES_GET.invokeExact(parent);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
        if (guiTransform != null && !guiTransform.isIdentity()) {
            for (int i = 0; i < textures.size(); ++i) {
                final TextureAtlasSprite sprite = bakedTextureGetter.apply(textures.get(i));
                textureAtlas.add((Object)sprite);
            }
            return (IBakedModel)new Static3DItemModel(map, format, particle, list, (List<TextureAtlasSprite>)textureAtlas.build(), transform);
        }
        if (FoamyItemLayerModel.BUILD_QUAD != null) {
            for (int i = 0; i < textures.size(); ++i) {
                final TextureAtlasSprite sprite = bakedTextureGetter.apply(textures.get(i));
                textureAtlas.add((Object)sprite);
                try {
                    builder.add((Object)FoamyItemLayerModel.BUILD_QUAD.invokeExact(format, (Optional)transform, EnumFacing.SOUTH, sprite, i, 0.0f, 0.0f, 0.53125f, sprite.func_94209_e(), sprite.func_94210_h(), 1.0f, 0.0f, 0.53125f, sprite.func_94212_f(), sprite.func_94210_h(), 1.0f, 1.0f, 0.53125f, sprite.func_94212_f(), sprite.func_94206_g(), 0.0f, 1.0f, 0.53125f, sprite.func_94209_e(), sprite.func_94206_g()));
                }
                catch (final Throwable t2) {
                    throw new RuntimeException(t2);
                }
            }
        }
        else {
            for (int i = 0; i < textures.size(); ++i) {
                final TextureAtlasSprite sprite = bakedTextureGetter.apply(textures.get(i));
                textureAtlas.add((Object)sprite);
                for (final BakedQuad quad : ItemLayerModel.getQuadsForSprite(i, sprite, format, (Optional)transform)) {
                    if (quad.func_178210_d() == EnumFacing.SOUTH) {
                        builder.add((Object)quad);
                    }
                }
            }
        }
        return new DynamicItemModel((ImmutableList<BakedQuad>)builder.build(), particle, map, list, (List<TextureAtlasSprite>)textureAtlas.build(), format, transform).otherModel;
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    static {
        MISSINGNO = new ResourceLocation("missingno");
        MethodHandle handle = null;
        try {
            handle = MethodHandles.lookup().unreflect(ReflectionHelper.findMethod((Class)ItemLayerModel.class, "buildQuad", "buildQuad", new Class[] { VertexFormat.class, Optional.class, EnumFacing.class, TextureAtlasSprite.class, Integer.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE }));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        BUILD_QUAD = handle;
        handle = null;
        try {
            handle = MethodHandleHelper.findFieldGetter(ItemLayerModel.class, "overrides");
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        OVERRIDES_GET = handle;
    }
    
    public static class Static3DItemModel implements IBakedModel
    {
        private final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
        private final VertexFormat format;
        private final TextureAtlasSprite particle;
        private final ItemOverrideList overrides;
        private final List<TextureAtlasSprite> textures;
        private final Optional<TRSRTransformation> transform;
        private SoftReference<List<BakedQuad>> quadsSoft;
        
        public Static3DItemModel(final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms, final VertexFormat format, final TextureAtlasSprite particle, final ItemOverrideList overrides, final List<TextureAtlasSprite> textures, final Optional<TRSRTransformation> transform) {
            this.quadsSoft = null;
            this.transforms = transforms;
            this.format = format;
            this.particle = particle;
            this.overrides = overrides;
            this.textures = textures;
            this.transform = transform;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType type) {
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, type);
            return pair;
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            if (this.quadsSoft == null || this.quadsSoft.get() == null) {
                final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)new ImmutableList.Builder();
                for (int i = 0; i < this.textures.size(); ++i) {
                    final TextureAtlasSprite sprite = this.textures.get(i);
                    builder.addAll((Iterable)ItemLayerModel.getQuadsForSprite(i, sprite, this.format, (Optional)this.transform));
                }
                this.quadsSoft = new SoftReference<List<BakedQuad>>((List<BakedQuad>)builder.build());
            }
            return (side == null) ? this.quadsSoft.get() : Collections.EMPTY_LIST;
        }
        
        public boolean func_177555_b() {
            return true;
        }
        
        public boolean func_177556_c() {
            return false;
        }
        
        public boolean func_188618_c() {
            return false;
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.particle;
        }
        
        public ItemOverrideList func_188617_f() {
            return this.overrides;
        }
    }
    
    public static class Dynamic3DItemModel implements IBakedModel
    {
        private final DynamicItemModel parent;
        private SoftReference<List<BakedQuad>> quadsSoft;
        
        public Dynamic3DItemModel(final DynamicItemModel parent) {
            this.quadsSoft = null;
            this.parent = parent;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType type) {
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, this.parent.transforms, type);
            if (type == ItemCameraTransforms.TransformType.GUI && pair.getRight() == null) {
                return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this.parent, (Object)null);
            }
            return pair;
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            if (this.quadsSoft == null || this.quadsSoft.get() == null) {
                final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)new ImmutableList.Builder();
                for (int i = 0; i < this.parent.textures.size(); ++i) {
                    final TextureAtlasSprite sprite = this.parent.textures.get(i);
                    builder.addAll((Iterable)ItemLayerModel.getQuadsForSprite(i, sprite, this.parent.format, this.parent.transform));
                }
                this.quadsSoft = new SoftReference<List<BakedQuad>>((List<BakedQuad>)builder.build());
            }
            return (side == null) ? this.quadsSoft.get() : Collections.EMPTY_LIST;
        }
        
        public boolean func_177555_b() {
            return true;
        }
        
        public boolean func_177556_c() {
            return false;
        }
        
        public boolean func_188618_c() {
            return false;
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.parent.particle;
        }
        
        public ItemOverrideList func_188617_f() {
            return this.parent.overrides;
        }
    }
    
    public static class DynamicItemModel implements IBakedModel
    {
        private final List<TextureAtlasSprite> textures;
        private final TextureAtlasSprite particle;
        private final ImmutableList<BakedQuad> fastQuads;
        private final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
        private final VertexFormat format;
        private final Optional<TRSRTransformation> transform;
        private final IBakedModel otherModel;
        private final ItemOverrideList overrides;
        
        public DynamicItemModel(final ImmutableList<BakedQuad> quads, final TextureAtlasSprite particle, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms, final ItemOverrideList overrides, final List<TextureAtlasSprite> textures, final VertexFormat format, final Optional<TRSRTransformation> transform) {
            this.fastQuads = quads;
            this.particle = particle;
            this.transforms = transforms;
            this.overrides = overrides;
            this.textures = textures;
            this.format = format;
            this.transform = transform;
            this.otherModel = (IBakedModel)new Dynamic3DItemModel(this);
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return (List<BakedQuad>)((side == null) ? this.fastQuads : Collections.EMPTY_LIST);
        }
        
        public boolean func_177555_b() {
            return true;
        }
        
        public boolean func_177556_c() {
            return false;
        }
        
        public boolean func_188618_c() {
            return false;
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.particle;
        }
        
        public ItemOverrideList func_188617_f() {
            return this.overrides;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType type) {
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, type);
            if (type != ItemCameraTransforms.TransformType.GUI) {
                return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this.otherModel, pair.getRight());
            }
            return pair;
        }
    }
}
