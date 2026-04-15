// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.wrapper;

import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.Minecraft;
import amerifrance.guideapi.gui.GuiBase;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.gui.GuiCategory;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.player.EntityPlayer;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;

public class EntryWrapper extends AbstractWrapper
{
    public Book book;
    public CategoryAbstract category;
    public EntryAbstract entry;
    public int x;
    public int y;
    public int width;
    public int height;
    public EntityPlayer player;
    public FontRenderer renderer;
    public GuiCategory categoryGui;
    public ItemStack bookStack;
    
    public EntryWrapper(final GuiCategory categoryGui, final Book book, final CategoryAbstract category, final EntryAbstract entry, final int x, final int y, final int width, final int height, final EntityPlayer player, final FontRenderer renderer, final ItemStack bookStack) {
        this.book = book;
        this.category = category;
        this.entry = entry;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.player = player;
        this.renderer = renderer;
        this.categoryGui = categoryGui;
        this.bookStack = bookStack;
    }
    
    @Override
    public void onHoverOver(final int mouseX, final int mouseY) {
    }
    
    @Override
    public boolean canPlayerSee() {
        return this.entry.canSee(this.player, this.bookStack);
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final GuiBase gui) {
        this.entry.draw(this.book, this.category, this.x, this.y, this.width, this.height, mouseX, mouseY, gui, Minecraft.func_71410_x().field_71466_p);
    }
    
    @Override
    public void drawExtras(final int mouseX, final int mouseY, final GuiBase gui) {
        this.entry.drawExtras(this.book, this.category, this.x, this.y, this.width, this.height, mouseX, mouseY, gui, Minecraft.func_71410_x().field_71466_p);
    }
    
    @Override
    public boolean isMouseOnWrapper(final int mouseX, final int mouseY) {
        return GuiHelper.isMouseBetween(mouseX, mouseY, this.x, this.y, this.width, this.height);
    }
}
