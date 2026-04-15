// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.elements;

import net.minecraft.util.text.TextFormatting;
import forestry.api.gui.events.GuiElementEvent;
import forestry.book.gui.GuiForestryBookPages;
import forestry.book.gui.GuiForesterBook;
import forestry.api.gui.events.GuiEvent;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.gui.elements.LabelElement;
import forestry.api.gui.style.TextStyleBuilder;
import forestry.book.data.IndexEntry;
import forestry.api.gui.style.ITextStyle;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.elements.layouts.VerticalLayout;

@SideOnly(Side.CLIENT)
public class IndexElement extends VerticalLayout
{
    private static final ITextStyle INDEX_STYLE;
    
    public IndexElement(final int xPos, final int yPos, final IndexEntry[] data) {
        super(xPos, yPos, 108);
        for (final IndexEntry index : data) {
            this.add(new IndexEntryElement(index));
        }
    }
    
    static {
        INDEX_STYLE = new TextStyleBuilder().unicode(true).color(0).build();
    }
    
    private class IndexEntryElement extends LabelElement
    {
        private final IndexEntry data;
        
        public IndexEntryElement(final IndexEntry data) {
            super(0, 0, -1, 9, data.title, GuiElementAlignment.TOP_LEFT, IndexElement.INDEX_STYLE);
            this.setWidth(this.width + LabelElement.FONT_RENDERER.func_78256_a(" > "));
            this.data = data;
            this.addSelfEventHandler((Class<? super GuiElementEvent>)GuiEvent.DownEvent.class, event -> {
                final GuiForesterBook bookGui = GuiForesterBook.getGuiScreen();
                if (bookGui instanceof GuiForestryBookPages) {
                    final GuiForestryBookPages pagesGui = (GuiForestryBookPages)bookGui;
                    pagesGui.switchPage(data.page);
                }
            });
        }
        
        @Override
        public void drawElement(final int mouseX, final int mouseY) {
            final boolean mouseOver = this.isMouseOver();
            final boolean unicode = IndexEntryElement.FONT_RENDERER.func_82883_a();
            final String preFix = mouseOver ? (TextFormatting.GOLD + " > ") : (TextFormatting.DARK_GRAY + "- ");
            IndexEntryElement.FONT_RENDERER.func_78264_a(this.style.isUnicode());
            IndexEntryElement.FONT_RENDERER.func_78276_b(preFix + this.text, 0, 0, this.style.getColor());
            IndexEntryElement.FONT_RENDERER.func_78264_a(unicode);
        }
        
        public boolean canMouseOver() {
            return true;
        }
    }
}
