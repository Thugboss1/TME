// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableSet;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;

public class GlassModel implements IModel
{
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)Collections.emptySet();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableSet.builder().add((Object[])new ResourceLocation[] { GlassBakedModel.TEXTURE_A, GlassBakedModel.TEXTURE_B, GlassBakedModel.TEXTURE_C, GlassBakedModel.TEXTURE_D }).add((Object[])GlassBakedModel.TEXTURES_FRAME).build();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return (IBakedModel)new GlassBakedModel(format, bakedTextureGetter);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
}
