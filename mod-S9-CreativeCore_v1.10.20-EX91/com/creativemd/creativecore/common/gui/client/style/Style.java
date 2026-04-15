// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.client.style;

import com.creativemd.creativecore.common.gui.GuiControl;

public class Style
{
    public static Style liteStyle;
    public static Style liteStyleNoHighlight;
    public static Style emptyStyle;
    public static Style emptyStyleDisabled;
    public final String name;
    private DisplayStyle border;
    private DisplayStyle mouseOverBackground;
    private DisplayStyle background;
    private DisplayStyle face;
    private DisplayStyle disableEffect;
    
    public Style(final String name, final DisplayStyle border, final DisplayStyle background, final DisplayStyle mouseOverBackground, final DisplayStyle face, final DisplayStyle disableEffect) {
        this.name = name;
        this.border = border;
        this.background = background;
        this.mouseOverBackground = mouseOverBackground;
        this.face = face;
        this.disableEffect = disableEffect;
    }
    
    public DisplayStyle getBorder(final GuiControl control) {
        return (control != null) ? control.getBorderDisplay(this.border) : this.border;
    }
    
    public DisplayStyle getMouseOverBackground(final GuiControl control) {
        return this.mouseOverBackground;
    }
    
    public DisplayStyle getBackground(final GuiControl control) {
        if (control != null && control.hasMouseOverEffect() && control.isMouseOver()) {
            return this.mouseOverBackground;
        }
        return this.background;
    }
    
    public DisplayStyle getFace(final GuiControl control) {
        return this.face;
    }
    
    public DisplayStyle getDisableEffect(final GuiControl control) {
        return this.disableEffect;
    }
    
    static {
        Style.liteStyle = new Style("default", new ColoredDisplayStyle(0, 0, 0), new ColoredDisplayStyle(90, 90, 90), new ColoredDisplayStyle(100, 100, 100), new ColoredDisplayStyle(198, 198, 198), new ColoredDisplayStyle(0, 0, 0, 100));
        Style.liteStyleNoHighlight = new Style("defaultNoHigh", new ColoredDisplayStyle(0, 0, 0), new ColoredDisplayStyle(90, 90, 90), new ColoredDisplayStyle(90, 90, 90), new ColoredDisplayStyle(198, 198, 198), new ColoredDisplayStyle(0, 0, 0, 100));
        Style.emptyStyle = new Style("empty", DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay);
        Style.emptyStyleDisabled = new Style("emptyDisabled", DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay, DisplayStyle.emptyDisplay, new ColoredDisplayStyle(0, 0, 0, 100));
    }
}
