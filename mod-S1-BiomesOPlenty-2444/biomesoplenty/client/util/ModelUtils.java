// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.util;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import com.google.common.base.Function;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.client.model.IModel;

public class ModelUtils
{
    public static IBakedModel[] generateModelsForTextures(final IModel model, final TextureAtlasSprite[] textures) {
        final IBakedModel[] output = new IBakedModel[textures.length];
        for (int i = 0; i < output.length; ++i) {
            final TextureAtlasSprite texture = textures[i];
            final Function<ResourceLocation, TextureAtlasSprite> textureGetter = (Function<ResourceLocation, TextureAtlasSprite>)new Function<ResourceLocation, TextureAtlasSprite>() {
                public TextureAtlasSprite apply(final ResourceLocation location) {
                    return texture;
                }
            };
            output[i] = model.bake(model.getDefaultState(), DefaultVertexFormats.field_176599_b, (java.util.function.Function)textureGetter);
        }
        return output;
    }
}
