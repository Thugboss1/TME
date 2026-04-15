// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.ScrollArea;
import java.util.function.Consumer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.ITextComponent;
import java.awt.Color;

public class TextListScrollAreaEntry extends ScrollAreaEntry
{
    public Color listDotColor;
    protected ITextComponent text;
    protected int textWidth;
    public FontRenderer font;
    protected Consumer<TextListScrollAreaEntry> onClickCallback;
    
    public TextListScrollAreaEntry(final ScrollArea parent, final ITextComponent text, final Color listDotColor, final Consumer<TextListScrollAreaEntry> onClick) {
        super(parent, 0, 16);
        this.font = Minecraft.func_71410_x().field_71466_p;
        this.listDotColor = listDotColor;
        this.onClickCallback = onClick;
        this.setText(text);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partial) {
        super.render(mouseX, mouseY, partial);
        final int centerY = this.getY() + this.getHeight() / 2;
        UIBase.renderListingDot(this.getX() + 5, centerY - 2, this.listDotColor);
        this.font.func_78276_b(this.text.func_150254_d(), this.getX() + 5 + 4 + 3, centerY - this.font.field_78288_b / 2, -1);
    }
    
    @Override
    public void onClick(final ScrollAreaEntry entry) {
        this.onClickCallback.accept((TextListScrollAreaEntry)entry);
    }
    
    public void setText(final ITextComponent text) {
        this.text = text;
        this.textWidth = this.font.func_78256_a(this.text.func_150254_d());
        this.setWidth(12 + this.textWidth + 5);
    }
    
    public ITextComponent getText() {
        return this.text;
    }
    
    public int getTextWidth() {
        return this.textWidth;
    }
}
