// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.content;

import slimeknights.mantle.client.gui.book.element.IButtonClickHandler;
import slimeknights.mantle.client.gui.book.element.ElementAnimationToggle;
import slimeknights.mantle.client.gui.book.GuiArrow;
import slimeknights.mantle.client.gui.book.element.ElementStructure;
import slimeknights.mantle.client.gui.book.element.ElementText;
import net.minecraft.util.StringUtils;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.gui.book.element.BookElement;
import java.util.ArrayList;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraft.util.ResourceLocation;
import slimeknights.mantle.client.book.repository.BookRepository;
import slimeknights.mantle.client.book.BookLoader;
import slimeknights.mantle.client.book.data.element.BlockData;

public class ContentStructure extends PageContent
{
    public String title;
    public String data;
    public int[] size;
    public BlockData[] structure;
    public String text;
    
    @Override
    public void load() {
        final BookRepository repo = this.parent.source;
        if (this.data == null || this.data.isEmpty()) {
            return;
        }
        final ResourceLocation location = repo.getResourceLocation(this.data);
        if (location != null && repo.resourceExists(location)) {
            final ContentStructure structure = (ContentStructure)BookLoader.GSON.fromJson(repo.resourceToString(repo.getResource(location)), (Class)ContentStructure.class);
            structure.parent = this.parent;
            structure.load();
            this.size = structure.size;
            this.structure = structure.structure;
            this.text = structure.text;
        }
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
        int offset = 0;
        int structureSizeX = GuiBook.PAGE_WIDTH;
        int structureSizeY = GuiBook.PAGE_HEIGHT - y - 10;
        if (!StringUtils.func_151246_b(this.text)) {
            offset = 15;
            structureSizeX -= 2 * offset;
            structureSizeY -= 2 * offset;
            list.add(new ElementText(0, GuiBook.PAGE_HEIGHT - 10 - 2 * offset, GuiBook.PAGE_WIDTH, 2 * offset, this.text));
        }
        if (this.size != null && this.size.length == 3 && this.structure != null && this.structure.length > 0) {
            final boolean showButtons = this.size[1] > 1;
            if (showButtons) {}
            final ElementStructure elementStructure = new ElementStructure(offset, y, structureSizeX, structureSizeY, this.size, this.structure);
            list.add(elementStructure);
            if (showButtons) {
                final int col = book.appearance.structureButtonColor;
                final int colHover = book.appearance.structureButtonColorHovered;
                final int colToggled = book.appearance.structureButtonColorToggled;
                final int midY = y + structureSizeY / 2 - (GuiArrow.ArrowType.UP.h + GuiArrow.ArrowType.DOWN.h) / 2;
                final int dx = (GuiArrow.ArrowType.REFRESH.w - GuiArrow.ArrowType.UP.w) / 2;
                list.add(new ElementAnimationToggle(2, elementStructure, GuiBook.PAGE_WIDTH - GuiArrow.ArrowType.REFRESH.w, 0, GuiArrow.ArrowType.REFRESH, col, colHover, colToggled));
            }
        }
    }
}
