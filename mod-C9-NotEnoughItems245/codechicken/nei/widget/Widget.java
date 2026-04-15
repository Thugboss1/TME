// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import java.util.List;
import net.minecraft.item.ItemStack;
import codechicken.lib.vec.Rectangle4i;

public abstract class Widget
{
    public int x;
    public int y;
    public int z;
    public int w;
    public int h;
    
    public abstract void draw(final int p0, final int p1);
    
    public void postDraw(final int mx, final int my) {
    }
    
    public boolean handleClick(final int mx, final int my, final int button) {
        return true;
    }
    
    public void onGuiClick(final int mx, final int my) {
    }
    
    public void mouseUp(final int mx, final int my, final int button) {
    }
    
    public boolean handleKeyPress(final int keyID, final char keyChar) {
        return false;
    }
    
    public void lastKeyTyped(final int keyID, final char keyChar) {
    }
    
    public boolean handleClickExt(final int mx, final int my, final int button) {
        return false;
    }
    
    public boolean onMouseWheel(final int i, final int mx, final int my) {
        return false;
    }
    
    public void update() {
    }
    
    public Rectangle4i bounds() {
        return new Rectangle4i(this.x, this.y, this.w, this.h);
    }
    
    public boolean contains(final int px, final int py) {
        return this.bounds().contains(px, py);
    }
    
    public ItemStack getStackMouseOver(final int mx, final int my) {
        return ItemStack.field_190927_a;
    }
    
    public void mouseDragged(final int mx, final int my, final int button, final long heldTime) {
    }
    
    public void handleTooltip(final int mx, final int my, final List<String> tooltip) {
    }
    
    public void loseFocus() {
    }
    
    public void gainFocus() {
    }
}
