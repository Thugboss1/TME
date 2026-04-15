// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book.gui;

import net.minecraft.client.gui.GuiButton;
import com.buuz135.industrial.api.book.button.TextureButton;
import com.buuz135.industrial.api.book.IPage;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.GuiScreen;
import com.buuz135.industrial.api.book.CategoryEntry;

public class GUIBookPage extends GUIBookBase
{
    private CategoryEntry entry;
    private int page;
    
    public GUIBookPage(final GuiScreen prevScreen, final GUIBookBase prevBase, final CategoryEntry entry) {
        super(prevScreen, prevBase);
        this.page = 0;
        this.entry = entry;
    }
    
    @Override
    public void drawScreenBack(final int mouseX, final int mouseY, final float partialTicks) {
        super.drawScreenBack(mouseX, mouseY, partialTicks);
        this.func_73732_a(this.field_146289_q, TextFormatting.GOLD + "" + this.entry.getName(), this.getGuiLeft() + this.getGuiXSize() / 2, this.getGuiTop() + 12, 16777215);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        this.entry.getPages().get(this.page).drawScreenPre(this.entry, this, mouseX, mouseY, partialTicks, this.field_146289_q);
    }
    
    @Override
    public void drawScreenFront(final int mouseX, final int mouseY, final float partialTicks) {
        super.drawScreenFront(mouseX, mouseY, partialTicks);
        this.entry.getPages().get(this.page).drawScreenPost(this.entry, this, mouseX, mouseY, partialTicks, this.field_146289_q);
    }
    
    @Override
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.entry.getPages().get(this.page).drawScreen(this.entry, this, mouseX, mouseY, partialTicks, this.field_146289_q);
        this.recreateButtons();
    }
    
    @Override
    public boolean hasPageLeft() {
        return this.page > 0;
    }
    
    @Override
    public boolean hasPageRight() {
        return this.page < this.entry.getPages().size() - 1;
    }
    
    @Override
    public boolean hasBackButton() {
        return true;
    }
    
    @Override
    public void onRightButton() {
        ++this.page;
    }
    
    @Override
    public void onLeftButton() {
        --this.page;
    }
    
    public void recreateButtons() {
        this.field_146292_n.removeIf(guiButton -> guiButton instanceof TextureButton);
        this.func_73866_w_();
    }
}
