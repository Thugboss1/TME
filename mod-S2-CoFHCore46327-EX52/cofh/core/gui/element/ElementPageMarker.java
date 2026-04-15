// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.gui.GuiContainerCore;
import net.minecraft.util.ResourceLocation;

public class ElementPageMarker extends ElementBase
{
    public static final ResourceLocation DEFAULT_TEXTURE_TOP;
    public static final ResourceLocation DEFAULT_TEXTURE_BOTTOM;
    public static final int TOP = 0;
    public static final int BOTTOM = 1;
    public static final int INACTIVE = 0;
    public static final int ACTIVE = 1;
    public int side;
    public int style;
    
    public ElementPageMarker(final GuiContainerCore gui) {
        super(gui, 0, 0);
        this.side = 0;
        this.style = 1;
        this.texture = ElementPageMarker.DEFAULT_TEXTURE_TOP;
    }
    
    public ElementPageMarker(final GuiContainerCore gui, final int side) {
        super(gui, 0, 0);
        this.side = 0;
        this.style = 1;
        this.side = side;
        if (side == 1) {
            this.texture = ElementPageMarker.DEFAULT_TEXTURE_BOTTOM;
        }
        else {
            this.texture = ElementPageMarker.DEFAULT_TEXTURE_TOP;
        }
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
    }
    
    static {
        DEFAULT_TEXTURE_TOP = new ResourceLocation("cofh:textures/gui/elements/page_marker_top");
        DEFAULT_TEXTURE_BOTTOM = new ResourceLocation("cofh:textures/gui/elements/page_marker_bottom");
    }
}
