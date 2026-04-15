// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import net.minecraft.client.renderer.GlStateManager;
import forestry.core.gui.Drawable;

public class WidgetSlider extends Widget
{
    private final Drawable texture;
    private int xOffset;
    private int yOffset;
    
    public WidgetSlider(final WidgetManager manager, final int xPos, final int yPos, final Drawable texture) {
        super(manager, xPos, yPos);
        this.texture = texture;
        this.width = texture.uWidth;
        this.height = texture.vHeight;
    }
    
    public void setOffset(final int xOffset, final int yOffset) {
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }
    
    public int getXOffset() {
        return this.xOffset;
    }
    
    public int getYOffset() {
        return this.yOffset;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.texture.draw(startX + this.xPos + this.xOffset, startY + this.yPos + this.yOffset);
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        final int xPos = this.xPos + this.xOffset;
        final int yPos = this.yPos + this.yOffset;
        return mouseX >= xPos && mouseX <= xPos + this.width && mouseY >= yPos && mouseY <= yPos + this.height;
    }
}
