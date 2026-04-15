// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;

public class GuiTextBox extends GuiTextField
{
    private static final int enabledColor = 14737632;
    private static final int disabledColor = 7368816;
    private final FontRenderer fontRenderer;
    private final int startX;
    private final int startY;
    private final int width;
    private final int height;
    private int lineScroll;
    private int maxLines;
    
    public GuiTextBox(final int ID, final FontRenderer fontRenderer, final int startX, final int startY, final int width, final int height) {
        super(ID, fontRenderer, startX, startY, width, height);
        this.lineScroll = 0;
        this.maxLines = 0;
        this.fontRenderer = fontRenderer;
        this.startX = startX;
        this.startY = startY;
        this.width = width;
        this.height = height;
    }
    
    private int getLineScrollOffset() {
        return 0;
    }
    
    public void advanceLine() {
        if (this.lineScroll < this.maxLines - 1) {
            ++this.lineScroll;
        }
    }
    
    public void regressLine() {
        if (this.lineScroll > 0) {
            --this.lineScroll;
        }
    }
    
    public boolean moreLinesAllowed() {
        return this.fontRenderer.func_78271_c(this.getCursoredText(), this.width).size() * this.fontRenderer.field_78288_b < this.height;
    }
    
    private String getCursoredText() {
        if (!this.func_146206_l()) {
            return this.func_146179_b();
        }
        final int cursorPos = this.func_146198_h() - this.getLineScrollOffset();
        final String text = this.func_146179_b();
        if (cursorPos < 0) {
            return text;
        }
        if (cursorPos >= text.length()) {
            return text + "_";
        }
        return text.substring(0, cursorPos) + "_" + text.substring(cursorPos);
    }
    
    private void drawScrolledSplitString(final String text, final int startX, final int startY, final int width, final int textColour) {
        final List<String> lines = this.fontRenderer.func_78271_c(text, width);
        this.maxLines = lines.size();
        int count = 0;
        int lineY = startY;
        for (final String line : lines) {
            if (count < this.lineScroll) {
                ++count;
            }
            else {
                if (lineY + this.fontRenderer.field_78288_b - startY > this.height) {
                    break;
                }
                this.fontRenderer.func_78276_b(line, startX, lineY, textColour);
                lineY += this.fontRenderer.field_78288_b;
                ++count;
            }
        }
    }
    
    public void func_146194_f() {
        if (!this.func_146176_q()) {
            return;
        }
        if (this.func_146181_i()) {
            func_73734_a(this.startX - 1, this.startY - 1, this.startX + this.width + 1, this.startY + this.height + 1, -6250336);
            func_73734_a(this.startX, this.startY, this.startX + this.width, this.startY + this.height, -16777216);
        }
        final int textColour = this.func_146206_l() ? 14737632 : 7368816;
        this.drawScrolledSplitString(this.getCursoredText(), this.startX + 2, this.startY + 2, this.width - 4, textColour);
    }
}
