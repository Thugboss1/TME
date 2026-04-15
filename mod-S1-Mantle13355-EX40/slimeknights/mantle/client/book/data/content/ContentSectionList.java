// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.content;

import slimeknights.mantle.client.gui.book.element.ElementSection;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.SectionData;
import java.util.ArrayList;

public class ContentSectionList extends PageContent
{
    protected ArrayList<SectionData> sections;
    
    public ContentSectionList() {
        this.sections = new ArrayList<SectionData>();
    }
    
    public boolean addSection(final SectionData data) {
        return this.sections.size() < 9 && this.sections.add(data);
    }
    
    @Override
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        final int width = 136;
        final int height = 136;
        final int ox = (GuiBook.PAGE_WIDTH - width) / 2;
        final int oy = (GuiBook.PAGE_HEIGHT - height) / 2;
        for (int i = 0; i < this.sections.size(); ++i) {
            final int ix = i % 3;
            final int iy = (int)Math.floor(i / 3.0f);
            final int x = ox + ix * 47;
            final int y = oy + iy * 47;
            list.add(new ElementSection(x, y, this.sections.get(i)));
        }
    }
}
