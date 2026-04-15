// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.content;

import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.book.data.element.TextData;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.repository.BookRepository;
import slimeknights.mantle.client.book.data.PageData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class PageContent
{
    public static final transient int TITLE_HEIGHT = 16;
    public transient PageData parent;
    public transient BookRepository source;
    
    public void load() {
    }
    
    public abstract void build(final BookData p0, final ArrayList<BookElement> p1, final boolean p2);
    
    public void addTitle(final ArrayList<BookElement> list, final String title) {
        final TextData tdTitle = new TextData(title);
        tdTitle.underlined = true;
        this.addTitle(list, new TextData[] { tdTitle });
    }
    
    public void addTitle(final ArrayList<BookElement> list, final TextData[] title) {
        list.add(new ElementText(0, 0, GuiBook.PAGE_WIDTH, 9, title));
    }
}
