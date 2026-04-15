// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.content;

import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.mantle.client.gui.book.GuiBook;
import net.minecraft.client.Minecraft;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.element.TextData;

public class ContentTableOfContents extends PageContent
{
    public String title;
    public TextData[] data;
    
    public ContentTableOfContents(final String title, final TextData... contents) {
        this.title = title;
        this.data = contents;
    }
    
    @Override
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        int y = 0;
        if (this.title != null && !this.title.trim().isEmpty()) {
            this.addTitle(list, this.title);
            y += 16;
        }
        for (int i = 0; i < this.data.length; ++i) {
            final TextData text = this.data[i];
            list.add(new ElementText(0, y + i * (int)(Minecraft.func_71410_x().field_71466_p.field_78288_b * text.scale), GuiBook.PAGE_WIDTH, Minecraft.func_71410_x().field_71466_p.field_78288_b, new TextData[] { text }));
        }
    }
}
