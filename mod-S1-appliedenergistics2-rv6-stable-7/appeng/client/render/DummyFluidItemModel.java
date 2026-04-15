// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collections;
import java.util.Collection;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class DummyFluidItemModel implements IModel
{
    private static final ResourceLocation MODEL_BASE;
    private IModel baseModel;
    
    public DummyFluidItemModel() {
        this.baseModel = null;
    }
    
    private IModel getBaseModel() {
        if (this.baseModel == null) {
            try {
                this.baseModel = ModelLoaderRegistry.getModel(DummyFluidItemModel.MODEL_BASE);
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
        }
        return this.baseModel;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final IBakedModel bakedBaseModel = this.getBaseModel().bake(state, format, (Function)bakedTextureGetter);
        return (IBakedModel)new DummyFluidDispatcherBakedModel(bakedBaseModel, format, bakedTextureGetter);
    }
    
    public IModelState getDefaultState() {
        return this.getBaseModel().getDefaultState();
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "item/dummy_fluid_item_base");
    }
}
