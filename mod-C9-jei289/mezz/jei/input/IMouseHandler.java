// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

public interface IMouseHandler
{
    boolean isMouseOver(final int p0, final int p1);
    
    boolean handleMouseClicked(final int p0, final int p1, final int p2);
    
    boolean handleMouseScrolled(final int p0, final int p1, final int p2);
}
