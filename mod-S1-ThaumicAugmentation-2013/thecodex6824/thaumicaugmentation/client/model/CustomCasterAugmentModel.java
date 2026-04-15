// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.concurrent.ExecutionException;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import thecodex6824.thaumicaugmentation.common.capability.AugmentCasterCustom;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import java.util.Collections;
import java.util.Collection;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.client.model.IModel;

public class CustomCasterAugmentModel implements IModel
{
    private static final ImmutableList<ResourceLocation> DEPS;
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)CustomCasterAugmentModel.DEPS;
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final IModel base = ModelLoaderRegistry.getModelOrLogError((ResourceLocation)CustomCasterAugmentModel.DEPS.get(0), "Could not get base item model (?)");
        final IBakedModel baseBaked = base.bake(base.getDefaultState(), DefaultVertexFormats.field_176599_b, ModelLoader.defaultTextureGetter());
        return (IBakedModel)new BakedModel(baseBaked);
    }
    
    static {
        DEPS = ImmutableList.of((Object)new ResourceLocation("thaumcraft", "item/enchanted_placeholder"));
    }
    
    public static class Loader implements ICustomModelLoader
    {
        public boolean accepts(final ResourceLocation loc) {
            return loc.func_110624_b().equals("ta_special") && loc.func_110623_a().equals("custom_caster_augment");
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
            return (IModel)new CustomCasterAugmentModel();
        }
        
        public void func_110549_a(final IResourceManager resourceManager) {
        }
    }
    
    public static class BakedModel implements IBakedModel
    {
        private static final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> TRANSFORMS;
        protected IBakedModel wrappedFallback;
        protected Cache<Integer, IBakedModel> cache;
        protected ItemOverrideList handler;
        
        private static TRSRTransformation create(final float tx, final float ty, final float tz, final float ax, final float ay, final float az, final float s) {
            return TRSRTransformation.blockCenterToCorner(new TRSRTransformation(new Vector3f(tx / 16.0f, ty / 16.0f, tz / 16.0f), TRSRTransformation.quatFromXYZDegrees(new Vector3f(ax, ay, az)), new Vector3f(s, s, s), (Quat4f)null));
        }
        
        private static int hashStack(final AugmentCasterCustom aug) {
            return 31 * CasterAugmentBuilder.getStrengthProviderIDString(aug.getStrengthProvider()).hashCode() + CasterAugmentBuilder.getEffectProviderIDString(aug.getEffectProvider()).hashCode();
        }
        
        private IBakedModel buildModel(final AugmentCasterCustom aug, final World world, final EntityLivingBase entity) {
            if (aug.getStrengthProvider().func_190926_b() && aug.getEffectProvider().func_190926_b()) {
                return this.wrappedFallback;
            }
            final ImmutableList.Builder<BakedQuad> quads = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
            for (final BakedQuad quad : Minecraft.func_71410_x().func_175599_af().func_184393_a(aug.getStrengthProvider(), world, entity).func_188616_a((IBlockState)null, (EnumFacing)null, (world != null) ? world.field_73012_v.nextLong() : 0L)) {
                quads.add((Object)new BakedQuad(quad.func_178209_a(), 0, quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat()));
            }
            for (final BakedQuad quad : Minecraft.func_71410_x().func_175599_af().func_184393_a(aug.getEffectProvider(), world, entity).func_188616_a((IBlockState)null, (EnumFacing)null, (world != null) ? world.field_73012_v.nextLong() : 0L)) {
                quads.add((Object)new BakedQuad(quad.func_178209_a(), 1, quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat()));
            }
            return (IBakedModel)new CustomBakedModel((List<BakedQuad>)quads.build(), BakedModel.TRANSFORMS);
        }
        
        protected BakedModel(final IBakedModel wrappedModel) {
            this.handler = new ItemOverrideList((List)ImmutableList.of()) {
                public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                    try {
                        final AugmentCasterCustom aug = (AugmentCasterCustom)stack.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
                        return (IBakedModel)BakedModel.this.cache.get((Object)hashStack(aug), () -> BakedModel.this.buildModel(aug, world, entity));
                    }
                    catch (final ExecutionException ex) {
                        return BakedModel.this.wrappedFallback;
                    }
                }
            };
            this.wrappedFallback = wrappedModel;
            this.cache = (Cache<Integer, IBakedModel>)CacheBuilder.newBuilder().expireAfterAccess(300L, TimeUnit.SECONDS).build();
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
            return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)BakedModel.TRANSFORMS, cameraTransformType);
        }
        
        static {
            TRANSFORMS = ImmutableMap.builder().put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)create(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f)).put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)create(0.0f, 13.0f, 7.0f, 0.0f, 180.0f, 0.0f, 1.0f)).put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)create(0.0f, 3.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.55f)).put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)create(0.0f, 3.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.55f)).put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)create(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f)).put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)create(1.13f, 3.2f, 1.13f, 0.0f, 90.0f, -25.0f, 0.68f)).put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)create(0.0f, 0.0f, 0.0f, 0.0f, 180.0f, 0.0f, 1.0f)).build();
        }
    }
}
