// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import com.google.common.base.Throwables;
import java.util.ArrayList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.WeightedBakedModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.client.model.MultiModelState;
import net.minecraftforge.common.model.TRSRTransformation;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.block.model.VariantList;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.Variant;
import java.util.List;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.IModel;

@SideOnly(Side.CLIENT)
public class SimpleModel implements IModel
{
    private static final ModelResourceLocation MISSING;
    private final List<Variant> variants;
    private final ImmutableList<ResourceLocation> locations;
    private final ImmutableSet<ResourceLocation> textures;
    private final ImmutableList<IModel> models;
    private final IModelState defaultState;
    
    public SimpleModel(final List<ResourceLocation> locations, final List<IModel> models, final List<Variant> variants, final IModelState defaultState) {
        this.variants = variants;
        this.locations = (ImmutableList<ResourceLocation>)ImmutableList.copyOf((Collection)locations);
        this.models = (ImmutableList<IModel>)ImmutableList.copyOf((Collection)models);
        this.defaultState = defaultState;
        final ImmutableSet.Builder<ResourceLocation> texturesBuilder = (ImmutableSet.Builder<ResourceLocation>)ImmutableSet.builder();
        for (final IModel model : models) {
            texturesBuilder.addAll((Iterable)model.getTextures());
        }
        this.textures = (ImmutableSet<ResourceLocation>)texturesBuilder.build();
    }
    
    public SimpleModel(final ResourceLocation parent, final VariantList variants) throws Exception {
        this.variants = variants.func_188114_a();
        final ImmutableList.Builder<Pair<IModel, IModelState>> builder = (ImmutableList.Builder<Pair<IModel, IModelState>>)ImmutableList.builder();
        final ImmutableList.Builder<IModel> modelsBuilder = (ImmutableList.Builder<IModel>)ImmutableList.builder();
        final ImmutableList.Builder<ResourceLocation> locationsBuilder = (ImmutableList.Builder<ResourceLocation>)ImmutableList.builder();
        final ImmutableSet.Builder<ResourceLocation> texturesBuilder = (ImmutableSet.Builder<ResourceLocation>)ImmutableSet.builder();
        for (final Variant variant : this.variants) {
            final ResourceLocation loc = variant.func_188046_a();
            locationsBuilder.add((Object)loc);
            IModel model;
            if (loc.equals((Object)SimpleModel.MISSING)) {
                model = ModelLoaderRegistry.getMissingModel();
            }
            else {
                model = ModelLoaderRegistry.getModel(loc);
            }
            model = variant.process(model);
            for (final ResourceLocation location : model.getDependencies()) {
                ModelLoaderRegistry.getModelOrMissing(location);
            }
            texturesBuilder.addAll((Iterable)model.getTextures());
            modelsBuilder.add((Object)model);
            builder.add((Object)Pair.of((Object)model, (Object)variant.getState()));
        }
        if (this.variants.size() == 0) {
            final IModel missing = ModelLoaderRegistry.getMissingModel();
            modelsBuilder.add((Object)missing);
            builder.add((Object)Pair.of((Object)missing, (Object)TRSRTransformation.identity()));
        }
        this.defaultState = (IModelState)new MultiModelState(builder.build());
        this.locations = (ImmutableList<ResourceLocation>)locationsBuilder.build();
        this.models = (ImmutableList<IModel>)modelsBuilder.build();
        this.textures = (ImmutableSet<ResourceLocation>)texturesBuilder.build();
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)ImmutableList.copyOf((Collection)this.locations);
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableSet.copyOf((Collection)this.textures);
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        if (this.variants.size() == 1) {
            final IModel model = (IModel)this.models.get(0);
            return model.bake(MultiModelState.getPartState(state, model, 0), format, (Function)bakedTextureGetter);
        }
        final WeightedBakedModel.Builder builder = new WeightedBakedModel.Builder();
        for (int i = 0; i < this.variants.size(); ++i) {
            final IModel model2 = (IModel)this.models.get(i);
            builder.func_177677_a(model2.bake(MultiModelState.getPartState(state, model2, i), format, (Function)bakedTextureGetter), this.variants.get(i).func_188047_d());
        }
        return (IBakedModel)builder.func_177676_a();
    }
    
    public IModelState getDefaultState() {
        return this.defaultState;
    }
    
    public IModel retexture(final ImmutableMap<String, String> textures) {
        final List<ResourceLocation> locations = new ArrayList<ResourceLocation>();
        final List<IModel> models = new ArrayList<IModel>();
        final ImmutableList.Builder<Pair<IModel, IModelState>> builder = (ImmutableList.Builder<Pair<IModel, IModelState>>)ImmutableList.builder();
        for (final Variant variant : this.variants) {
            final ResourceLocation loc = variant.func_188046_a();
            locations.add(loc);
            IModel model;
            if (loc.equals((Object)SimpleModel.MISSING)) {
                model = ModelLoaderRegistry.getMissingModel();
            }
            else {
                try {
                    model = ModelLoaderRegistry.getModel(loc);
                }
                catch (final Exception e) {
                    Throwables.throwIfUnchecked((Throwable)e);
                    throw new RuntimeException(e);
                }
            }
            model = variant.process(model);
            for (final ResourceLocation location : model.getDependencies()) {
                ModelLoaderRegistry.getModelOrMissing(location);
            }
            model = model.retexture((ImmutableMap)textures);
            models.add(model);
            builder.add((Object)Pair.of((Object)model, (Object)variant.getState()));
        }
        if (models.isEmpty()) {
            final IModel missing = ModelLoaderRegistry.getMissingModel();
            models.add(missing);
            builder.add((Object)Pair.of((Object)missing, (Object)TRSRTransformation.identity()));
        }
        return (IModel)new SimpleModel(locations, models, this.variants, (IModelState)new MultiModelState(builder.build()));
    }
    
    static {
        MISSING = new ModelResourceLocation("builtin/missing", "missing");
    }
}
