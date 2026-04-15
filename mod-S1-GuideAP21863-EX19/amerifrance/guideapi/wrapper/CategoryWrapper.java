// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.wrapper;

import amerifrance.guideapi.api.util.GuiHelper;
import amerifrance.guideapi.gui.GuiBase;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.player.EntityPlayer;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;

public class CategoryWrapper extends AbstractWrapper
{
    public Book book;
    public CategoryAbstract category;
    public int x;
    public int y;
    public int width;
    public int height;
    public EntityPlayer player;
    public FontRenderer renderer;
    public RenderItem renderItem;
    public boolean drawOnLeft;
    public ItemStack bookStack;
    
    public CategoryWrapper(final Book book, final CategoryAbstract category, final int x, final int y, final int width, final int height, final EntityPlayer player, final FontRenderer renderer, final RenderItem renderItem, final boolean drawOnLeft, final ItemStack bookStack) {
        this.book = book;
        this.category = category;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.player = player;
        this.renderer = renderer;
        this.renderItem = renderItem;
        this.drawOnLeft = drawOnLeft;
        this.bookStack = bookStack;
    }
    
    @Override
    public void onHoverOver(final int mouseX, final int mouseY) {
    }
    
    @Override
    public boolean canPlayerSee() {
        return this.category.canSee(this.player, this.bookStack);
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final GuiBase gui) {
        this.category.draw(this.book, this.x, this.y, this.width, this.height, mouseX, mouseY, gui, this.drawOnLeft, this.renderItem);
    }
    
    @Override
    public void drawExtras(final int mouseX, final int mouseY, final GuiBase gui) {
        this.category.drawExtras(this.book, this.x, this.y, this.width, this.height, mouseX, mouseY, gui, this.drawOnLeft, this.renderItem);
    }
    
    @Override
    public boolean isMouseOnWrapper(final int mouseX, final int mouseY) {
        return GuiHelper.isMouseBetween(mouseX, mouseY, this.x, this.y, this.width, this.height);
    }
}
