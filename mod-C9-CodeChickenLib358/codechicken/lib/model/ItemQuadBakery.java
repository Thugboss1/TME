// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model;

import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Collection;
import net.minecraftforge.client.model.ItemLayerModel;
import java.util.Optional;
import java.util.LinkedList;
import codechicken.lib.util.LambdaUtils;
import codechicken.lib.util.ArrayUtils;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.util.TransformUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.List;

public class ItemQuadBakery
{
    public static List<BakedQuad> bakeItem(final List<TextureAtlasSprite> sprites) {
        return bakeItem(sprites, DefaultVertexFormats.field_176599_b, (IModelState)TransformUtils.DEFAULT_ITEM);
    }
    
    public static List<BakedQuad> bakeItem(final List<TextureAtlasSprite> sprites, final IModelState state) {
        return bakeItem(sprites, DefaultVertexFormats.field_176599_b, state);
    }
    
    public static List<BakedQuad> bakeItem(final List<TextureAtlasSprite> sprites, final VertexFormat format) {
        return bakeItem(sprites, format, (IModelState)TransformUtils.DEFAULT_ITEM);
    }
    
    public static List<BakedQuad> bakeItem(final List<TextureAtlasSprite> sprites, final VertexFormat format, final IModelState state) {
        return bakeItem(format, state, (TextureAtlasSprite[])sprites.toArray(new TextureAtlasSprite[0]));
    }
    
    public static List<BakedQuad> bakeItem(final TextureAtlasSprite... sprites) {
        return bakeItem((IModelState)TransformUtils.DEFAULT_ITEM, sprites);
    }
    
    public static List<BakedQuad> bakeItem(final IModelState state, final TextureAtlasSprite... sprites) {
        return bakeItem(DefaultVertexFormats.field_176599_b, state, sprites);
    }
    
    public static List<BakedQuad> bakeItem(final VertexFormat format, final TextureAtlasSprite... sprites) {
        return bakeItem(format, (IModelState)TransformUtils.DEFAULT_ITEM, sprites);
    }
    
    public static List<BakedQuad> bakeItem(final VertexFormat format, final IModelState state, final TextureAtlasSprite... sprites) {
        LambdaUtils.checkArgument(sprites, "Sprites must not be Null or empty!", ArrayUtils::isNullOrContainsNull);
        final List<BakedQuad> quads = new LinkedList<BakedQuad>();
        final Optional<TRSRTransformation> transform = state.apply((Optional)Optional.empty());
        for (int i = 0; i < sprites.length; ++i) {
            final TextureAtlasSprite sprite = sprites[i];
            quads.addAll((Collection<? extends BakedQuad>)ItemLayerModel.getQuadsForSprite(i, sprite, format, (Optional)transform));
        }
        return quads;
    }
}
