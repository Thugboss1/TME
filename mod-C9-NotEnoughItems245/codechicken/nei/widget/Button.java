// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import java.util.List;
import codechicken.nei.util.NEIClientUtils;
import codechicken.nei.LayoutManager;
import codechicken.lib.gui.GuiDraw;
import codechicken.lib.vec.Rectangle4i;

public abstract class Button extends Widget
{
    public String label;
    public Rectangle4i icon;
    public int state;
    
    public Button(final String s) {
        this.label = s;
    }
    
    public Button() {
        this.label = "";
    }
    
    public int contentWidth() {
        return (this.getRenderIcon() == null) ? GuiDraw.getStringWidth(this.label) : this.getRenderIcon().w;
    }
    
    @Override
    public void draw(final int mousex, final int mousey) {
        LayoutManager.getLayoutStyle().drawButton(this, mousex, mousey);
    }
    
    @Override
    public boolean handleClick(final int mx, final int my, final int button) {
        if ((button == 1 || button == 0) && this.onButtonPress(button == 1)) {
            NEIClientUtils.playClickSound();
        }
        return true;
    }
    
    public abstract boolean onButtonPress(final boolean p0);
    
    public Rectangle4i getRenderIcon() {
        return this.icon;
    }
    
    @Override
    public void handleTooltip(final int mx, final int my, final List<String> tooltip) {
        if (!this.contains(mx, my)) {
            return;
        }
        final String tip = this.getButtonTip();
        if (tip != null) {
            tooltip.add(tip);
        }
    }
    
    public String getButtonTip() {
        return null;
    }
    
    public String getRenderLabel() {
        return this.label;
    }
}
