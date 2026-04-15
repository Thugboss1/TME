// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import java.util.List;
import forestry.api.gui.IGuiElement;
import forestry.core.gui.elements.layouts.PaneLayout;
import forestry.core.gui.elements.layouts.ElementGroup;
import forestry.core.gui.IGuiSizable;
import net.minecraft.client.gui.GuiScreen;

public class ElementManager<G extends GuiScreen & IGuiSizable>
{
    private final ElementGroup container;
    
    public ElementManager(final G gui) {
        this.container = new PaneLayout(0, 0);
    }
    
    public ElementGroup group() {
        return this.container;
    }
    
    public void add(final IGuiElement element) {
        this.container.add(element);
    }
    
    public void remove(final IGuiElement element) {
        this.container.remove(element);
    }
    
    public void clear() {
        this.container.clear();
    }
    
    public void draw(final int mouseX, final int mouseY) {
        this.container.draw(mouseX, mouseY);
    }
    
    public void init(final int guiLeft, final int guiTop) {
        this.container.setLocation(guiLeft, guiTop);
    }
    
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
    }
    
    public void mouseClickMove(final int mouseX, final int mouseY, final int mouseButton) {
    }
    
    public void mouseReleased(final int mouseX, final int mouseY, final int mouseButton) {
    }
    
    public boolean keyTyped(final char typedChar, final int keyCode) {
        return false;
    }
    
    public void drawTooltip(final int mouseX, final int mouseY) {
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        final int mX = mouseX - this.container.getX();
        final int mY = mouseY - this.container.getY();
        return this.getElements().stream().anyMatch(element -> element.isMouseOver(mX, mY));
    }
    
    public List<String> getTooltip(final int mouseX, final int mouseY) {
        return this.container.getTooltip(mouseX, mouseY);
    }
    
    public List<IGuiElement> getElements() {
        return this.container.getElements();
    }
}
