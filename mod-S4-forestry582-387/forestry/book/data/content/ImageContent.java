// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.content;

import forestry.api.gui.GuiElementAlignment;
import forestry.core.gui.elements.DrawableElement;
import forestry.api.gui.IGuiElement;
import javax.annotation.Nullable;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.Drawable;
import forestry.api.book.BookContent;

@SideOnly(Side.CLIENT)
public class ImageContent extends BookContent<Drawable>
{
    private int width;
    private int height;
    private boolean center;
    
    @Override
    public Class<? extends Drawable> getDataClass() {
        return Drawable.class;
    }
    
    @Override
    public boolean addElements(final IElementGroup page, final IGuiElementFactory factory, @Nullable final BookContent previous, @Nullable final IGuiElement previousElement, final int pageHeight) {
        if (this.data == null) {
            return false;
        }
        if (this.center) {
            page.pane(page.getWidth(), pageHeight - page.getHeight()).add(new DrawableElement(0, 0, this.width, this.height, (Drawable)this.data)).setAlign(GuiElementAlignment.MIDDLE_CENTER);
        }
        else {
            page.add(new DrawableElement(0, 0, this.width, this.height, (Drawable)this.data)).setAlign(GuiElementAlignment.TOP_CENTER);
        }
        return true;
    }
}
