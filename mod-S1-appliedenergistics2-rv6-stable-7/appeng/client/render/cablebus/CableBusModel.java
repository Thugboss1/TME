// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import net.minecraftforge.common.model.TRSRTransformation;
import appeng.core.AELog;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import appeng.api.util.AEColor;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import appeng.core.features.registries.PartModels;
import net.minecraftforge.client.model.IModel;

public class CableBusModel implements IModel
{
    private final PartModels partModels;
    
    public CableBusModel(final PartModels partModels) {
        this.partModels = partModels;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        this.partModels.setInitialized(true);
        return this.partModels.getModels();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableList.builder().addAll((Iterable)CableBuilder.getTextures()).build();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final Map<ResourceLocation, IBakedModel> partModels = this.loadPartModels(state, format, bakedTextureGetter);
        final CableBuilder cableBuilder = new CableBuilder(format, bakedTextureGetter);
        final FacadeBuilder facadeBuilder = new FacadeBuilder();
        final TextureAtlasSprite particleTexture = cableBuilder.getCoreTexture(CableCoreType.GLASS, AEColor.TRANSPARENT);
        return (IBakedModel)new CableBusBakedModel(cableBuilder, facadeBuilder, partModels, particleTexture);
    }
    
    private Map<ResourceLocation, IBakedModel> loadPartModels(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final ImmutableMap.Builder<ResourceLocation, IBakedModel> result = (ImmutableMap.Builder<ResourceLocation, IBakedModel>)ImmutableMap.builder();
        for (final ResourceLocation location : this.partModels.getModels()) {
            final IModel model = this.tryLoadPartModel(location);
            final IBakedModel bakedModel = model.bake(state, format, (Function)bakedTextureGetter);
            result.put((Object)location, (Object)bakedModel);
        }
        return (Map<ResourceLocation, IBakedModel>)result.build();
    }
    
    private IModel tryLoadPartModel(final ResourceLocation location) {
        try {
            return ModelLoaderRegistry.getModel(location);
        }
        catch (final Exception e) {
            AELog.error(e, "Unable to load part model " + location);
            return ModelLoaderRegistry.getMissingModel();
        }
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
}
