// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import javax.annotation.Nullable;
import forestry.core.gui.tooltips.ToolTip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.tooltips.IToolTipProvider;

@SideOnly(Side.CLIENT)
public abstract class Widget implements IToolTipProvider
{
    protected final WidgetManager manager;
    protected final int xPos;
    protected final int yPos;
    protected int width;
    protected int height;
    
    public Widget(final WidgetManager manager, final int xPos, final int yPos) {
        this.width = 16;
        this.height = 16;
        this.manager = manager;
        this.xPos = xPos;
        this.yPos = yPos;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public int getX() {
        return this.xPos;
    }
    
    public int getY() {
        return this.yPos;
    }
    
    public abstract void draw(final int p0, final int p1);
    
    public void update(final int mouseX, final int mouseY) {
    }
    
    @Nullable
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        return null;
    }
    
    @Override
    public boolean isToolTipVisible() {
        return true;
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return mouseX >= this.xPos && mouseX <= this.xPos + this.width && mouseY >= this.yPos && mouseY <= this.yPos + this.height;
    }
    
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
    }
    
    public boolean handleMouseRelease(final int mouseX, final int mouseY, final int eventType) {
        return false;
    }
    
    public void handleMouseMove(final int mouseX, final int mouseY, final int mouseButton, final long time) {
    }
}
