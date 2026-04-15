// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.forgemodel;

import codechicken.lib.model.bakedmodels.PerspectiveAwareMultiModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import java.util.List;
import codechicken.lib.model.bakedmodels.ModelProperties;
import net.minecraftforge.client.model.IModel;

public class CCMultiModel implements IModel
{
    private final IModel base;
    private final ModelProperties baseProperties;
    private final List<IModel> subModels;
    
    public CCMultiModel(final IModel base, final ModelProperties baseProperties, final List<IModel> subModels) {
        this.base = base;
        this.baseProperties = baseProperties;
        this.subModels = subModels;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        final List<ResourceLocation> deps = new ArrayList<ResourceLocation>();
        if (this.base != null) {
            deps.addAll(this.base.getDependencies());
        }
        for (final IModel subModel : this.subModels) {
            deps.addAll(subModel.getDependencies());
        }
        return deps;
    }
    
    public Collection<ResourceLocation> getTextures() {
        final List<ResourceLocation> deps = new ArrayList<ResourceLocation>();
        if (this.base != null) {
            deps.addAll(this.base.getTextures());
        }
        for (final IModel subModel : this.subModels) {
            deps.addAll(subModel.getTextures());
        }
        return deps;
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        IBakedModel baseBakedModel = null;
        if (this.base != null) {
            baseBakedModel = this.base.bake(state, format, (Function)bakedTextureGetter);
        }
        final List<IBakedModel> subBakedModels = new ArrayList<IBakedModel>();
        for (final IModel subModel : this.subModels) {
            final IBakedModel bakedSubModel = subModel.bake(subModel.getDefaultState(), format, (Function)bakedTextureGetter);
            subBakedModels.add(bakedSubModel);
        }
        return (IBakedModel)new PerspectiveAwareMultiModel(baseBakedModel, subBakedModels, new ModelProperties.PerspectiveProperties(state, this.baseProperties));
    }
    
    public IModelState getDefaultState() {
        return this.base.getDefaultState();
    }
}
