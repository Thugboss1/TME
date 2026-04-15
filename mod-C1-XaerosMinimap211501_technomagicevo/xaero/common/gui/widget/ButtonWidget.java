// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import net.minecraft.client.gui.GuiScreen;

public class ButtonWidget extends Widget
{
    private String buttonText;
    private int buttonW;
    private int buttonH;
    
    public ButtonWidget(final Class<? extends GuiScreen> location, final float horizontalAnchor, final float verticalAnchor, final ClickAction onClick, final HoverAction onHover, final int x, final int y, final String url, final String tooltip, final String buttonText, final int buttonW, final int buttonH) {
        super(WidgetType.BUTTON, location, horizontalAnchor, verticalAnchor, onClick, onHover, x, y, url, tooltip);
        this.buttonText = buttonText;
        this.buttonW = buttonW;
        this.buttonH = buttonH;
    }
    
    public String getButtonText() {
        return this.buttonText;
    }
    
    @Override
    public int getW() {
        return this.buttonW;
    }
    
    @Override
    public int getH() {
        return this.buttonH;
    }
}
