// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.texture;

import slimeknights.tconstruct.library.client.RenderUtil;
import net.minecraft.util.ResourceLocation;

public class GuiOutlineTexture extends ExtraUtilityTexture
{
    public GuiOutlineTexture(final ResourceLocation baseTexture, final String spriteName) {
        super(baseTexture, spriteName);
    }
    
    @Override
    protected int colorPixel(final int pixel, final int pxCoord) {
        if (this.trans[pxCoord]) {
            return pixel;
        }
        if (this.edge[pxCoord]) {
            return RenderUtil.compose(50, 50, 50, 255);
        }
        return 0;
    }
}
