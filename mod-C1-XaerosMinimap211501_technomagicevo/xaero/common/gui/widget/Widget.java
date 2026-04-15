// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import xaero.common.graphics.CursorBox;
import net.minecraft.client.gui.GuiScreen;

public class Widget
{
    private WidgetType type;
    private Class<? extends GuiScreen> location;
    private float horizontalAnchor;
    private float verticalAnchor;
    private ClickAction onClick;
    private HoverAction onHover;
    private int x;
    private int y;
    private String url;
    private String tooltip;
    private CursorBox cursorBox;
    
    public Widget(final WidgetType type, final Class<? extends GuiScreen> location, final float horizontalAnchor, final float verticalAnchor, final ClickAction onClick, final HoverAction onHover, final int x, final int y, final String url, final String tooltip) {
        this.type = type;
        this.location = location;
        this.horizontalAnchor = horizontalAnchor;
        this.verticalAnchor = verticalAnchor;
        this.onClick = onClick;
        this.onHover = onHover;
        this.x = x;
        this.y = y;
        this.url = url;
        this.tooltip = tooltip;
        if (tooltip != null && !tooltip.isEmpty()) {
            this.cursorBox = new CursorBox(tooltip);
        }
    }
    
    public WidgetType getType() {
        return this.type;
    }
    
    public Class<? extends GuiScreen> getLocation() {
        return this.location;
    }
    
    public float getHorizontalAnchor() {
        return this.horizontalAnchor;
    }
    
    public float getVerticalAnchor() {
        return this.verticalAnchor;
    }
    
    public ClickAction getOnClick() {
        return this.onClick;
    }
    
    public HoverAction getOnHover() {
        return this.onHover;
    }
    
    public int getX(final int width) {
        return (int)(width * this.horizontalAnchor + this.x);
    }
    
    public int getY(final int height) {
        return (int)(height * this.verticalAnchor + this.y);
    }
    
    public int getW() {
        return 1;
    }
    
    public int getH() {
        return 1;
    }
    
    public int getBoxX(final int width, final double guiScale) {
        return this.getX(width);
    }
    
    public int getBoxY(final int height, final double guiScale) {
        return this.getX(height);
    }
    
    public int getBoxW(final double guiScale) {
        return this.getW();
    }
    
    public int getBoxH(final double guiScale) {
        return this.getH();
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public String getTooltip() {
        return this.tooltip;
    }
    
    public CursorBox getCursorBox() {
        return this.cursorBox;
    }
}
