// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.wrapper;

import net.minecraft.client.Minecraft;
import amerifrance.guideapi.gui.GuiBase;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.player.EntityPlayer;
import amerifrance.guideapi.api.IPage;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.gui.GuiEntry;

public class PageWrapper extends AbstractWrapper
{
    public GuiEntry guiEntry;
    public Book book;
    public CategoryAbstract category;
    public EntryAbstract entry;
    public IPage page;
    public int guiLeft;
    public int guiTop;
    public EntityPlayer player;
    public FontRenderer renderer;
    public ItemStack bookStack;
    
    public PageWrapper(final GuiEntry guiEntry, final Book book, final CategoryAbstract category, final EntryAbstract entry, final IPage page, final int guiLeft, final int guiTop, final EntityPlayer player, final FontRenderer renderer, final ItemStack bookStack) {
        this.guiEntry = guiEntry;
        this.book = book;
        this.category = category;
        this.entry = entry;
        this.page = page;
        this.guiLeft = guiLeft;
        this.guiTop = guiTop;
        this.player = player;
        this.renderer = renderer;
        this.bookStack = bookStack;
    }
    
    @Override
    public void onHoverOver(final int mouseX, final int mouseY) {
    }
    
    @Override
    public boolean canPlayerSee() {
        return this.page.canSee(this.book, this.category, this.entry, this.player, this.bookStack, this.guiEntry);
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final GuiBase gui) {
        this.page.draw(this.book, this.category, this.entry, this.guiLeft, this.guiTop, mouseX, mouseY, gui, Minecraft.func_71410_x().field_71466_p);
    }
    
    @Override
    public void drawExtras(final int mouseX, final int mouseY, final GuiBase gui) {
        this.page.drawExtras(this.book, this.category, this.entry, this.guiLeft, this.guiTop, mouseX, mouseY, gui, Minecraft.func_71410_x().field_71466_p);
    }
    
    @Override
    public boolean isMouseOnWrapper(final int mouseX, final int mouseY) {
        return true;
    }
}
