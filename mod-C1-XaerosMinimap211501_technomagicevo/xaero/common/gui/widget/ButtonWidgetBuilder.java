// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

public class ButtonWidgetBuilder extends WidgetBuilder
{
    protected String buttonText;
    protected int buttonW;
    protected int buttonH;
    
    public void setButtonText(final String buttonText) {
        this.buttonText = buttonText;
    }
    
    public void setButtonW(final int buttonW) {
        this.buttonW = buttonW;
    }
    
    public void setButtonH(final int buttonH) {
        this.buttonH = buttonH;
    }
    
    @Override
    public boolean validate() {
        return super.validate() && this.buttonText != null && this.buttonW > 0 && this.buttonH > 0;
    }
    
    @Override
    public Widget build() {
        return new ButtonWidget(this.location, this.horizontalAnchor, this.verticalAnchor, this.onClick, this.onHover, this.x, this.y, this.url, this.tooltip, this.buttonText, this.buttonW, this.buttonH);
    }
}
