// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import forestry.core.gui.GuiForestry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class WidgetManager
{
    public final GuiForestry gui;
    public final Minecraft minecraft;
    protected final List<Widget> widgets;
    
    public WidgetManager(final GuiForestry gui) {
        this.widgets = new ArrayList<Widget>();
        this.gui = gui;
        this.minecraft = Minecraft.func_71410_x();
    }
    
    public void add(final Widget slot) {
        this.widgets.add(slot);
    }
    
    public void remove(final Widget slot) {
        this.widgets.remove(slot);
    }
    
    public void clear() {
        this.widgets.clear();
    }
    
    public List<Widget> getWidgets() {
        return this.widgets;
    }
    
    @Nullable
    public Widget getAtPosition(final int mX, final int mY) {
        for (final Widget slot : this.widgets) {
            if (slot.isMouseOver(mX, mY)) {
                return slot;
            }
        }
        return null;
    }
    
    public void drawWidgets() {
        for (final Widget slot : this.widgets) {
            slot.draw(0, 0);
        }
    }
    
    public void updateWidgets(final int mouseX, final int mouseY) {
        for (final Widget slot : this.widgets) {
            slot.update(mouseX, mouseY);
        }
    }
    
    public void handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        final Widget slot = this.getAtPosition(mouseX - this.gui.getGuiLeft(), mouseY - this.gui.getGuiTop());
        if (slot != null) {
            slot.handleMouseClick(mouseX, mouseY, mouseButton);
        }
    }
    
    public boolean handleMouseRelease(final int mouseX, final int mouseY, final int eventType) {
        boolean hasToStop = false;
        for (final Widget slot : this.widgets) {
            hasToStop |= slot.handleMouseRelease(mouseX - this.gui.getGuiLeft(), mouseY - this.gui.getGuiTop(), eventType);
        }
        return hasToStop;
    }
    
    public void handleMouseMove(final int mouseX, final int mouseY, final int mouseButton, final long time) {
        for (final Widget slot : this.widgets) {
            slot.handleMouseMove(mouseX, mouseY, mouseButton, time);
        }
    }
}
