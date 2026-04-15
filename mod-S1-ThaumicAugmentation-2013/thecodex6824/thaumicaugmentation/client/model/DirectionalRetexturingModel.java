// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.BakedQuadRetextured;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.property.IUnlistedProperty;
import thecodex6824.thaumicaugmentation.common.block.trait.IStoredBlockstate;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.IModel;

public class DirectionalRetexturingModel implements IModel
{
    protected IModel model;
    
    public DirectionalRetexturingModel(final IModel wrapped) {
        this.model = wrapped;
    }
    
    public IModelState getDefaultState() {
        return this.model.getDefaultState();
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return this.model.getDependencies();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return this.model.getTextures();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return (IBakedModel)new BakedModel(this.model.bake(state, format, (Function)bakedTextureGetter));
    }
    
    public static class Loader implements ICustomModelLoader
    {
        public boolean accepts(final ResourceLocation loc) {
            return loc.func_110624_b().equals("ta_special") && (loc.func_110623_a().startsWith("directional_retexture:") || loc.func_110623_a().startsWith("models/block/directional_retexture:"));
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
            final String component = modelLocation.func_110623_a().split(":", 2)[1];
            if (modelLocation instanceof ModelResourceLocation) {
                return (IModel)new DirectionalRetexturingModel(ModelLoaderRegistry.getModel((ResourceLocation)new ModelResourceLocation(component, ((ModelResourceLocation)modelLocation).func_177518_c())));
            }
            return (IModel)new DirectionalRetexturingModel(ModelLoaderRegistry.getModel(new ResourceLocation(component)));
        }
        
        public void func_110549_a(final IResourceManager resourceManager) {
        }
    }
    
    public static class BakedModel implements IBakedModel
    {
        protected IBakedModel wrapped;
        protected ItemOverrideList overrides;
        
        protected BakedModel(final IBakedModel wrappedModel) {
            this.wrapped = wrappedModel;
            this.overrides = new ItemOverrideList(ImmutableList.of()) {
                public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                    final IBakedModel old = BakedModel.this.wrapped.func_188617_f().handleItemState(originalModel, stack, world, entity);
                    if (old != BakedModel.this) {
                        return (IBakedModel)new BakedModel(old);
                    }
                    return old;
                }
            };
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            final List<BakedQuad> quads = this.wrapped.func_188616_a(state, side, rand);
            if (!quads.isEmpty() && state != null) {
                final IExtendedBlockState extended = (IExtendedBlockState)state;
                final IBlockState sitting = (IBlockState)extended.getValue((IUnlistedProperty)IStoredBlockstate.BLOCKSTATE);
                final IBakedModel blockModel = Minecraft.func_71410_x().func_175602_ab().func_184389_a(sitting);
                TextureAtlasSprite newTexture = blockModel.func_177554_e();
                if (newTexture.equals(Minecraft.func_71410_x().func_147117_R().func_174944_f())) {
                    newTexture = Minecraft.func_71410_x().func_175602_ab().func_184389_a(TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_CRUSTED)).func_177554_e();
                }
                final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
                for (final BakedQuad old : quads) {
                    builder.add((Object)new BakedQuadRetextured(old, newTexture));
                }
                return (List<BakedQuad>)builder.build();
            }
            return quads;
        }
        
        public ItemOverrideList func_188617_f() {
            return this.overrides;
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.wrapped.func_177554_e();
        }
        
        public boolean func_177555_b() {
            return this.wrapped.func_177555_b();
        }
        
        public boolean isAmbientOcclusion(final IBlockState state) {
            return this.wrapped.isAmbientOcclusion(state);
        }
        
        public boolean func_188618_c() {
            return this.wrapped.func_188618_c();
        }
        
        public boolean func_177556_c() {
            return this.wrapped.func_177556_c();
        }
        
        public ItemCameraTransforms func_177552_f() {
            return this.wrapped.func_177552_f();
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            return (Pair<? extends IBakedModel, Matrix4f>)this.wrapped.handlePerspective(cameraTransformType);
        }
    }
}
