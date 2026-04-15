// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import net.minecraft.client.gui.GuiScreen;

public abstract class WidgetBuilder
{
    protected Class<? extends GuiScreen> location;
    protected float horizontalAnchor;
    protected float verticalAnchor;
    protected ClickAction onClick;
    protected HoverAction onHover;
    protected int x;
    protected int y;
    protected String url;
    protected String tooltip;
    
    public WidgetBuilder() {
        this.onClick = ClickAction.NOTHING;
        this.onHover = HoverAction.NOTHING;
    }
    
    public void setLocation(final Class<? extends GuiScreen> location) {
        this.location = location;
    }
    
    public void setHorizontalAnchor(final float horizontalAnchor) {
        this.horizontalAnchor = horizontalAnchor;
    }
    
    public void setVerticalAnchor(final float verticalAnchor) {
        this.verticalAnchor = verticalAnchor;
    }
    
    public void setOnClick(final ClickAction onClick) {
        this.onClick = onClick;
    }
    
    public void setOnHover(final HoverAction onHover) {
        this.onHover = onHover;
    }
    
    public void setX(final int x) {
        this.x = x;
    }
    
    public void setY(final int y) {
        this.y = y;
    }
    
    public void setUrl(final String url) {
        this.url = url;
    }
    
    public void setTooltip(final String tooltip) {
        this.tooltip = tooltip;
    }
    
    public boolean validate() {
        return this.location != null && (this.onHover != HoverAction.TOOLTIP || this.tooltip != null) && (this.onClick != ClickAction.URL || this.url != null);
    }
    
    public abstract Widget build();
}
