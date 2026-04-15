// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

public class TextWidget extends ScalableWidget
{
    private String text;
    private Alignment alignment;
    
    public TextWidget(final Class<? extends GuiScreen> location, final float horizontalAnchor, final float verticalAnchor, final ClickAction onClick, final HoverAction onHover, final int x, final int y, final int scaledOffsetX, final int scaledOffsetY, final String url, final String tooltip, final String text, final Alignment alignment, final boolean noGuiScale, final double scale) {
        super(WidgetType.TEXT, location, horizontalAnchor, verticalAnchor, onClick, onHover, x, y, scaledOffsetX, scaledOffsetY, url, tooltip, noGuiScale, scale);
        this.text = text;
        this.alignment = alignment;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Alignment getAlignment() {
        return this.alignment;
    }
    
    @Override
    public int getW() {
        return Minecraft.func_71410_x().field_71466_p.func_78256_a(this.text);
    }
    
    @Override
    public int getH() {
        return 10;
    }
    
    @Override
    public int getScaledOffsetX() {
        int pos = super.getScaledOffsetX();
        if (this.alignment == Alignment.RIGHT) {
            pos -= Minecraft.func_71410_x().field_71466_p.func_78256_a(this.text);
        }
        else if (this.alignment == Alignment.CENTER) {
            pos -= Minecraft.func_71410_x().field_71466_p.func_78256_a(this.text) / 2;
        }
        return pos;
    }
}
