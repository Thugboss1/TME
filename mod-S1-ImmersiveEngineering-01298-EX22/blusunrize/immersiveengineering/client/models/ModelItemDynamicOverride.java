// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import javax.annotation.Nonnull;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.client.model.BakedModelWrapper;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.client.model.ItemLayerModel;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.Optional;
import net.minecraftforge.common.model.TRSRTransformation;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class ModelItemDynamicOverride implements IBakedModel
{
    IBakedModel itemModel;
    ImmutableList<BakedQuad> quads;
    IBakedModel guiModel;
    public static final HashMap<String, IBakedModel> modelCache;
    static ItemOverrideList dynamicOverrides;
    
    public ModelItemDynamicOverride(final IBakedModel itemModel, @Nullable final List<ResourceLocation> textures) {
        this.itemModel = itemModel;
        if (textures != null) {
            final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
            final Optional<TRSRTransformation> transform = Optional.of(TRSRTransformation.identity());
            for (int i = 0; i < textures.size(); ++i) {
                builder.addAll((Iterable)ItemLayerModel.getQuadsForSprite(i, ClientUtils.getSprite(textures.get(i)), DefaultVertexFormats.field_176599_b, (Optional)transform));
            }
            this.quads = (ImmutableList<BakedQuad>)builder.build();
            this.guiModel = (IBakedModel)new BakedGuiItemModel(this);
        }
        else {
            this.guiModel = itemModel;
        }
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (this.quads != null && side == null) {
            return (List<BakedQuad>)this.quads;
        }
        return this.itemModel.func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        return this.itemModel.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.itemModel.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.itemModel.func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.itemModel.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.itemModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return ModelItemDynamicOverride.dynamicOverrides;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((cameraTransformType == ItemCameraTransforms.TransformType.GUI) ? this.guiModel : this, this.itemModel.handlePerspective(cameraTransformType).getRight());
    }
    
    static {
        modelCache = new HashMap<String, IBakedModel>();
        ModelItemDynamicOverride.dynamicOverrides = new ItemOverrideList(new ArrayList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof IEItemInterfaces.ITextureOverride) {
                    final IEItemInterfaces.ITextureOverride texOverride = (IEItemInterfaces.ITextureOverride)stack.func_77973_b();
                    final String key = texOverride.getModelCacheKey(stack);
                    if (key != null) {
                        IBakedModel model = ModelItemDynamicOverride.modelCache.get(key);
                        if (model == null) {
                            model = (IBakedModel)new ModelItemDynamicOverride((originalModel instanceof ModelItemDynamicOverride) ? ((ModelItemDynamicOverride)originalModel).itemModel : originalModel, texOverride.getTextures(stack, key));
                            ModelItemDynamicOverride.modelCache.put(key, model);
                        }
                        return model;
                    }
                }
                return originalModel;
            }
        };
    }
    
    public static class BakedGuiItemModel extends BakedModelWrapper<ModelItemDynamicOverride>
    {
        private final ImmutableList<BakedQuad> quads;
        
        public BakedGuiItemModel(final ModelItemDynamicOverride originalModel) {
            super((IBakedModel)originalModel);
            final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
            for (final BakedQuad quad : originalModel.quads) {
                if (quad.func_178210_d() == EnumFacing.SOUTH) {
                    builder.add((Object)quad);
                }
            }
            this.quads = (ImmutableList<BakedQuad>)builder.build();
        }
        
        @Nonnull
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            if (side == null) {
                return (List<BakedQuad>)this.quads;
            }
            return (List<BakedQuad>)ImmutableList.of();
        }
        
        @Nonnull
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(@Nonnull final ItemCameraTransforms.TransformType type) {
            return (Pair<? extends IBakedModel, Matrix4f>)((ModelItemDynamicOverride)this.originalModel).itemModel.handlePerspective(type);
        }
    }
}
