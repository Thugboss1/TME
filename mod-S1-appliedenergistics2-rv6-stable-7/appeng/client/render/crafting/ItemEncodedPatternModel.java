// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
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

class ItemEncodedPatternModel implements IModel
{
    private static final ResourceLocation BASE_MODEL;
    
    public Collection<ResourceLocation> getDependencies() {
        return Collections.singletonList(ItemEncodedPatternModel.BASE_MODEL);
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        IBakedModel baseModel;
        try {
            baseModel = ModelLoaderRegistry.getModel(ItemEncodedPatternModel.BASE_MODEL).bake(state, format, (Function)bakedTextureGetter);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)PerspectiveMapWrapper.getTransforms(state);
        return (IBakedModel)new ItemEncodedPatternBakedModel(baseModel, transforms);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    static {
        BASE_MODEL = new ResourceLocation("appliedenergistics2", "item/encoded_pattern");
    }
}
