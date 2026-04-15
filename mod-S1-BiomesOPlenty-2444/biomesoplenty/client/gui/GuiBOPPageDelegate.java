// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.gui;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;

public abstract class GuiBOPPageDelegate extends GuiSlot
{
    public final int pageNumber;
    
    public GuiBOPPageDelegate(final int width, final int height, final int top, final int bottom, final int slotHeight, final int pageNumber) {
        super(Minecraft.func_71410_x(), width, height, top, bottom, slotHeight);
        this.pageNumber = pageNumber;
    }
    
    public abstract void setup();
    
    public abstract void setVisible(final boolean p0);
    
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseEvent) {
    }
    
    public void mouseReleased(final int mouseX, final int mouseY, final int state) {
    }
    
    public void keyTyped(final char typedChar, final int keyCode) {
    }
    
    public Gui getFocusedGuiElement() {
        return null;
    }
    
    public Gui getGui(final int fieldId) {
        return null;
    }
}
