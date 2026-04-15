// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import net.minecraft.client.gui.GuiScreen;

public class ScalableWidget extends Widget
{
    private double scale;
    private int scaledOffsetX;
    private int scaledOffsetY;
    private boolean noGuiScale;
    
    public ScalableWidget(final WidgetType type, final Class<? extends GuiScreen> location, final float horizontalAnchor, final float verticalAnchor, final ClickAction onClick, final HoverAction onHover, final int x, final int y, final int scaledOffsetX, final int scaledOffsetY, final String url, final String tooltip, final boolean noGuiScale, final double scale) {
        super(type, location, horizontalAnchor, verticalAnchor, onClick, onHover, x, y, url, tooltip);
        this.scale = scale;
        this.scaledOffsetX = scaledOffsetX;
        this.scaledOffsetY = scaledOffsetY;
        this.noGuiScale = noGuiScale;
    }
    
    public double getScale() {
        return this.scale;
    }
    
    public int getScaledOffsetX() {
        return this.scaledOffsetX;
    }
    
    public int getScaledOffsetY() {
        return this.scaledOffsetY;
    }
    
    public boolean isNoGuiScale() {
        return this.noGuiScale;
    }
    
    @Override
    public int getBoxX(final int width, final double guiScale) {
        final int originX = this.getX(width);
        final double combinedScale = this.getScale() / (this.isNoGuiScale() ? guiScale : 1.0);
        return (int)(originX + this.getScaledOffsetX() * combinedScale);
    }
    
    @Override
    public int getBoxY(final int height, final double guiScale) {
        final int originY = this.getY(height);
        final double combinedScale = this.getScale() / (this.isNoGuiScale() ? guiScale : 1.0);
        return (int)(originY + this.getScaledOffsetY() * combinedScale);
    }
    
    @Override
    public int getBoxW(final double guiScale) {
        final double combinedScale = this.getScale() / (this.isNoGuiScale() ? guiScale : 1.0);
        return (int)(this.getW() * combinedScale);
    }
    
    @Override
    public int getBoxH(final double guiScale) {
        final double combinedScale = this.getScale() / (this.isNoGuiScale() ? guiScale : 1.0);
        return (int)(this.getH() * combinedScale);
    }
}
