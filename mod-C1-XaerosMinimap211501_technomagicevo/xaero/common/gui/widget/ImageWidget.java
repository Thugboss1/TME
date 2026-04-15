// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import net.minecraft.client.gui.GuiScreen;

public class ImageWidget extends ScalableWidget
{
    private String imageId;
    private int imageW;
    private int imageH;
    private int glTexture;
    
    public ImageWidget(final Class<? extends GuiScreen> location, final float horizontalAnchor, final float verticalAnchor, final ClickAction onClick, final HoverAction onHover, final int x, final int y, final int scaledOffsetX, final int scaledOffsetY, final String url, final String tooltip, final double scale, final String imageId, final int imageW, final int imageH, final int glTexture, final boolean noGuiScale) {
        super(WidgetType.IMAGE, location, horizontalAnchor, verticalAnchor, onClick, onHover, x, y, scaledOffsetX, scaledOffsetY, url, tooltip, noGuiScale, scale);
        this.imageId = imageId;
        this.imageW = imageW;
        this.imageH = imageH;
        this.glTexture = glTexture;
    }
    
    public String getImageId() {
        return this.imageId;
    }
    
    public int getImageW() {
        return this.imageW;
    }
    
    public int getImageH() {
        return this.imageH;
    }
    
    public int getGlTexture() {
        return this.glTexture;
    }
    
    @Override
    public int getW() {
        return this.imageW;
    }
    
    @Override
    public int getH() {
        return this.imageH;
    }
}
