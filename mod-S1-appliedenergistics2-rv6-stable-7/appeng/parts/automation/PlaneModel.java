// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class PlaneModel implements IModel
{
    private final ResourceLocation frontTexture;
    private final ResourceLocation sidesTexture;
    private final ResourceLocation backTexture;
    private final PlaneConnections connections;
    
    public PlaneModel(final ResourceLocation frontTexture, final ResourceLocation sidesTexture, final ResourceLocation backTexture, final PlaneConnections connections) {
        this.frontTexture = frontTexture;
        this.sidesTexture = sidesTexture;
        this.backTexture = backTexture;
        this.connections = connections;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return Lists.newArrayList((Object[])new ResourceLocation[] { this.frontTexture, this.sidesTexture, this.backTexture });
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final TextureAtlasSprite frontSprite = bakedTextureGetter.apply(this.frontTexture);
        final TextureAtlasSprite sidesSprite = bakedTextureGetter.apply(this.sidesTexture);
        final TextureAtlasSprite backSprite = bakedTextureGetter.apply(this.backTexture);
        return (IBakedModel)new PlaneBakedModel(format, frontSprite, sidesSprite, backSprite, this.connections);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
}
