// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.spatial;

import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Map;
import java.util.EnumMap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;

class SpatialPylonModel implements IModel
{
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return Arrays.stream(SpatialPylonTextureType.values()).map((Function<? super SpatialPylonTextureType, ?>)SpatialPylonModel::getTexturePath).collect((Collector<? super Object, ?, Collection<ResourceLocation>>)Collectors.toList());
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final Map<SpatialPylonTextureType, TextureAtlasSprite> textures = new EnumMap<SpatialPylonTextureType, TextureAtlasSprite>(SpatialPylonTextureType.class);
        for (final SpatialPylonTextureType type : SpatialPylonTextureType.values()) {
            final ResourceLocation loc = getTexturePath(type);
            textures.put(type, bakedTextureGetter.apply(loc));
        }
        return (IBakedModel)new SpatialPylonBakedModel(format, textures);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    private static ResourceLocation getTexturePath(final SpatialPylonTextureType type) {
        return new ResourceLocation("appliedenergistics2", "blocks/spatial_pylon/" + type.name().toLowerCase());
    }
}
