// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import net.minecraft.util.ResourceLocation;
import java.awt.Color;
import forestry.api.arboriculture.EnumLeafType;
import forestry.api.arboriculture.ILeafSpriteProvider;

public class SpriteProviderLeaves implements ILeafSpriteProvider
{
    private final TextureLeaves leafTexture;
    private final int color;
    private final int colorPollinated;
    
    public SpriteProviderLeaves(final EnumLeafType leafType, final Color color, final Color colorPollinated) {
        this.leafTexture = TextureLeaves.get(leafType);
        this.color = color.getRGB();
        this.colorPollinated = colorPollinated.getRGB();
    }
    
    @Override
    public int getColor(final boolean pollinated) {
        if (pollinated) {
            return this.colorPollinated;
        }
        return this.color;
    }
    
    @Override
    public ResourceLocation getSprite(final boolean pollinated, final boolean fancy) {
        return this.leafTexture.getSprite(pollinated, fancy);
    }
}
