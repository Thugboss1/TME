// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay.bookmarks;

import java.util.Set;
import java.awt.Rectangle;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.Minecraft;
import mezz.jei.input.IShowsRecipeFocuses;

public interface ILeftAreaContent extends IShowsRecipeFocuses
{
    void drawScreen(final Minecraft p0, final int p1, final int p2, final float p3);
    
    void drawOnForeground(final GuiContainer p0, final int p1, final int p2);
    
    void drawTooltips(final Minecraft p0, final int p1, final int p2);
    
    void updateBounds(final Rectangle p0, final Set<Rectangle> p1);
    
    boolean handleMouseScrolled(final int p0, final int p1, final int p2);
    
    boolean handleMouseClicked(final int p0, final int p1, final int p2);
}
