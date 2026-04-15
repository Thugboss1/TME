// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery;

import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import java.util.Map;
import codechicken.lib.block.property.unlisted.UnlistedMapProperty;

public class BlockBakeryProperties
{
    @Deprecated
    public static final UnlistedMapProperty LAYER_FACE_SPRITE_MAP;
    
    static {
        (LAYER_FACE_SPRITE_MAP = new UnlistedMapProperty("layer_face_sprite")).setStringGenerator(map -> {
            final StringBuilder builder = new StringBuilder();
            map.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Map.Entry<BlockRenderLayer, Map<EnumFacing, TextureAtlasSprite>> layerEntry = iterator.next();
                builder.append(layerEntry.getKey().toString()).append(",");
                layerEntry.getValue().entrySet().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Map.Entry<EnumFacing, TextureAtlasSprite> faceSpriteEntry = iterator2.next();
                    builder.append(faceSpriteEntry.getKey()).append(",").append(faceSpriteEntry.getValue().func_94215_i()).append(",");
                }
            }
            return builder.toString();
        });
    }
}
