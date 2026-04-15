// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections.client;

import pl.asie.foamfix.util.FoamUtils;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.List;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraftforge.client.model.animation.ModelBlockAnimation;

public class VanillaModelWrapperInject
{
    private ModelBlockAnimation animation;
    
    private IBakedModel bakeNormal(final ModelBlock model, final IModelState perState, final IModelState modelState, final List<TRSRTransformation> newTransforms, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter, final boolean uvLocked) {
        final IBakedModel bakedModel = this.bakeNormal_foamfix_old(model, perState, modelState, newTransforms, format, bakedTextureGetter, uvLocked);
        if (bakedModel instanceof PerspectiveMapWrapper) {
            if (this.animation != null) {
                if (!this.animation.getClips().isEmpty()) {
                    return bakedModel;
                }
            }
            try {
                return (IBakedModel)new PerspectiveMapWrapper(FoamUtils.PMW_GET_PARENT.invokeExact((PerspectiveMapWrapper)bakedModel), perState);
            }
            catch (final Throwable t) {
                t.printStackTrace();
                return bakedModel;
            }
        }
        return bakedModel;
    }
    
    private IBakedModel bakeNormal_foamfix_old(final ModelBlock model, final IModelState perState, final IModelState modelState, final List<TRSRTransformation> newTransforms, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter, final boolean uvLocked) {
        return null;
    }
}
