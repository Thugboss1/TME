// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.qnb;

import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class QnbFormedModel implements IModel
{
    private static final ResourceLocation MODEL_RING;
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)ImmutableList.of((Object)QnbFormedModel.MODEL_RING);
    }
    
    public Collection<ResourceLocation> getTextures() {
        return QnbFormedBakedModel.getRequiredTextures();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final IBakedModel ringModel = this.getBaseModel(QnbFormedModel.MODEL_RING, state, format, bakedTextureGetter);
        return (IBakedModel)new QnbFormedBakedModel(format, ringModel, bakedTextureGetter);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    private IBakedModel getBaseModel(final ResourceLocation model, final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        try {
            return ModelLoaderRegistry.getModel(model).bake(state, format, (Function)bakedTextureGetter);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        MODEL_RING = new ResourceLocation("appliedenergistics2", "block/qnb/ring");
    }
}
