// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.content;

import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.element.ImageData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ContentImage extends PageContent
{
    public String title;
    public ImageData image;
    
    public ContentImage() {
        this.title = null;
    }
    
    @Override
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        int y = 16;
        if (this.title == null || this.title.isEmpty()) {
            y = 0;
        }
        else {
            this.addTitle(list, this.title);
        }
        if (this.image != null && this.image.location != null) {
            list.add(new ElementImage(0, y, GuiBook.PAGE_WIDTH, GuiBook.PAGE_HEIGHT - y, this.image));
        }
        else {
            list.add(new ElementImage(ImageData.MISSING));
        }
    }
}
