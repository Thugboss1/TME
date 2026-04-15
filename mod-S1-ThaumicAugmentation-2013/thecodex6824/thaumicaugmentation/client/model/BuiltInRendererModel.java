// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.common.model.IModelState;
import javax.annotation.Nullable;
import net.minecraftforge.client.model.IModel;

public class BuiltInRendererModel implements IModel
{
    protected IModel wrap;
    
    protected BuiltInRendererModel(@Nullable final IModel wrapped) {
        this.wrap = wrapped;
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return (IBakedModel)new BakedModel((this.wrap != null) ? this.wrap.bake(state, format, (Function)bakedTextureGetter) : null);
    }
    
    public static class Loader implements ICustomModelLoader
    {
        public boolean accepts(final ResourceLocation loc) {
            return loc.func_110624_b().equals("ta_special") && loc.func_110623_a().startsWith("renderer_builtin:");
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
            if (!(modelLocation instanceof ModelResourceLocation)) {
                throw new Exception("Resource locations must be ModelResourceLocation instances, as a variant is needed");
            }
            final String component = modelLocation.func_110623_a().split(":", 2)[1];
            return (IModel)new BuiltInRendererModel(ModelLoaderRegistry.getModel((ResourceLocation)new ModelResourceLocation(component, ((ModelResourceLocation)modelLocation).func_177518_c())));
        }
        
        public void func_110549_a(final IResourceManager resourceManager) {
        }
    }
    
    public static class BakedModel implements IBakedModel
    {
        protected IBakedModel wrapped;
        protected ItemCameraTransforms.TransformType lastTransform;
        
        protected BakedModel(@Nullable final IBakedModel toWrap) {
            this.wrapped = toWrap;
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return (this.wrapped != null) ? this.wrapped.func_188616_a(state, side, rand) : Collections.emptyList();
        }
        
        public ItemOverrideList func_188617_f() {
            return this.wrapped.func_188617_f();
        }
        
        public TextureAtlasSprite func_177554_e() {
            return (this.wrapped != null) ? this.wrapped.func_177554_e() : null;
        }
        
        public boolean func_177555_b() {
            return this.wrapped != null && this.wrapped.func_177555_b();
        }
        
        public boolean func_188618_c() {
            return true;
        }
        
        public boolean func_177556_c() {
            return this.wrapped != null && this.wrapped.func_177556_c();
        }
        
        public ItemCameraTransforms func_177552_f() {
            return ItemCameraTransforms.field_178357_a;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            this.lastTransform = cameraTransformType;
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, this.wrapped.handlePerspective(cameraTransformType).getValue());
        }
        
        public IBakedModel getWrappedModel() {
            return this.wrapped;
        }
        
        public ItemCameraTransforms.TransformType getLastTransformType() {
            return this.lastTransform;
        }
    }
}
