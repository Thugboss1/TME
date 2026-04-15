// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.content;

import slimeknights.mantle.client.gui.book.Textures;
import slimeknights.mantle.client.gui.book.element.ElementText;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import slimeknights.mantle.client.gui.book.element.ElementItem;
import slimeknights.mantle.client.gui.book.element.ElementImage;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.mantle.client.book.data.element.TextData;
import slimeknights.mantle.client.book.data.element.ItemStackData;
import slimeknights.mantle.client.book.data.element.ImageData;

public class ContentSmithing extends PageContent
{
    public static final transient int TEX_SIZE = 512;
    public static final transient ImageData IMG_SMITHING;
    public static final transient int INPUT_X = 5;
    public static final transient int INPUT_Y = 5;
    public static final transient int MODIFIER_X = 89;
    public static final transient int MODIFIER_Y = 5;
    public static final transient int RESULT_X = 173;
    public static final transient int RESULT_Y = 5;
    public static final transient float ITEM_SCALE = 2.0f;
    public String title;
    public ItemStackData input;
    public ItemStackData modifier;
    public ItemStackData result;
    public TextData[] description;
    
    public ContentSmithing() {
        this.title = "Smithing";
    }
    
    @Override
    public void build(final BookData book, final ArrayList<BookElement> list, final boolean rightSide) {
        final int x = GuiBook.PAGE_WIDTH / 2 - ContentSmithing.IMG_SMITHING.width / 2;
        int y = 16;
        if (this.title == null || this.title.isEmpty()) {
            y = 0;
        }
        else {
            this.addTitle(list, this.title);
        }
        list.add(new ElementImage(x, y, ContentSmithing.IMG_SMITHING.width, ContentSmithing.IMG_SMITHING.height, ContentSmithing.IMG_SMITHING, book.appearance.slotColor));
        if (this.input != null && !this.input.id.equals("")) {
            list.add(new ElementItem(x + 5, y + 5, 2.0f, (Collection<ItemStack>)this.input.getItems(), this.input.action));
        }
        if (this.modifier != null && !this.modifier.id.equals("")) {
            list.add(new ElementItem(x + 89, y + 5, 2.0f, (Collection<ItemStack>)this.modifier.getItems(), this.modifier.action));
        }
        if (this.result != null && !this.result.id.equals("")) {
            list.add(new ElementItem(x + 173, y + 5, 2.0f, (Collection<ItemStack>)this.result.getItems(), this.result.action));
        }
        if (this.description != null && this.description.length > 0) {
            list.add(new ElementText(0, ContentSmithing.IMG_SMITHING.height + y + 5, GuiBook.PAGE_WIDTH, GuiBook.PAGE_HEIGHT - ContentSmithing.IMG_SMITHING.height - y - 5, this.description));
        }
    }
    
    static {
        IMG_SMITHING = new ImageData(Textures.TEX_MISC, 88, 0, 210, 42, 512, 512);
    }
}
