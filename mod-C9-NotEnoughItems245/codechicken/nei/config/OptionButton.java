// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import java.util.List;
import codechicken.nei.LayoutManager;
import codechicken.lib.gui.GuiDraw;
import java.awt.Rectangle;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.util.ResourceLocation;

public abstract class OptionButton extends Option
{
    protected static ResourceLocation guiTex;
    public final String prefix;
    public final String text;
    public final String tooltip;
    private boolean isEnabled;
    
    public OptionButton(final String name, final String prefix, final String text, final String tooltip) {
        super(name);
        this.isEnabled = true;
        this.prefix = prefix;
        this.text = text;
        this.tooltip = tooltip;
    }
    
    public OptionButton(final String prefix, final String text, final String tooltip) {
        this(text, prefix, text, tooltip);
    }
    
    public OptionButton(final String name) {
        this(null, name, name + ".tip");
    }
    
    public boolean isEnabled() {
        return this.isEnabled;
    }
    
    public void setEnabled(final boolean b) {
        this.isEnabled = b;
    }
    
    @Override
    public void draw(final int mx, final int my, final float frame) {
        TextureUtils.changeTexture(OptionButton.guiTex);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.drawPrefix();
        this.drawButton(mx, my);
    }
    
    public Rectangle buttonSize() {
        if (this.getPrefix() == null) {
            return new Rectangle(0, 0, this.slot.slotWidth(), 20);
        }
        final int width = Math.max(60, GuiDraw.getStringWidth(this.getButtonText()));
        return new Rectangle(this.slot.slotWidth() - width, 0, width, 20);
    }
    
    public String getPrefix() {
        if (this.prefix == null) {
            return null;
        }
        final String s = this.translateN(this.prefix, new Object[0]);
        if (s.equals(this.namespaced(this.prefix))) {
            return null;
        }
        return s;
    }
    
    public String getButtonText() {
        return this.translateN(this.name, new Object[0]);
    }
    
    public String getTooltip() {
        if (this.tooltip == null) {
            return null;
        }
        final String s = this.translateN(this.tooltip, new Object[0]);
        if (s.equals(this.namespaced(this.tooltip))) {
            return null;
        }
        return s;
    }
    
    public void drawPrefix() {
        if (this.getPrefix() != null) {
            GuiDraw.drawString(this.getPrefix(), 10, 6, -1);
        }
    }
    
    public void drawButton(final int mx, final int my) {
        final Rectangle b = this.buttonSize();
        LayoutManager.drawButtonBackground(b.x, b.y, b.width, b.height, true, this.getButtonTex(mx, my));
        GuiDraw.drawStringC(this.getButtonText(), b.x, b.y, b.width, b.height, this.getTextColour(mx, my));
    }
    
    public int getButtonTex(final int mx, final int my) {
        return this.isEnabled() ? (this.pointInside(mx, my) ? 2 : 1) : 0;
    }
    
    public int getTextColour(final int mx, final int my) {
        return this.isEnabled() ? (this.pointInside(mx, my) ? -96 : -2039584) : -6250336;
    }
    
    public boolean pointInside(final int mx, final int my) {
        return this.buttonSize().contains(mx, my);
    }
    
    @Override
    public void mouseClicked(final int x, final int y, final int button) {
        if (this.isEnabled() && this.pointInside(x, y) && this.onClick(button)) {
            playClickSound();
        }
    }
    
    public boolean onClick(final int button) {
        return false;
    }
    
    @Override
    public List<String> handleTooltip(final int mx, final int my, final List<String> currenttip) {
        if (this.getTooltip() != null) {
            currenttip.add(this.getTooltip());
        }
        return currenttip;
    }
    
    static {
        OptionButton.guiTex = new ResourceLocation("textures/gui/widgets.png");
    }
}
