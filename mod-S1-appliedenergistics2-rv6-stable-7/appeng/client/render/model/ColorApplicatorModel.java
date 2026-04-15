// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class ColorApplicatorModel implements IModel
{
    private static final ResourceLocation MODEL_BASE;
    private static final ResourceLocation TEXTURE_DARK;
    private static final ResourceLocation TEXTURE_MEDIUM;
    private static final ResourceLocation TEXTURE_BRIGHT;
    
    public Collection<ResourceLocation> getDependencies() {
        return Collections.singletonList(ColorApplicatorModel.MODEL_BASE);
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableList.of((Object)ColorApplicatorModel.TEXTURE_DARK, (Object)ColorApplicatorModel.TEXTURE_MEDIUM, (Object)ColorApplicatorModel.TEXTURE_BRIGHT);
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final IBakedModel baseModel = this.getBaseModel(state, format, bakedTextureGetter);
        final TextureAtlasSprite texDark = bakedTextureGetter.apply(ColorApplicatorModel.TEXTURE_DARK);
        final TextureAtlasSprite texMedium = bakedTextureGetter.apply(ColorApplicatorModel.TEXTURE_MEDIUM);
        final TextureAtlasSprite texBright = bakedTextureGetter.apply(ColorApplicatorModel.TEXTURE_BRIGHT);
        final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> map = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)PerspectiveMapWrapper.getTransforms(state);
        return (IBakedModel)new ColorApplicatorBakedModel(baseModel, map, texDark, texMedium, texBright);
    }
    
    private IBakedModel getBaseModel(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        try {
            return ModelLoaderRegistry.getModel(ColorApplicatorModel.MODEL_BASE).bake(state, format, (Function)bakedTextureGetter);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "item/color_applicator_colored");
        TEXTURE_DARK = new ResourceLocation("appliedenergistics2", "items/color_applicator_tip_dark");
        TEXTURE_MEDIUM = new ResourceLocation("appliedenergistics2", "items/color_applicator_tip_medium");
        TEXTURE_BRIGHT = new ResourceLocation("appliedenergistics2", "items/color_applicator_tip_bright");
    }
}
