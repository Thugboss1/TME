// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.tile.magic.PotionEnervatorTile;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;

public class PotionEnervatorInfoPiece extends BasicRenderedGuiPiece
{
    private PotionEnervatorTile tile;
    
    public PotionEnervatorInfoPiece(final PotionEnervatorTile tile, final int left, final int top, final int width, final int height, final ResourceLocation texture, final int textureX, final int textureY) {
        super(left, top, width, height, texture, textureX, textureY);
        this.tile = tile;
    }
}
