// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.smart;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableList;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.ArrayList;
import blusunrize.immersiveengineering.api.energy.wires.WireApi;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;

public class FeedthroughLoader implements ICustomModelLoader
{
    public static final String RESOURCE_LOCATION = "models/block/smartmodel/feedthrough";
    
    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
        FeedthroughModel.CACHE.invalidateAll();
    }
    
    public boolean accepts(@Nonnull final ResourceLocation modelLocation) {
        return modelLocation.func_110623_a().equals("models/block/smartmodel/feedthrough");
    }
    
    @Nonnull
    public IModel loadModel(@Nonnull final ResourceLocation modelLocation) {
        return (IModel)new FeedthroughModelRaw();
    }
    
    private class FeedthroughModelRaw implements IModel
    {
        @Nonnull
        public Collection<ResourceLocation> getDependencies() {
            return WireApi.INFOS.values().stream().map(i -> i.modelLoc).collect((Collector<? super Object, ?, Collection<ResourceLocation>>)Collectors.toCollection((Supplier<R>)ArrayList::new));
        }
        
        @Nonnull
        public Collection<ResourceLocation> getTextures() {
            return (Collection<ResourceLocation>)ImmutableList.of();
        }
        
        @Nonnull
        public IBakedModel bake(@Nonnull final IModelState state, @Nonnull final VertexFormat format, @Nonnull final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
            return (IBakedModel)new FeedthroughModel();
        }
    }
}
