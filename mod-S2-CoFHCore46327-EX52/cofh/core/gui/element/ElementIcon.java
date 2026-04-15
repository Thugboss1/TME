// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.RenderHelper;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.GuiColor;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class ElementIcon extends ElementBase
{
    protected TextureAtlasSprite icon;
    protected GuiColor color;
    
    public ElementIcon(final GuiContainerCore gui, final int posX, final int posY, final TextureAtlasSprite icon) {
        super(gui, posX, posY);
        this.color = new GuiColor(-1);
        this.icon = icon;
    }
    
    public ElementIcon setColor(final Number color) {
        this.color = new GuiColor(color.intValue());
        return this;
    }
    
    public ElementIcon setIcon(final TextureAtlasSprite icon) {
        this.icon = icon;
        return this;
    }
    
    public int getColor() {
        return this.color.getColor();
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        if (this.icon != null) {
            RenderHelper.setBlockTextureSheet();
            GlStateManager.func_179131_c(this.color.getFloatR(), this.color.getFloatG(), this.color.getFloatB(), this.color.getFloatA());
            this.gui.drawColorIcon(this.icon, this.posX, this.posY);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
    }
}
