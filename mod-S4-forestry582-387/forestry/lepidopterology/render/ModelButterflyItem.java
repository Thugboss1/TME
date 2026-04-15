// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.render;

import com.google.common.base.Preconditions;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.genetics.IChromosomeType;
import forestry.core.genetics.Genome;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import forestry.core.models.TRSRBakedModel;
import net.minecraftforge.client.model.ModelStateComposition;
import net.minecraftforge.client.model.SimpleModelState;
import forestry.core.utils.ModelUtil;
import java.util.function.Function;
import net.minecraftforge.common.model.IModelState;
import forestry.core.models.DefaultTextureGetter;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.client.renderer.block.model.IBakedModel;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import com.google.common.cache.Cache;
import javax.annotation.Nullable;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.models.BlankModel;

@SideOnly(Side.CLIENT)
public class ModelButterflyItem extends BlankModel
{
    @Nullable
    private static IModel modelButterfly;
    private static final Cache<IAlleleButterflySpecies, IBakedModel> cache;
    
    public static void onModelBake(final ModelBakeEvent event) {
        ModelButterflyItem.modelButterfly = null;
        ModelButterflyItem.cache.invalidateAll();
    }
    
    @Override
    protected ItemOverrideList createOverrides() {
        return new ButterflyItemOverrideList();
    }
    
    private IBakedModel bakeModel(final IAlleleButterflySpecies species, final float size) {
        final ImmutableMap<String, String> textures = (ImmutableMap<String, String>)ImmutableMap.of((Object)"butterfly", (Object)species.getItemTexture());
        if (ModelButterflyItem.modelButterfly == null) {
            try {
                ModelButterflyItem.modelButterfly = ModelLoaderRegistry.getModel(new ResourceLocation("forestry", "item/butterfly_ge"));
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
        }
        final IModel model = ModelButterflyItem.modelButterfly.retexture((ImmutableMap)textures);
        final IBakedModel bakedModel = model.bake((IModelState)ModelRotation.X0_Y0, DefaultVertexFormats.field_176599_b, (Function)DefaultTextureGetter.INSTANCE);
        final float scale = 0.0625f;
        IModelState state = (IModelState)ModelUtil.loadModelState(new ResourceLocation("forestry", "models/item/butterfly_ge"));
        state = (IModelState)new ModelStateComposition(state, (IModelState)new SimpleModelState((ImmutableMap)getTransformations(size)));
        return (IBakedModel)new PerspectiveMapWrapper((IBakedModel)new TRSRBakedModel(bakedModel, -0.03125f, 0.25f - size * 0.37f, -0.03125f + size * scale, size * 1.4f), state);
    }
    
    private static ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> getTransformations(final float size) {
        final float scale = 0.0625f;
        final ImmutableMap.Builder<ItemCameraTransforms.TransformType, TRSRTransformation> builder = (ImmutableMap.Builder<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.builder();
        builder.put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)new TRSRTransformation(new Vector3f(scale * 0.5f, scale - size / 0.75f * scale, scale * 1.25f), (Quat4f)null, (Vector3f)null, (Quat4f)null));
        builder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)new TRSRTransformation(new Vector3f(0.0f, scale - size / 1.0f * scale, 0.0f), (Quat4f)null, (Vector3f)null, (Quat4f)null));
        builder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)new TRSRTransformation(new Vector3f(0.0f, scale - size / 1.0f * scale, 0.0f), (Quat4f)null, (Vector3f)null, (Quat4f)null));
        return (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)builder.build();
    }
    
    static {
        cache = CacheBuilder.newBuilder().expireAfterAccess(1L, TimeUnit.MINUTES).build();
    }
    
    private class ButterflyItemOverrideList extends ItemOverrideList
    {
        public ButterflyItemOverrideList() {
            super((List)Collections.emptyList());
        }
        
        public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
            final IAlleleButterflySpecies species = Genome.getAllele(stack, (IChromosomeType)EnumButterflyChromosome.SPECIES, true, (Class<? extends IAlleleButterflySpecies>)IAlleleButterflySpecies.class);
            final IAlleleFloat size = Genome.getAllele(stack, (IChromosomeType)EnumButterflyChromosome.SIZE, true, (Class<? extends IAlleleFloat>)IAlleleFloat.class);
            Preconditions.checkNotNull((Object)species);
            Preconditions.checkNotNull((Object)size);
            IBakedModel bakedModel = (IBakedModel)ModelButterflyItem.cache.getIfPresent((Object)species);
            if (bakedModel == null) {
                bakedModel = ModelButterflyItem.this.bakeModel(species, size.getValue());
                ModelButterflyItem.cache.put((Object)species, (Object)bakedModel);
            }
            return bakedModel;
        }
    }
}
