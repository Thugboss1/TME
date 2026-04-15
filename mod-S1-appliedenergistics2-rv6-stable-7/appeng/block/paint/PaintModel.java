// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.paint;

import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;

class PaintModel implements IModel
{
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return PaintBakedModel.getRequiredTextures();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return (IBakedModel)new PaintBakedModel(format, bakedTextureGetter);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
}
