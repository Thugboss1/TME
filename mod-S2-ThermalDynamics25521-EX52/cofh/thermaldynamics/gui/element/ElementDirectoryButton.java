// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.element;

import java.util.List;
import cofh.core.gui.GuiContainerCore;
import cofh.thermaldynamics.gui.client.DirectoryEntry;
import cofh.thermaldynamics.gui.client.GuiTransport;
import cofh.core.gui.element.ElementButton;

public class ElementDirectoryButton extends ElementButton
{
    final int index;
    final GuiTransport gui;
    DirectoryEntry entry;
    
    public ElementDirectoryButton(final int index, final GuiTransport gui, final int posX, final int posY, final int sizeX, final int sizeY, final int sheetX, final int sheetY, final int hoverX, final int hoverY, final String texture) {
        super((GuiContainerCore)gui, posX, posY, sizeX, sizeY, sheetX, sheetY, hoverX, hoverY, texture);
        this.index = index;
        this.gui = gui;
    }
    
    public ElementDirectoryButton(final int i, final GuiTransport gui, final int x0, final int y0) {
        this(i, gui, x0, y0 + i * 23, 155, 22, 0, 204, 0, 226, "thermaldynamics:textures/gui/transport.png");
    }
    
    public void setEntry(final DirectoryEntry entry) {
        this.entry = entry;
    }
    
    public boolean isVisible() {
        return super.isVisible() && this.entry != null;
    }
    
    public void onClick() {
        if (this.entry != null) {
            this.gui.goToDest(this.entry);
        }
    }
    
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        super.drawBackground(mouseX, mouseY, gameTicks);
    }
    
    public void drawForeground(final int mouseX, final int mouseY) {
        super.drawForeground(mouseX, mouseY);
        if (this.entry == null) {
            return;
        }
        final String text = this.getFontRenderer().func_78269_a(this.entry.getName(), this.sizeX - this.sizeY - 4);
        this.getFontRenderer().func_175063_a(text, (float)(this.posX + this.sizeY + 4), (float)(this.posY + (this.sizeY - 8) / 2), this.getTextColor(mouseX, mouseY));
        if (!this.entry.icon.func_190926_b()) {
            this.gui.drawItemStack(this.entry.icon, this.posX + 3, this.posY + 3, false, (String)null);
        }
    }
    
    protected int getTextColor(final int mouseX, final int mouseY) {
        if (!this.isEnabled()) {
            return -6250336;
        }
        if (this.intersectsWith(mouseX, mouseY)) {
            return 16777120;
        }
        return 14737632;
    }
    
    public void setPosX(final int x0) {
        this.posX = x0;
    }
    
    public void addTooltip(final List<String> list) {
        list.add(this.entry.getName());
        list.add(String.format("x: %d", this.entry.x));
        list.add(String.format("y: %d", this.entry.y));
        list.add(String.format("z: %d", this.entry.z));
    }
}
