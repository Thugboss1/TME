// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui;

import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import java.util.LinkedList;
import net.minecraft.client.gui.GuiButton;
import forestry.book.gui.buttons.GuiButtonBack;
import forestry.book.gui.buttons.GuiButtonPage;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import forestry.api.book.IForesterBook;
import forestry.api.gui.IElementGroup;
import forestry.api.gui.IGuiElement;
import forestry.book.gui.buttons.GuiButtonSubEntry;
import java.util.List;
import javax.annotation.Nullable;
import forestry.api.book.IBookEntry;
import forestry.api.book.IBookCategory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiForestryBookPages extends GuiForesterBook
{
    private final IBookCategory category;
    private final IBookEntry entry;
    @Nullable
    private final IBookEntry parent;
    private final List<GuiButtonSubEntry> subButtons;
    private List<IGuiElement> pages;
    private int pageIndex;
    private IElementGroup leftPage;
    private IElementGroup rightPage;
    private int nextPage;
    private int lastPage;
    
    public GuiForestryBookPages(final IForesterBook book, final IBookCategory category, final IBookEntry entry, @Nullable final IBookEntry parent) {
        super(book);
        this.subButtons = new ArrayList<GuiButtonSubEntry>();
        this.pageIndex = 0;
        this.nextPage = -1;
        this.lastPage = -1;
        this.category = category;
        this.entry = entry;
        this.parent = parent;
        this.leftPage = this.window.pane(16, 25, 108, 155);
        this.rightPage = this.window.pane(132, 12, 108, 155);
        this.pages = (List<IGuiElement>)ImmutableList.copyOf((Collection)entry.getPageFactory().load(entry, 142, 155, 108));
        this.setPages(0);
    }
    
    private void setPages(final int index) {
        this.leftPage.clear();
        this.rightPage.clear();
        if (index < 0 || index >= this.pages.size()) {
            this.pageIndex = 0;
            return;
        }
        this.leftPage.add(this.pages.get(index));
        if (this.pages.size() > index + 1) {
            this.rightPage.add(this.pages.get(index + 1));
        }
        this.pageIndex = index;
    }
    
    public void switchPage(int page) {
        if (page % 2 == 1) {
            --page;
        }
        this.nextPage = page;
    }
    
    @Override
    public void func_73876_c() {
        super.func_73876_c();
        if (this.nextPage >= 0) {
            this.lastPage = this.pageIndex;
            this.setPages(this.nextPage);
            this.nextPage = -1;
            this.func_73866_w_();
        }
    }
    
    @Override
    protected void initButtons(final GuiButtonPage leftButton, final GuiButtonPage rightButton, final GuiButtonBack backButton) {
        leftButton.field_146125_m = (this.pageIndex > 0);
        rightButton.field_146125_m = (this.pages.size() > this.pageIndex + 2);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final IBookEntry firstEntry = (this.parent != null) ? this.parent : this.entry;
        this.subButtons.add((GuiButtonSubEntry)this.func_189646_b((GuiButton)new GuiButtonSubEntry(this.field_146292_n.size(), this.guiLeft - 24, this.guiTop + 12, firstEntry, this.entry)));
        final IBookEntry[] subEntries = firstEntry.getSubEntries();
        for (int i = 0; i < subEntries.length; ++i) {
            final IBookEntry subEntry = subEntries[i];
            this.subButtons.add((GuiButtonSubEntry)this.func_189646_b((GuiButton)new GuiButtonSubEntry(this.field_146292_n.size(), this.guiLeft - 24, this.guiTop + 12 + (i + 1) * 22, subEntry, this.entry)));
        }
    }
    
    @Override
    protected List<String> getTooltip(final int mouseX, final int mouseY) {
        final List<String> tooltip = new LinkedList<String>();
        for (final GuiButtonSubEntry subEntry : this.subButtons) {
            if (subEntry.isMouseOver(mouseX, mouseY)) {
                tooltip.addAll(subEntry.getToolTip());
            }
        }
        return tooltip;
    }
    
    @Override
    protected String getTitle() {
        return this.entry.getTitle();
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button instanceof GuiButtonPage) {
            final GuiButtonPage pageButton = (GuiButtonPage)button;
            if (pageButton.left) {
                this.setPages(this.pageIndex - 2);
            }
            else {
                this.setPages(this.pageIndex + 2);
            }
            this.func_73866_w_();
            if (this.lastPage >= 0) {
                this.lastPage = -1;
            }
        }
        else if (button instanceof GuiButtonSubEntry) {
            final GuiButtonSubEntry subEntry = (GuiButtonSubEntry)button;
            this.field_146297_k.func_147108_a((GuiScreen)new GuiForestryBookPages(this.book, this.category, subEntry.subEntry, (this.parent != null) ? this.parent : this.entry));
        }
        else if (button instanceof GuiButtonBack || this.pages.isEmpty()) {
            if (this.lastPage >= 0) {
                this.setPages(this.lastPage);
                this.lastPage = -1;
                this.func_73866_w_();
            }
            else {
                this.displayEntries();
            }
        }
    }
    
    private void displayEntries() {
        this.field_146297_k.func_147108_a((GuiScreen)new GuiForestryBookEntries(this.book, this.category));
    }
}
