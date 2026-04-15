// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

public class TextWidgetBuilder extends ScalableWidgetBuilder
{
    private String text;
    private Alignment alignment;
    
    public TextWidgetBuilder() {
        this.alignment = Alignment.LEFT;
    }
    
    public void setText(final String text) {
        this.text = text;
    }
    
    public void setAlignment(final Alignment alignment) {
        this.alignment = alignment;
    }
    
    @Override
    public boolean validate() {
        return super.validate() && this.text != null && this.alignment != null;
    }
    
    @Override
    public Widget build() {
        return new TextWidget(this.location, this.horizontalAnchor, this.verticalAnchor, this.onClick, this.onHover, this.x, this.y, this.scaledOffsetX, this.scaledOffsetY, this.url, this.tooltip, this.text, this.alignment, this.noGuiScale, this.scale);
    }
}
