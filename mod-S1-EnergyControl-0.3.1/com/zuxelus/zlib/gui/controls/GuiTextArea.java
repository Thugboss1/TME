// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.gui.controls;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.Gui;

@SideOnly(Side.CLIENT)
public class GuiTextArea extends Gui
{
    private static final int maxStringLength = 128;
    private static final int maxGuiLength = 39;
    private final int lineCount;
    private int cursorCounter;
    private int cursorPosition;
    private int cursorLine;
    private int lineScrollOffset;
    private int selectionEnd;
    private boolean isFocused;
    private String[] text;
    private final FontRenderer fontRenderer;
    private final int xPos;
    private final int yPos;
    private final int width;
    private final int height;
    
    public GuiTextArea(final FontRenderer fontRenderer, final int xPos, final int yPos, final int width, final int height, final int lineCount) {
        this.xPos = xPos;
        this.yPos = yPos;
        this.width = width;
        this.height = height;
        this.fontRenderer = fontRenderer;
        this.lineCount = lineCount;
        this.text = new String[lineCount];
        for (int i = 0; i < lineCount; ++i) {
            this.text[i] = "";
        }
    }
    
    public void updateCursorCounter() {
        ++this.cursorCounter;
    }
    
    public String[] getText() {
        return this.text;
    }
    
    public String getSelectedText() {
        final int i = (this.cursorPosition < this.selectionEnd) ? this.cursorPosition : this.selectionEnd;
        final int j = (this.cursorPosition < this.selectionEnd) ? this.selectionEnd : this.cursorPosition;
        return this.text[this.cursorLine].substring(i, j);
    }
    
    public void writeText(final String textToWrite) {
        String newLine = "";
        final String filteredText = ChatAllowedCharacters.func_71565_a(textToWrite);
        final int i = (this.cursorPosition < this.selectionEnd) ? this.cursorPosition : this.selectionEnd;
        final int j = (this.cursorPosition < this.selectionEnd) ? this.selectionEnd : this.cursorPosition;
        final int freeCharCount = 128 - this.text[this.cursorLine].length() - (i - j);
        if (this.text[this.cursorLine].length() > 0) {
            newLine += this.text[this.cursorLine].substring(0, i);
        }
        int l;
        if (freeCharCount < filteredText.length()) {
            newLine += filteredText.substring(0, freeCharCount);
            l = freeCharCount;
        }
        else {
            newLine += filteredText;
            l = filteredText.length();
        }
        if (this.text[this.cursorLine].length() > 0 && j < this.text[this.cursorLine].length()) {
            newLine += this.text[this.cursorLine].substring(j);
        }
        this.text[this.cursorLine] = newLine;
        this.moveCursorBy(i - this.selectionEnd + l);
    }
    
    public void deleteWords(final int num) {
        if (this.text[this.cursorLine].isEmpty()) {
            return;
        }
        if (this.selectionEnd != this.cursorPosition) {
            this.writeText("");
        }
        else {
            this.deleteFromCursor(this.getNthWordFromCursor(num) - this.cursorPosition);
        }
    }
    
    public void deleteFromCursor(final int count) {
        if (this.text[this.cursorLine].isEmpty()) {
            return;
        }
        if (this.selectionEnd != this.cursorPosition) {
            this.writeText("");
            return;
        }
        final boolean back = count < 0;
        final int left = back ? (this.cursorPosition + count) : this.cursorPosition;
        final int right = back ? this.cursorPosition : (this.cursorPosition + count);
        String newLine = "";
        if (left >= 0) {
            newLine = this.text[this.cursorLine].substring(0, left);
        }
        if (right < this.text[this.cursorLine].length()) {
            newLine += this.text[this.cursorLine].substring(right);
        }
        this.text[this.cursorLine] = newLine;
        if (back) {
            this.moveCursorBy(count);
        }
    }
    
    public int getNthWordFromCursor(final int numWords) {
        return this.getNthWordFromPos(numWords, this.cursorPosition);
    }
    
    public int getNthWordFromPos(final int n, final int pos) {
        return this.getNthWordFromPosWS(n, pos, true);
    }
    
    public int getNthWordFromPosWS(final int n, final int pos, final boolean skipWs) {
        int i = pos;
        final boolean flag = n < 0;
        for (int j = Math.abs(n), k = 0; k < j; ++k) {
            if (!flag) {
                final int l = this.text[this.cursorLine].length();
                i = this.text[this.cursorLine].indexOf(32, i);
                if (i == -1) {
                    i = l;
                }
                else {
                    while (skipWs && i < l && this.text[this.cursorLine].charAt(i) == ' ') {
                        ++i;
                    }
                }
            }
            else {
                while (skipWs && i > 0 && this.text[this.cursorLine].charAt(i - 1) == ' ') {
                    --i;
                }
                while (i > 0 && this.text[this.cursorLine].charAt(i - 1) != ' ') {
                    --i;
                }
            }
        }
        return i;
    }
    
    private void setCursorLine(final int delta) {
        int newCursorLine = this.cursorLine + delta;
        if (newCursorLine < 0) {
            newCursorLine = 0;
        }
        if (newCursorLine >= this.lineCount) {
            newCursorLine = this.lineCount - 1;
        }
        this.setSelectionPos(this.cursorPosition = Math.min(this.selectionEnd, this.text[newCursorLine].length()));
        this.cursorLine = newCursorLine;
    }
    
    public void moveCursorBy(final int num) {
        this.setCursorPosition(this.selectionEnd + num, this.cursorLine);
    }
    
    public void setCursorPosition(final int x, int y) {
        if (y >= this.text.length) {
            y = this.text.length - 1;
        }
        this.cursorPosition = x;
        this.cursorLine = y;
        final int lineLength = this.text[y].length();
        this.setSelectionPos(this.cursorPosition = MathHelper.func_76125_a(this.cursorPosition, 0, lineLength));
    }
    
    public void setCursorPositionZero() {
        this.setCursorPosition(0, this.cursorLine);
    }
    
    public void setCursorPositionEnd() {
        this.setCursorPosition(this.text[this.cursorLine].length(), this.cursorLine);
    }
    
    public boolean textAreaKeyTyped(final char typedChar, final int keyCode) {
        if (!this.isFocused) {
            return false;
        }
        if (GuiScreen.func_175278_g(keyCode)) {
            this.setCursorPositionEnd();
            this.setSelectionPos(0);
            return true;
        }
        if (GuiScreen.func_175280_f(keyCode)) {
            GuiScreen.func_146275_d(this.getSelectedText());
            return true;
        }
        if (GuiScreen.func_175279_e(keyCode)) {
            this.writeText(GuiScreen.func_146277_j());
            return true;
        }
        if (GuiScreen.func_175277_d(keyCode)) {
            GuiScreen.func_146275_d(this.getSelectedText());
            this.writeText("");
            return true;
        }
        switch (typedChar) {
            case '\u0001': {
                this.setCursorPosition(this.text[this.cursorLine].length(), this.cursorLine);
                return true;
            }
            case '\r': {
                this.setCursorLine(1);
                return true;
            }
            default: {
                switch (keyCode) {
                    case 14: {
                        if (GuiScreen.func_146271_m()) {
                            this.deleteWords(-1);
                        }
                        else {
                            this.deleteFromCursor(-1);
                        }
                        return true;
                    }
                    case 199: {
                        if (GuiScreen.func_146272_n()) {
                            this.setSelectionPos(0);
                        }
                        else {
                            this.setCursorPositionZero();
                        }
                        return true;
                    }
                    case 203: {
                        if (GuiScreen.func_146272_n()) {
                            if (GuiScreen.func_146271_m()) {
                                this.setSelectionPos(this.getNthWordFromPos(-1, this.selectionEnd));
                            }
                            else {
                                this.setSelectionPos(this.selectionEnd - 1);
                            }
                        }
                        else if (GuiScreen.func_146271_m()) {
                            this.setCursorPosition(this.getNthWordFromCursor(-1), this.cursorLine);
                        }
                        else {
                            this.moveCursorBy(-1);
                        }
                        return true;
                    }
                    case 205: {
                        if (GuiScreen.func_146272_n()) {
                            if (GuiScreen.func_146271_m()) {
                                this.setSelectionPos(this.getNthWordFromPos(1, this.selectionEnd));
                            }
                            else {
                                this.setSelectionPos(this.selectionEnd + 1);
                            }
                        }
                        else if (GuiScreen.func_146271_m()) {
                            this.setCursorPosition(this.getNthWordFromCursor(1), this.cursorLine);
                        }
                        else {
                            this.moveCursorBy(1);
                        }
                        return true;
                    }
                    case 200: {
                        this.setCursorLine(-1);
                        return true;
                    }
                    case 208: {
                        this.setCursorLine(1);
                        return true;
                    }
                    case 207: {
                        if (GuiScreen.func_146272_n()) {
                            this.setSelectionPos(this.text[this.cursorLine].length());
                        }
                        else {
                            this.setCursorPositionEnd();
                        }
                        return true;
                    }
                    case 211: {
                        if (GuiScreen.func_146271_m()) {
                            this.deleteWords(1);
                        }
                        else {
                            this.deleteFromCursor(1);
                        }
                        return true;
                    }
                    default: {
                        if (ChatAllowedCharacters.func_71566_a(typedChar)) {
                            this.writeText(Character.toString(typedChar));
                            return true;
                        }
                        return false;
                    }
                }
                break;
            }
        }
    }
    
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        this.isFocused = (mouseX >= this.xPos && mouseX < this.xPos + this.width && mouseY >= this.yPos && mouseY < this.yPos + this.height);
        if (this.isFocused && mouseButton == 0) {
            final int xi = MathHelper.func_76141_d((float)mouseX) - this.xPos;
            final int yi = MathHelper.func_76141_d((float)mouseY) - this.yPos;
            this.setCursorPosition(xi / 6, (yi - 4) / 10);
        }
    }
    
    public void drawTextBox() {
        func_73734_a(this.xPos - 1, this.yPos - 1, this.xPos + this.width + 1, this.yPos + this.height + 1, -6250336);
        func_73734_a(this.xPos, this.yPos, this.xPos + this.width, this.yPos + this.height, -16777216);
        final int textColor = 14737632;
        final int textLeft = this.xPos + 4;
        int textTop = this.yPos + (this.height - this.lineCount * (this.fontRenderer.field_78288_b + 1)) / 2;
        for (int i = 0; i < this.lineCount; ++i) {
            if (this.text[i].length() > this.lineScrollOffset) {
                for (int j = 0; j < Math.min(this.text[i].length() - this.lineScrollOffset, 39); ++j) {
                    final String line = this.text[i].substring(j + this.lineScrollOffset, j + this.lineScrollOffset + 1);
                    this.fontRenderer.func_175063_a(line, (float)(textLeft + j * 6 + (6 - this.fontRenderer.func_78256_a(line)) / 2), (float)(textTop + (this.fontRenderer.field_78288_b + 1) * i), textColor);
                }
            }
        }
        textTop += (this.fontRenderer.field_78288_b + 1) * this.cursorLine;
        final int cursorPositionX = textLeft + this.selectionEnd * 6 - 1 - this.lineScrollOffset * 6;
        final boolean drawCursor = this.isFocused && this.cursorCounter / 6 % 2 == 0;
        if (drawCursor) {
            this.drawCursorVertical(cursorPositionX, textTop - 1, cursorPositionX + 1, textTop + 1 + this.fontRenderer.field_78288_b);
        }
        final int selectionPositionX = textLeft + this.cursorPosition * 6 - 1 - this.lineScrollOffset * 6;
        this.drawSelectionBox(cursorPositionX, textTop - 1, Math.max(selectionPositionX, this.xPos), textTop + 1 + this.fontRenderer.field_78288_b);
    }
    
    private void drawSelectionBox(int startX, int startY, int endX, int endY) {
        if (startX < endX) {
            final int i = startX;
            startX = endX;
            endX = i;
        }
        if (startY < endY) {
            final int j = startY;
            startY = endY;
            endY = j;
        }
        if (endX > this.xPos + this.width) {
            endX = this.xPos + this.width;
        }
        if (startX > this.xPos + this.width) {
            startX = this.xPos + this.width;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        GlStateManager.func_179131_c(0.0f, 0.0f, 255.0f, 255.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179115_u();
        GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferbuilder.func_181662_b((double)startX, (double)endY, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)endX, (double)endY, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)endX, (double)startY, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)startX, (double)startY, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179134_v();
        GlStateManager.func_179098_w();
    }
    
    private void drawCursorVertical(int left, int top, int right, int bottom) {
        if (left < right) {
            final int i = left;
            left = right;
            right = i;
        }
        if (top < bottom) {
            final int j = top;
            top = bottom;
            bottom = j;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        GlStateManager.func_179131_c(0.0f, 0.0f, 255.0f, 255.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179115_u();
        GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferbuilder.func_181662_b((double)left, (double)bottom, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)right, (double)bottom, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)right, (double)top, 0.0).func_181675_d();
        bufferbuilder.func_181662_b((double)left, (double)top, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179134_v();
        GlStateManager.func_179098_w();
    }
    
    public void setFocused(final boolean focused) {
        this.isFocused = focused;
    }
    
    public boolean isFocused() {
        return this.isFocused;
    }
    
    public void setSelectionPos(int position) {
        final int i = this.text[this.cursorLine].length();
        if (position > i) {
            position = i;
        }
        if (position < 0) {
            position = 0;
        }
        this.selectionEnd = position;
        if (position - this.lineScrollOffset > 39) {
            this.lineScrollOffset += position - this.lineScrollOffset - 39;
        }
        if (position - this.lineScrollOffset < 0 && this.lineScrollOffset > 0) {
            this.lineScrollOffset += position - this.lineScrollOffset;
        }
    }
}
