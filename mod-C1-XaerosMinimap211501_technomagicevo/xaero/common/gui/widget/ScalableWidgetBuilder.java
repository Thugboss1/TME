// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

public abstract class ScalableWidgetBuilder extends WidgetBuilder
{
    protected double scale;
    protected int scaledOffsetX;
    protected int scaledOffsetY;
    protected boolean noGuiScale;
    
    public ScalableWidgetBuilder() {
        this.scale = 1.0;
    }
    
    public void setScale(final double scale) {
        this.scale = scale;
    }
    
    public void setScaledOffsetX(final int scaledOffsetX) {
        this.scaledOffsetX = scaledOffsetX;
    }
    
    public void setScaledOffsetY(final int scaledOffsetY) {
        this.scaledOffsetY = scaledOffsetY;
    }
    
    public void setNoGuiScale(final boolean noGuiScale) {
        this.noGuiScale = noGuiScale;
    }
    
    @Override
    public boolean validate() {
        return super.validate() && this.scale != 0.0;
    }
}
