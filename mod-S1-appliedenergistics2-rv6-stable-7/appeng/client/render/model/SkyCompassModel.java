// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import com.google.common.collect.ImmutableList;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collections;
import java.util.Collection;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class SkyCompassModel implements IModel
{
    private static final ResourceLocation MODEL_BASE;
    private static final ResourceLocation MODEL_POINTER;
    private static final List<ResourceLocation> DEPENDENCIES;
    
    public Collection<ResourceLocation> getDependencies() {
        return SkyCompassModel.DEPENDENCIES;
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        IModel baseModel;
        IModel pointerModel;
        try {
            baseModel = ModelLoaderRegistry.getModel(SkyCompassModel.MODEL_BASE);
            pointerModel = ModelLoaderRegistry.getModel(SkyCompassModel.MODEL_POINTER);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        final IBakedModel bakedBase = baseModel.bake(state, format, (Function)bakedTextureGetter);
        final IBakedModel bakedPointer = pointerModel.bake(state, format, (Function)bakedTextureGetter);
        return (IBakedModel)new SkyCompassBakedModel(bakedBase, bakedPointer);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2:block/sky_compass_base");
        MODEL_POINTER = new ResourceLocation("appliedenergistics2:block/sky_compass_pointer");
        DEPENDENCIES = (List)ImmutableList.of((Object)SkyCompassModel.MODEL_BASE, (Object)SkyCompassModel.MODEL_POINTER);
    }
}
