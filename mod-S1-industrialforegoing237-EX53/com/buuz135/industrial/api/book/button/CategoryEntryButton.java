// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book.button;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import com.buuz135.industrial.api.book.CategoryEntry;
import net.minecraft.client.gui.GuiButton;

public class CategoryEntryButton extends GuiButton
{
    private CategoryEntry entry;
    private boolean textTooBig;
    
    public CategoryEntryButton(final int buttonId, final int x, final int y, final int widthIn, final int heightIn, final String buttonText, final CategoryEntry entry) {
        super(buttonId, x, y, widthIn, heightIn, buttonText);
        this.entry = entry;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseX <= this.field_146128_h + this.field_146120_f && mouseY >= this.field_146129_i && mouseY <= this.field_146129_i + this.field_146121_g);
            RenderHelper.func_74520_c();
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            mc.func_175599_af().func_175042_a(this.entry.getDisplay(), this.field_146128_h, this.field_146129_i);
            final String displayString = TextFormatting.DARK_BLUE + this.entry.getName();
            final int sw = mc.field_71466_p.func_78256_a(displayString);
            this.textTooBig = (sw > this.field_146120_f - 20);
            mc.field_71466_p.func_78276_b(this.textTooBig ? (displayString.substring(0, displayString.length() * (this.field_146120_f - 25) / sw) + "...") : displayString, this.field_146128_h + 20, this.field_146129_i + 4, 16777215);
        }
    }
    
    public CategoryEntry getEntry() {
        return this.entry;
    }
    
    public boolean isTextTooBig() {
        return this.textTooBig;
    }
}
