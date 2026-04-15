// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import java.io.IOException;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.init.CoreTextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.gui.GuiContainerCore;
import java.util.List;

public abstract class TabScrolledText extends TabBase
{
    protected List<String> myText;
    protected int firstLine;
    protected int maxFirstLine;
    protected int numLines;
    protected boolean scrollable;
    
    public TabScrolledText(final GuiContainerCore gui, final int side, final String infoString) {
        super(gui, side);
        this.firstLine = 0;
        this.scrollable = false;
        this.maxHeight = 92;
        this.myText = this.getFontRenderer().func_78271_c(infoString, this.maxWidth - 16);
        this.numLines = Math.min(this.myText.size(), (this.maxHeight - 24) / this.getFontRenderer().field_78288_b);
        this.maxFirstLine = this.myText.size() - this.numLines;
        this.scrollable = (this.maxFirstLine > 0);
    }
    
    public abstract TextureAtlasSprite getIcon();
    
    public abstract String getTitle();
    
    @Override
    protected void drawForeground() {
        this.drawTabIcon(this.getIcon());
        if (!this.isFullyOpened()) {
            return;
        }
        if (this.scrollable) {
            if (this.firstLine > 0) {
                this.gui.drawIcon(CoreTextures.ICON_ARROW_UP, this.sideOffset() + this.maxWidth - 20, 16);
            }
            else {
                this.gui.drawIcon(CoreTextures.ICON_ARROW_UP_INACTIVE, this.sideOffset() + this.maxWidth - 20, 16);
            }
            if (this.firstLine < this.maxFirstLine) {
                this.gui.drawIcon(CoreTextures.ICON_ARROW_DOWN, this.sideOffset() + this.maxWidth - 20, 76);
            }
            else {
                this.gui.drawIcon(CoreTextures.ICON_ARROW_DOWN_INACTIVE, this.sideOffset() + this.maxWidth - 20, 76);
            }
        }
        this.getFontRenderer().func_175063_a(this.getTitle(), (float)(this.sideOffset() + 18), 6.0f, this.headerColor);
        for (int i = this.firstLine; i < this.firstLine + this.numLines; ++i) {
            this.getFontRenderer().func_78276_b((String)this.myText.get(i), this.sideOffset() + 2, 20 + (i - this.firstLine) * this.getFontRenderer().field_78288_b, this.textColor);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (!this.isFullyOpened()) {
            list.add(this.getTitle());
        }
    }
    
    @Override
    public boolean onMousePressed(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        final int shiftedMouseX = mouseX - this.posX();
        final int shiftedMouseY = mouseY - this.posY;
        if (!this.isFullyOpened()) {
            return false;
        }
        if (!this.scrollable || shiftedMouseY < 16 || shiftedMouseX < 108) {
            return super.onMousePressed(mouseX, mouseY, mouseButton);
        }
        if (shiftedMouseY < 52) {
            this.firstLine = MathHelper.clamp(this.firstLine - 1, 0, this.maxFirstLine);
        }
        else {
            this.firstLine = MathHelper.clamp(this.firstLine + 1, 0, this.maxFirstLine);
        }
        return true;
    }
    
    @Override
    public boolean onMouseWheel(final int mouseX, final int mouseY, final int movement) {
        if (!this.isFullyOpened()) {
            return false;
        }
        if (movement > 0) {
            this.firstLine = MathHelper.clamp(this.firstLine - 1, 0, this.maxFirstLine);
            return true;
        }
        if (movement < 0) {
            this.firstLine = MathHelper.clamp(this.firstLine + 1, 0, this.maxFirstLine);
            return true;
        }
        return false;
    }
}
