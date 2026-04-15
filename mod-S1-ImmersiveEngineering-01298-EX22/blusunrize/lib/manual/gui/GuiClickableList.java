// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual.gui;

import net.minecraft.client.gui.FontRenderer;
import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class GuiClickableList extends GuiButton
{
    String[] entries;
    float textScale;
    int offset;
    int maxOffset;
    int perPage;
    int translationType;
    GuiManual gui;
    private long prevWheelNano;
    public int selectedOption;
    
    public GuiClickableList(final GuiManual gui, final int id, final int x, final int y, final int w, final int h, final float textScale, final int translationType, final String... entries) {
        super(id, x, y, w, h, "");
        this.prevWheelNano = 0L;
        this.selectedOption = -1;
        this.gui = gui;
        this.textScale = textScale;
        this.entries = entries;
        this.translationType = translationType;
        this.perPage = (h - 8) / this.getFontHeight();
        if (this.perPage < entries.length) {
            this.maxOffset = entries.length - this.perPage;
        }
    }
    
    int getFontHeight() {
        return (int)(this.gui.manual.fontRenderer.field_78288_b * this.textScale);
    }
    
    public void func_191745_a(final Minecraft mc, final int mx, final int my, final float partialTicks) {
        final FontRenderer fr = this.gui.manual.fontRenderer;
        final boolean uni = fr.func_82883_a();
        fr.func_78264_a(true);
        final int mmY = my - this.field_146129_i;
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(this.textScale, this.textScale, this.textScale);
        GlStateManager.func_179109_b(this.field_146128_h / this.textScale, this.field_146129_i / this.textScale, 0.0f);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        this.field_146123_n = (mx >= this.field_146128_h && mx < this.field_146128_h + this.field_146120_f && my >= this.field_146129_i && my < this.field_146129_i + this.field_146121_g);
        for (int i = 0; i < Math.min(this.perPage, this.entries.length); ++i) {
            int col = this.gui.manual.getTextColour();
            if (this.field_146123_n && mmY >= i * this.getFontHeight() && mmY < (i + 1) * this.getFontHeight()) {
                col = this.gui.manual.getHighlightColour();
            }
            if (i != 0) {
                GlStateManager.func_179109_b(0.0f, (float)this.getFontHeight(), 0.0f);
            }
            int j = this.offset + i;
            if (j > this.entries.length - 1) {
                j = this.entries.length - 1;
            }
            final String s = (this.translationType == -1) ? this.entries[j] : ((this.translationType == 0) ? this.gui.manual.formatCategoryName(this.entries[j]) : this.gui.manual.formatEntryName(this.entries[j]));
            fr.func_175065_a(s, 0.0f, 0.0f, col, false);
        }
        GlStateManager.func_179152_a(1.0f / this.textScale, 1.0f / this.textScale, 1.0f / this.textScale);
        GlStateManager.func_179121_F();
        if (this.maxOffset > 0) {
            final int h1 = this.offset * this.getFontHeight();
            final int h2 = this.field_146121_g - 8 - this.maxOffset * this.getFontHeight();
            this.func_73733_a(this.field_146128_h + this.field_146120_f, this.field_146129_i + h1, this.field_146128_h + this.field_146120_f + 8, this.field_146129_i + h1 + h2, 167772160, 167772160);
            this.func_73733_a(this.field_146128_h + this.field_146120_f + 1, this.field_146129_i + h1, this.field_146128_h + this.field_146120_f + 6, this.field_146129_i + h1 + h2, 671088640, 671088640);
            if (this.offset > 0) {
                this.func_73733_a(this.field_146128_h + this.field_146120_f, this.field_146129_i, this.field_146128_h + this.field_146120_f + 8, this.field_146129_i + h1, 167772160, 167772160);
            }
            if (this.offset < this.maxOffset) {
                final int h3 = (this.maxOffset - this.offset) * this.getFontHeight();
                this.func_73733_a(this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g - 8 - h3, this.field_146128_h + this.field_146120_f + 8, this.field_146129_i + this.field_146121_g - 8, 167772160, 285212672);
            }
        }
        fr.func_78264_a(uni);
        final int mouseWheel = Mouse.getEventDWheel();
        if (mouseWheel != 0 && this.maxOffset > 0 && Mouse.getEventNanoseconds() != this.prevWheelNano) {
            this.prevWheelNano = Mouse.getEventNanoseconds();
            if (mouseWheel < 0 && this.offset < this.maxOffset) {
                ++this.offset;
            }
            if (mouseWheel > 0 && this.offset > 0) {
                --this.offset;
            }
        }
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mx, final int my) {
        final boolean b = super.func_146116_c(mc, mx, my);
        this.selectedOption = -1;
        if (b) {
            final int mmY = my - this.field_146129_i;
            for (int i = 0; i < Math.min(this.perPage, this.entries.length); ++i) {
                if (mmY >= i * this.getFontHeight() && mmY < (i + 1) * this.getFontHeight()) {
                    this.selectedOption = this.offset + i;
                }
            }
        }
        return this.selectedOption != -1;
    }
}
