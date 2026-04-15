// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.pages;

import forestry.api.book.BookContent;
import java.util.List;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import forestry.core.gui.elements.GuiElementFactory;
import forestry.core.gui.elements.layouts.VerticalLayout;
import java.util.ArrayList;
import forestry.api.gui.IGuiElement;
import java.util.Collection;
import forestry.api.book.IBookEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.IBookPageFactory;

@SideOnly(Side.CLIENT)
public class JsonPageFactory implements IBookPageFactory
{
    public static final String NAME = "json";
    public static final JsonPageFactory INSTANCE;
    
    private JsonPageFactory() {
    }
    
    @Override
    public Collection<IGuiElement> load(final IBookEntry entry, final int leftPageHeight, final int rightPageHeight, final int pageWidth) {
        final List<IGuiElement> pages = new ArrayList<IGuiElement>();
        BookContent previous = null;
        IGuiElement previousElement = null;
        for (final BookContent[] contentArray : entry.getContent()) {
            final VerticalLayout page = new VerticalLayout(108);
            pages.add(page);
            for (final BookContent content : contentArray) {
                if (content.addElements(page, GuiElementFactory.INSTANCE, previous, previousElement, 155 - ((pages.size() % 2 == 1) ? 13 : 0))) {
                    previous = content;
                    previousElement = page.getLastElement();
                    page.layout();
                }
                else {
                    previous = null;
                    previousElement = null;
                }
            }
            previous = null;
            previousElement = null;
        }
        return pages;
    }
    
    static {
        INSTANCE = new JsonPageFactory();
    }
}
