// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class BiometricCardModel implements IModel
{
    private static final ResourceLocation MODEL_BASE;
    private static final ResourceLocation TEXTURE;
    
    public Collection<ResourceLocation> getDependencies() {
        return Collections.singletonList(BiometricCardModel.MODEL_BASE);
    }
    
    public Collection<ResourceLocation> getTextures() {
        return Collections.singletonList(BiometricCardModel.TEXTURE);
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final TextureAtlasSprite texture = bakedTextureGetter.apply(BiometricCardModel.TEXTURE);
        final IBakedModel baseModel = this.getBaseModel(state, format, bakedTextureGetter);
        return (IBakedModel)new BiometricCardBakedModel(format, baseModel, texture);
    }
    
    private IBakedModel getBaseModel(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        try {
            return ModelLoaderRegistry.getModel(BiometricCardModel.MODEL_BASE).bake(state, format, (Function)bakedTextureGetter);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "item/biometric_card");
        TEXTURE = new ResourceLocation("appliedenergistics2", "items/biometric_card_hash");
    }
}
