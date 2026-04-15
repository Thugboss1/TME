// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class P2PTunnelFrequencyModel implements IModel
{
    private static final ResourceLocation TEXTURE;
    
    public Collection<ResourceLocation> getTextures() {
        return Collections.singletonList(P2PTunnelFrequencyModel.TEXTURE);
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        try {
            final TextureAtlasSprite texture = bakedTextureGetter.apply(P2PTunnelFrequencyModel.TEXTURE);
            return (IBakedModel)new P2PTunnelFrequencyBakedModel(format, texture);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("appliedenergistics2", "parts/p2p_tunnel_frequency");
    }
}
