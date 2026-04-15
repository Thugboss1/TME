// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui;

import java.util.LinkedList;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.Gui;

@SideOnly(Side.CLIENT)
public class GuiTextList extends Gui
{
    public static final int X_OFFSET = 4;
    public static final int Y_OFFSET = 2;
    private final FontRenderer fRend;
    public int xPos;
    public int yPos;
    public int width;
    public int height;
    public boolean drawBackground;
    public boolean drawBorder;
    public boolean isEnabled;
    public boolean isFocused;
    public int borderColor;
    public int backgroundColor;
    public int selectedLineColor;
    public int textColor;
    public int selectedTextColor;
    public int displayLines;
    public int lineHeight;
    public List<String> textLines;
    public int startLine;
    public int selectedLine;
    public boolean highlightSelectedLine;
    
    public GuiTextList(final FontRenderer fontRenderer, final int x, final int y, final int w, final int lines) {
        this.xPos = 0;
        this.yPos = 0;
        this.width = 12;
        this.height = 12;
        this.drawBackground = true;
        this.drawBorder = true;
        this.isEnabled = true;
        this.isFocused = false;
        this.borderColor = -6250336;
        this.backgroundColor = -16777216;
        this.selectedLineColor = -16777216;
        this.textColor = 14737632;
        this.selectedTextColor = 14737632;
        this.displayLines = 0;
        this.lineHeight = 10;
        this.textLines = new LinkedList<String>();
        this.startLine = 0;
        this.selectedLine = -1;
        this.highlightSelectedLine = false;
        this.fRend = fontRenderer;
        this.xPos = x;
        this.yPos = y;
        this.displayLines = lines;
        this.lineHeight = fontRenderer.field_78288_b + 1;
        this.width = w;
        this.height = this.displayLines * this.lineHeight + 2;
    }
    
    public void drawBackground() {
        if (this.drawBorder) {
            func_73734_a(this.xPos - 1, this.yPos - 1, this.xPos + this.width + 1, this.yPos + this.height + 1, this.borderColor);
        }
        if (this.drawBackground) {
            func_73734_a(this.xPos, this.yPos, this.xPos + this.width, this.yPos + this.height, this.backgroundColor);
        }
    }
    
    public void drawText() {
        for (int i = this.startLine; i < this.startLine + this.displayLines; ++i) {
            if (this.textLines.size() > i) {
                final String lineToDraw = this.fRend.func_78269_a((String)this.textLines.get(i), this.width);
                if (this.selectedLine == i && this.highlightSelectedLine) {
                    func_73734_a(this.xPos, this.yPos + 1 + this.lineHeight * (i - this.startLine), this.xPos + this.width, this.yPos + this.lineHeight * (1 + i - this.startLine), this.selectedLineColor);
                    this.fRend.func_175063_a(lineToDraw, (float)(this.xPos + 4), (float)(this.yPos + 2 + this.lineHeight * (i - this.startLine)), this.selectedTextColor);
                }
                else {
                    this.fRend.func_175063_a(lineToDraw, (float)(this.xPos + 4), (float)(this.yPos + 2 + this.lineHeight * (i - this.startLine)), this.textColor);
                }
            }
        }
    }
    
    public int getSelectedLineYPos() {
        if (this.selectedLine < this.startLine || this.selectedLine > this.startLine + this.displayLines - 1) {
            return -1;
        }
        return this.yPos + 1 + this.lineHeight * (this.selectedLine - this.startLine);
    }
    
    public String mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final int offsetY) {
        final int theLine = (mouseY - offsetY) / this.lineHeight;
        if (this.textLines.size() > theLine + this.startLine) {
            return this.textLines.get(theLine + this.startLine);
        }
        return "";
    }
    
    public void setEnabled(final boolean enable) {
        this.isEnabled = enable;
    }
    
    public void setFocused(final boolean focus) {
        this.isFocused = focus;
    }
    
    public void addLine(final String theLine) {
        this.textLines.add(theLine);
    }
    
    public void selectLine(final int i) {
        this.selectedLine = i;
    }
    
    public void scrollUp() {
        ++this.startLine;
        if (this.startLine > this.textLines.size() - this.displayLines) {
            this.startLine = this.textLines.size() - this.displayLines;
        }
        if (this.startLine < 0) {
            this.startLine = 0;
        }
    }
    
    public void scrollDown() {
        --this.startLine;
        if (this.startLine < 0) {
            this.startLine = 0;
        }
    }
}
