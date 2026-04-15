// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.content;

import slimeknights.mantle.client.gui.book.element.ElementText;
import slimeknights.mantle.client.book.data.element.ImageData;
import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.mantle.client.book.data.content.ContentImageText;

@SideOnly(Side.CLIENT)
public class ContentImageText2 extends ContentImageText
{
    public static final transient String ID = "imageText2";
    
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        int y = 16;
        if (this.title == null || this.title.isEmpty()) {
            y = 0;
        }
        else {
            this.addTitle((ArrayList)list, this.title);
        }
        if (this.image != null && this.image.location != null) {
            final int x = (GuiBook.PAGE_HEIGHT - this.image.width) / 2;
            list.add((BookElement)new ElementImage(x, y, -1, -1, this.image));
            y += this.image.height;
        }
        else {
            list.add((BookElement)new ElementImage(0, y, 32, 32, ImageData.MISSING));
        }
        if (this.text != null && this.text.length > 0) {
            y += 5;
            list.add((BookElement)new ElementText(0, y, GuiBook.PAGE_WIDTH, GuiBook.PAGE_HEIGHT - y, this.text));
        }
    }
}
