// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.common.property.IUnlistedProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Map;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.SimpleModelState;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableList;
import vazkii.botania.api.BotaniaAPIClient;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.IModel;

public class SpecialFlowerModel implements IModel
{
    private static final ModelResourceLocation MISSING;
    private final ModelResourceLocation baseModel;
    private final ImmutableMap<String, ModelResourceLocation> blockModels;
    private final ImmutableMap<String, ModelResourceLocation> itemModels;
    
    private SpecialFlowerModel(final ModelResourceLocation baseModel, final ImmutableMap<String, ModelResourceLocation> blockModels, final ImmutableMap<String, ModelResourceLocation> itemModels) {
        this.baseModel = baseModel;
        this.blockModels = blockModels;
        this.itemModels = itemModels;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        final ImmutableSet.Builder<ResourceLocation> builder = (ImmutableSet.Builder<ResourceLocation>)ImmutableSet.builder();
        if (!SpecialFlowerModel.MISSING.equals((Object)this.baseModel)) {
            builder.add((Object)this.baseModel);
        }
        builder.addAll((Iterable)this.blockModels.values());
        builder.addAll((Iterable)this.itemModels.values());
        builder.addAll((Iterable)BotaniaAPIClient.getRegisteredIslandTypeModels().values());
        return (Collection<ResourceLocation>)builder.build();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableList.of();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)PerspectiveMapWrapper.getTransforms(state);
        final IModelState transformState = (IModelState)new SimpleModelState((ImmutableMap)transforms);
        final IBakedModel baseModelBaked = ModelLoaderRegistry.getModelOrMissing((ResourceLocation)this.baseModel).bake(transformState, DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter());
        final ImmutableMap.Builder<String, IBakedModel> bakedBlockBuilder = (ImmutableMap.Builder<String, IBakedModel>)ImmutableMap.builder();
        for (final Map.Entry<String, ModelResourceLocation> e : this.blockModels.entrySet()) {
            final IModel model = ModelLoaderRegistry.getModelOrMissing((ResourceLocation)e.getValue());
            if (model != ModelLoaderRegistry.getMissingModel()) {
                bakedBlockBuilder.put((Object)e.getKey(), (Object)model.bake(transformState, DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter()));
            }
        }
        final ImmutableMap.Builder<String, IBakedModel> bakedItemBuilder = (ImmutableMap.Builder<String, IBakedModel>)ImmutableMap.builder();
        for (final Map.Entry<String, ModelResourceLocation> e2 : this.itemModels.entrySet()) {
            final IModel model2 = ModelLoaderRegistry.getModelOrMissing((ResourceLocation)e2.getValue());
            if (model2 != ModelLoaderRegistry.getMissingModel()) {
                bakedItemBuilder.put((Object)e2.getKey(), (Object)model2.bake(transformState, DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter()));
            }
        }
        return (IBakedModel)new SpecialFlowerBakedModel(baseModelBaked, (ImmutableMap<String, IBakedModel>)bakedBlockBuilder.build(), (ImmutableMap<String, IBakedModel>)bakedItemBuilder.build(), transforms);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    public IModel process(final ImmutableMap<String, String> customData) {
        ModelResourceLocation base = this.baseModel;
        if (customData.containsKey((Object)"base")) {
            base = new ModelResourceLocation(((String)customData.get((Object)"base")).substring(1, ((String)customData.get((Object)"base")).length() - 1));
        }
        final ImmutableMap<String, ModelResourceLocation> blockModels = (ImmutableMap<String, ModelResourceLocation>)ImmutableMap.copyOf((Map)BotaniaAPIClient.getRegisteredSubtileBlockModels());
        final ImmutableMap<String, ModelResourceLocation> itemModels = (ImmutableMap<String, ModelResourceLocation>)ImmutableMap.copyOf((Map)BotaniaAPIClient.getRegisteredSubtileItemModels());
        return (IModel)new SpecialFlowerModel(base, blockModels, itemModels);
    }
    
    static {
        MISSING = new ModelResourceLocation("builtin/missing", "missing");
    }
    
    public enum Loader implements ICustomModelLoader
    {
        INSTANCE {
            public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
            }
            
            public boolean accepts(final ResourceLocation modelLocation) {
                return modelLocation.func_110624_b().equals("botania_special") && (modelLocation.func_110623_a().equals("specialflower") || modelLocation.func_110623_a().equals("models/block/specialflower") || modelLocation.func_110623_a().equals("models/item/specialflower"));
            }
            
            public IModel loadModel(final ResourceLocation modelLocation) {
                return (IModel)new SpecialFlowerModel(new ModelResourceLocation("builtin/missing", "missing"), ImmutableMap.of(), ImmutableMap.of(), null);
            }
        };
    }
    
    private static class SpecialFlowerBakedModel implements IBakedModel
    {
        private final IBakedModel baseModel;
        private final ImmutableMap<String, IBakedModel> bakedBlockModels;
        private final ImmutableMap<String, IBakedModel> bakedItemModels;
        private final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
        private final ItemStack roseFallback;
        private final ItemOverrideList itemHandler;
        
        SpecialFlowerBakedModel(final IBakedModel baseModel, final ImmutableMap<String, IBakedModel> bakedBlockModels, final ImmutableMap<String, IBakedModel> bakedItemModels, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> cameraTransforms) {
            this.roseFallback = new ItemStack((Block)Blocks.field_150328_O);
            this.itemHandler = new ItemOverrideList((List)ImmutableList.of()) {
                @Nonnull
                public IBakedModel handleItemState(@Nonnull final IBakedModel original, final ItemStack stack, final World world, final EntityLivingBase living) {
                    IBakedModel model = (IBakedModel)SpecialFlowerBakedModel.this.bakedItemModels.get((Object)ItemBlockSpecialFlower.getType(stack));
                    if (model == null) {
                        model = (IBakedModel)SpecialFlowerBakedModel.this.bakedBlockModels.get((Object)ItemBlockSpecialFlower.getType(stack));
                    }
                    if (model == null) {
                        model = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(SpecialFlowerBakedModel.this.roseFallback);
                    }
                    return model;
                }
            };
            this.baseModel = baseModel;
            this.bakedBlockModels = bakedBlockModels;
            this.bakedItemModels = bakedItemModels;
            this.transforms = cameraTransforms;
        }
        
        @Nonnull
        public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing face, final long rand) {
            final IExtendedBlockState extendedState = (IExtendedBlockState)state;
            final String subtileId = (String)extendedState.getValue((IUnlistedProperty)BotaniaStateProps.SUBTILE_ID);
            IBakedModel model = (IBakedModel)this.bakedBlockModels.get((Object)((subtileId == null) ? "" : subtileId));
            if (model == null) {
                model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178126_b().func_174951_a();
            }
            return model.func_188616_a(state, face, rand);
        }
        
        @Nonnull
        public ItemOverrideList func_188617_f() {
            return this.itemHandler;
        }
        
        public boolean func_177555_b() {
            return this.baseModel.func_177555_b();
        }
        
        public boolean func_177556_c() {
            return this.baseModel.func_177556_c();
        }
        
        public boolean func_188618_c() {
            return this.baseModel.func_188618_c();
        }
        
        @Nonnull
        public TextureAtlasSprite func_177554_e() {
            return this.baseModel.func_177554_e();
        }
        
        @Nonnull
        public ItemCameraTransforms func_177552_f() {
            return this.baseModel.func_177552_f();
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, cameraTransformType);
        }
    }
}
