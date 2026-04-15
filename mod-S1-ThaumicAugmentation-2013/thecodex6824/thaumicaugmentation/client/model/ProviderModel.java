// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.List;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.resources.IResourceManager;
import java.util.Iterator;
import java.util.function.Supplier;
import net.minecraftforge.client.model.ICustomModelLoader;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Map;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.SimpleModelState;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.item.ItemStack;
import java.util.function.Function;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.client.model.IModel;

public class ProviderModel implements IModel
{
    protected ImmutableMap<ResourceLocation, ResourceLocation> models;
    protected Function<ItemStack, ResourceLocation> lookup;
    
    protected ProviderModel(final ImmutableMap<ResourceLocation, ResourceLocation> m, final Function<ItemStack, ResourceLocation> l) {
        this.models = m;
        this.lookup = l;
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return new ArrayList<ResourceLocation>((Collection<? extends ResourceLocation>)this.models.values());
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)PerspectiveMapWrapper.getTransforms(state);
        final IModelState transformedState = (IModelState)new SimpleModelState((ImmutableMap)transforms);
        final IBakedModel missingModel = ModelLoaderRegistry.getMissingModel().bake(transformedState, DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter());
        final ImmutableMap.Builder<String, IBakedModel> builder = (ImmutableMap.Builder<String, IBakedModel>)new ImmutableMap.Builder();
        for (final Map.Entry<ResourceLocation, ResourceLocation> entry : this.models.entrySet()) {
            final IModel model = ModelLoaderRegistry.getModelOrMissing((ResourceLocation)entry.getValue());
            if (model != ModelLoaderRegistry.getMissingModel()) {
                builder.put((Object)entry.getKey().toString(), (Object)model.bake(transformedState, DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter()));
            }
        }
        return (IBakedModel)new BakedModel(missingModel, (ImmutableMap<String, IBakedModel>)builder.build(), transforms, this.lookup);
    }
    
    public static class Loader implements ICustomModelLoader
    {
        protected ResourceLocation accepted;
        protected Supplier<Iterable<ResourceLocation>> all;
        protected Function<ItemStack, ResourceLocation> lookup;
        
        public Loader(final ResourceLocation acceptedLoc, final Supplier<Iterable<ResourceLocation>> allProviders, final Function<ItemStack, ResourceLocation> stackLookup) {
            this.accepted = acceptedLoc;
            this.all = allProviders;
            this.lookup = stackLookup;
        }
        
        public boolean accepts(final ResourceLocation loc) {
            return loc.func_110624_b().equals(this.accepted.func_110624_b()) && loc.func_110623_a().equals(this.accepted.func_110623_a());
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
            final ImmutableMap.Builder<ResourceLocation, ResourceLocation> builder = (ImmutableMap.Builder<ResourceLocation, ResourceLocation>)ImmutableMap.builder();
            for (final ResourceLocation l : this.all.get()) {
                builder.put((Object)l, (Object)new ResourceLocation(l.func_110624_b(), "item/" + l.func_110623_a()));
            }
            return (IModel)new ProviderModel((ImmutableMap<ResourceLocation, ResourceLocation>)builder.build(), this.lookup);
        }
        
        public void func_110549_a(final IResourceManager resourceManager) {
        }
    }
    
    public static class BakedModel implements IBakedModel
    {
        protected IBakedModel wrappedFallback;
        protected ImmutableMap<String, IBakedModel> baked;
        protected ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transform;
        protected Function<ItemStack, ResourceLocation> lookup;
        protected ItemOverrideList handler;
        
        protected BakedModel(final IBakedModel wrappedModel, final ImmutableMap<String, IBakedModel> bakedModels, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> itemTransforms, final Function<ItemStack, ResourceLocation> l) {
            this.handler = new ItemOverrideList((List)ImmutableList.of()) {
                public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                    return (IBakedModel)BakedModel.this.baked.getOrDefault((Object)BakedModel.this.lookup.apply(stack).toString(), (Object)BakedModel.this.wrappedFallback);
                }
            };
            this.wrappedFallback = wrappedModel;
            this.baked = bakedModels;
            this.transform = itemTransforms;
            this.lookup = l;
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return Collections.emptyList();
        }
        
        public ItemOverrideList func_188617_f() {
            return this.handler;
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.wrappedFallback.func_177554_e();
        }
        
        public boolean func_177555_b() {
            return this.wrappedFallback.func_177555_b();
        }
        
        public boolean func_188618_c() {
            return this.wrappedFallback.func_188618_c();
        }
        
        public boolean func_177556_c() {
            return this.wrappedFallback.func_177556_c();
        }
        
        public ItemCameraTransforms func_177552_f() {
            return this.wrappedFallback.func_177552_f();
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transform, cameraTransformType);
        }
    }
}
