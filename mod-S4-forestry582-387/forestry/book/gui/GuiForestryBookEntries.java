// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui;

import net.minecraft.client.gui.GuiScreen;
import forestry.book.gui.buttons.GuiButtonBack;
import forestry.book.gui.buttons.GuiButtonPage;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import forestry.book.gui.buttons.GuiButtonEntry;
import java.util.Collection;
import forestry.api.book.IBookEntry;
import java.util.ArrayList;
import forestry.api.book.IForesterBook;
import forestry.api.book.IBookCategory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiForestryBookEntries extends GuiForesterBook
{
    private final IBookCategory category;
    private int entryIndex;
    
    public GuiForestryBookEntries(final IForesterBook book, final IBookCategory category) {
        super(book);
        this.entryIndex = 0;
        this.category = category;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final int offset = this.entryIndex * 24;
        this.addEntryButtons(offset, 16, 25);
        this.addEntryButtons(offset + 12, 132, 12);
        this.window.init(this.guiLeft, this.guiTop);
        this.window.clear();
    }
    
    private void addEntryButtons(final int indexStart, final int xStart, final int yStart) {
        final List<IBookEntry> entries = new ArrayList<IBookEntry>(this.category.getEntries());
        if (indexStart >= entries.size()) {
            return;
        }
        int maxIndex;
        if (entries.size() > indexStart + 12) {
            maxIndex = indexStart + 12;
        }
        else {
            maxIndex = entries.size();
        }
        int yOffset = 0;
        for (int i = indexStart; i < maxIndex; ++i) {
            final IBookEntry entry = entries.get(i);
            this.func_189646_b((GuiButton)new GuiButtonEntry(this.field_146292_n.size(), this.guiLeft + xStart, this.guiTop + yStart + yOffset, entry));
            yOffset += this.field_146289_q.field_78288_b + 2;
        }
    }
    
    @Override
    protected void initButtons(final GuiButtonPage leftButton, final GuiButtonPage rightButton, final GuiButtonBack backButton) {
        leftButton.field_146125_m = (this.entryIndex > 0);
        rightButton.field_146125_m = (this.category.getEntries().size() > (this.entryIndex + 1) * 24);
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button instanceof GuiButtonPage) {
            final GuiButtonPage pageButton = (GuiButtonPage)button;
            if (pageButton.left) {
                --this.entryIndex;
            }
            else {
                ++this.entryIndex;
            }
            this.func_73866_w_();
        }
        else if (button instanceof GuiButtonBack) {
            this.displayCategories();
        }
        else if (button instanceof GuiButtonEntry) {
            final GuiButtonEntry entry = (GuiButtonEntry)button;
            this.field_146297_k.func_147108_a((GuiScreen)new GuiForestryBookPages(this.book, this.category, entry.entry, null));
        }
    }
    
    private void displayCategories() {
        this.field_146297_k.func_147108_a((GuiScreen)new GuiForestryBookCategories(this.book));
    }
    
    @Override
    protected String getTitle() {
        return this.category.getLocalizedName();
    }
}
