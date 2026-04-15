// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Keyboard;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class TextBox extends Widget
{
    private boolean isFocused;
    public int charLimit;
    public Color4I textColor;
    public String ghostText;
    private String text;
    private int lineScrollOffset;
    private int cursorPosition;
    private int selectionEnd;
    private boolean validText;
    
    public TextBox(final Panel panel) {
        super(panel);
        this.isFocused = false;
        this.charLimit = 250;
        this.textColor = Icon.EMPTY;
        this.ghostText = "";
        this.setText(this.text = "", false);
    }
    
    public final boolean isFocused() {
        return this.isFocused;
    }
    
    public final void setFocused(final boolean v) {
        this.isFocused = v;
        this.validText = this.isValid(this.text);
        Keyboard.enableRepeatEvents(this.isFocused);
    }
    
    @Override
    public void onClosed() {
        Keyboard.enableRepeatEvents(false);
    }
    
    public final String getText() {
        return this.text;
    }
    
    public String getSelectedText() {
        return this.text.substring(Math.min(this.cursorPosition, this.selectionEnd), Math.max(this.cursorPosition, this.selectionEnd));
    }
    
    public final void setText(final String s, final boolean triggerChange) {
        this.text = s;
        if (this.text.isEmpty()) {
            this.lineScrollOffset = 0;
            this.cursorPosition = 0;
            this.selectionEnd = 0;
        }
        this.validText = this.isValid(s);
        if (this.validText && triggerChange) {
            this.onTextChanged();
        }
    }
    
    public final void setText(final String s) {
        this.setText(s, true);
    }
    
    public void setCursorPosition(final int pos) {
        this.cursorPosition = pos;
        final int i = this.text.length();
        this.setSelectionPos(this.cursorPosition = MathHelper.func_76125_a(this.cursorPosition, 0, i));
    }
    
    public void moveCursorBy(final int num) {
        this.setCursorPosition(this.selectionEnd + num);
    }
    
    public void writeText(final String textToWrite) {
        if (!textToWrite.isEmpty() && !this.allowInput()) {
            return;
        }
        String s = "";
        final String s2 = ChatAllowedCharacters.func_71565_a(textToWrite);
        final int i = Math.min(this.cursorPosition, this.selectionEnd);
        final int j = Math.max(this.cursorPosition, this.selectionEnd);
        final int k = this.charLimit - this.text.length() - (i - j);
        if (!this.text.isEmpty()) {
            s += this.text.substring(0, i);
        }
        int l;
        if (k < s2.length()) {
            s += s2.substring(0, k);
            l = k;
        }
        else {
            s += s2;
            l = s2.length();
        }
        if (!this.text.isEmpty() && j < this.text.length()) {
            s += this.text.substring(j);
        }
        this.setText(s);
        this.moveCursorBy(i - this.selectionEnd + l);
    }
    
    public void setSelectionPos(int position) {
        final int i = this.text.length();
        if (position > i) {
            position = i;
        }
        if (position < 0) {
            position = 0;
        }
        this.selectionEnd = position;
        if (this.lineScrollOffset > i) {
            this.lineScrollOffset = i;
        }
        final int j = this.width - 10;
        final Theme theme = this.getGui().getTheme();
        final String s = theme.trimStringToWidth(this.text.substring(this.lineScrollOffset), j);
        final int k = s.length() + this.lineScrollOffset;
        if (position == this.lineScrollOffset) {
            this.lineScrollOffset -= theme.trimStringToWidthReverse(this.text, j).length();
        }
        if (position > k) {
            this.lineScrollOffset += position - k;
        }
        else if (position <= this.lineScrollOffset) {
            this.lineScrollOffset -= this.lineScrollOffset - position;
        }
        this.lineScrollOffset = MathHelper.func_76125_a(this.lineScrollOffset, 0, i);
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
                final int l = this.text.length();
                i = this.text.indexOf(32, i);
                if (i == -1) {
                    i = l;
                }
                else {
                    while (skipWs && i < l && this.text.charAt(i) == ' ') {
                        ++i;
                    }
                }
            }
            else {
                while (skipWs && i > 0 && this.text.charAt(i - 1) == ' ') {
                    --i;
                }
                while (i > 0 && this.text.charAt(i - 1) != ' ') {
                    --i;
                }
            }
        }
        return i;
    }
    
    public boolean allowInput() {
        return true;
    }
    
    public void deleteWords(final int num) {
        if (!this.text.isEmpty() && this.allowInput()) {
            if (this.selectionEnd != this.cursorPosition) {
                this.writeText("");
            }
            else {
                this.deleteFromCursor(this.getNthWordFromCursor(num) - this.cursorPosition);
            }
        }
    }
    
    public void deleteFromCursor(final int num) {
        if (this.text.isEmpty() || !this.allowInput()) {
            return;
        }
        if (this.selectionEnd != this.cursorPosition) {
            this.writeText("");
        }
        else {
            final boolean flag = num < 0;
            final int i = flag ? (this.cursorPosition + num) : this.cursorPosition;
            final int j = flag ? this.cursorPosition : (this.cursorPosition + num);
            String s = "";
            if (i >= 0) {
                s = this.text.substring(0, i);
            }
            if (j < this.text.length()) {
                s += this.text.substring(j);
            }
            this.setText(s);
            if (flag) {
                this.moveCursorBy(num);
            }
        }
    }
    
    @Override
    public boolean mousePressed(final MouseButton button) {
        if (this.isMouseOver()) {
            this.setFocused(true);
            Keyboard.enableRepeatEvents(true);
            if (button.isLeft()) {
                if (this.isFocused) {
                    final int i = this.getMouseX() - this.getX();
                    final Theme theme = this.getGui().getTheme();
                    final String s = theme.trimStringToWidth(this.text.substring(this.lineScrollOffset), this.width);
                    this.setCursorPosition(theme.trimStringToWidth(s, i).length() + this.lineScrollOffset);
                }
            }
            else if (button.isRight() && this.getText().length() > 0 && this.allowInput()) {
                this.setText("");
            }
            return true;
        }
        Keyboard.enableRepeatEvents(false);
        this.setFocused(false);
        return false;
    }
    
    @Override
    public boolean keyPressed(final int keyCode, final char keyChar) {
        if (!this.isFocused()) {
            return false;
        }
        if (Widget.isKeyComboCtrlA(keyCode)) {
            this.setCursorPosition(this.text.length());
            this.setSelectionPos(0);
            return true;
        }
        if (Widget.isKeyComboCtrlC(keyCode)) {
            Widget.setClipboardString(this.getSelectedText());
            return true;
        }
        if (Widget.isKeyComboCtrlV(keyCode)) {
            this.writeText(Widget.getClipboardString());
            return true;
        }
        if (Widget.isKeyComboCtrlX(keyCode)) {
            Widget.setClipboardString(this.getSelectedText());
            this.writeText("");
            return true;
        }
        switch (keyCode) {
            case 14: {
                if (isCtrlKeyDown()) {
                    this.deleteWords(-1);
                }
                else {
                    this.deleteFromCursor(-1);
                }
                return true;
            }
            case 199: {
                if (isShiftKeyDown()) {
                    this.setSelectionPos(0);
                }
                else {
                    this.setCursorPosition(0);
                }
                return true;
            }
            case 203: {
                if (isShiftKeyDown()) {
                    if (isCtrlKeyDown()) {
                        this.setSelectionPos(this.getNthWordFromPos(-1, this.selectionEnd));
                    }
                    else {
                        this.setSelectionPos(this.selectionEnd - 1);
                    }
                }
                else if (isCtrlKeyDown()) {
                    this.setCursorPosition(this.getNthWordFromCursor(-1));
                }
                else {
                    this.moveCursorBy(-1);
                }
                return true;
            }
            case 205: {
                if (isShiftKeyDown()) {
                    if (isCtrlKeyDown()) {
                        this.setSelectionPos(this.getNthWordFromPos(1, this.selectionEnd));
                    }
                    else {
                        this.setSelectionPos(this.selectionEnd + 1);
                    }
                }
                else if (isCtrlKeyDown()) {
                    this.setCursorPosition(this.getNthWordFromCursor(1));
                }
                else {
                    this.moveCursorBy(1);
                }
                return true;
            }
            case 207: {
                if (isShiftKeyDown()) {
                    this.setSelectionPos(this.text.length());
                }
                else {
                    this.setCursorPosition(this.text.length());
                }
                return true;
            }
            case 211: {
                if (isCtrlKeyDown()) {
                    this.deleteWords(1);
                }
                else {
                    this.deleteFromCursor(1);
                }
                return true;
            }
            case 28: {
                if (this.validText) {
                    this.setFocused(false);
                    this.onEnterPressed();
                }
                return true;
            }
            case 15: {
                if (this.validText) {
                    this.setFocused(false);
                    this.onTabPressed();
                }
                return true;
            }
            default: {
                if (ChatAllowedCharacters.func_71566_a(keyChar)) {
                    this.writeText(Character.toString(keyChar));
                    return true;
                }
                return false;
            }
        }
    }
    
    public void onTextChanged() {
    }
    
    public void onTabPressed() {
    }
    
    public void onEnterPressed() {
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        this.drawTextBox(theme, x, y, w, h);
        final boolean drawGhostText = !this.isFocused() && this.text.isEmpty() && !this.ghostText.isEmpty();
        final String textToDraw = drawGhostText ? (TextFormatting.ITALIC + this.ghostText) : this.text;
        GuiHelper.pushScissor(this.getScreen(), x, y, w, h);
        final Color4I col = this.validText ? (this.textColor.isEmpty() ? theme.getContentColor(WidgetType.NORMAL) : this.textColor).withAlpha(drawGhostText ? 120 : 255) : Color4I.RED;
        final int j = this.cursorPosition - this.lineScrollOffset;
        int k = this.selectionEnd - this.lineScrollOffset;
        final String s = theme.trimStringToWidth(textToDraw.substring(this.lineScrollOffset), w);
        final int textX = x + 4;
        final int textY = y + (h - 8) / 2;
        int textX2 = textX;
        if (k > s.length()) {
            k = s.length();
        }
        if (!s.isEmpty()) {
            final String s2 = (j > 0 && j <= s.length()) ? s.substring(0, j) : s;
            textX2 = theme.drawString(s2, textX, textY, col, 0);
        }
        final boolean drawCursor = this.cursorPosition < textToDraw.length() || textToDraw.length() >= this.charLimit;
        int cursorX = textX2;
        if (j <= 0 || j > s.length()) {
            cursorX = ((j > 0) ? (textX + w) : textX);
        }
        else if (drawCursor) {
            cursorX = textX2 - 1;
        }
        if (j > 0 && j < s.length()) {
            theme.drawString(s.substring(j), textX2, textY, col, 0);
        }
        if (j >= 0 && j <= s.length() && this.isFocused() && Minecraft.func_71386_F() % 1000L > 500L) {
            if (drawCursor) {
                col.draw(cursorX, textY - 1, 1, theme.getFontHeight() + 2);
            }
            else {
                col.draw(cursorX, textY + theme.getFontHeight() - 2, 5, 1);
            }
        }
        if (k != j) {
            final int l1 = textX + theme.getStringWidth(s.substring(0, k));
            int startX = cursorX;
            int startY = textY - 1;
            int endX = l1 - 1;
            int endY = textY + 1 + theme.getFontHeight();
            if (startX < endX) {
                final int i = startX;
                startX = endX;
                endX = i;
            }
            if (startY < endY) {
                final int j2 = startY;
                startY = endY;
                endY = j2;
            }
            if (endX > x + w) {
                endX = x + w;
            }
            if (startX > x + w) {
                startX = x + w;
            }
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder vertexbuffer = tessellator.func_178180_c();
            GlStateManager.func_179131_c(0.0f, 0.0f, 255.0f, 255.0f);
            GlStateManager.func_179090_x();
            GlStateManager.func_179115_u();
            GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
            vertexbuffer.func_181662_b((double)startX, (double)endY, 0.0).func_181675_d();
            vertexbuffer.func_181662_b((double)endX, (double)endY, 0.0).func_181675_d();
            vertexbuffer.func_181662_b((double)endX, (double)startY, 0.0).func_181675_d();
            vertexbuffer.func_181662_b((double)startX, (double)startY, 0.0).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179134_v();
            GlStateManager.func_179098_w();
        }
        GuiHelper.popScissor(this.getScreen());
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void drawTextBox(final Theme theme, final int x, final int y, final int w, final int h) {
        theme.drawTextBox(x, y, w, h);
    }
    
    public boolean isValid(final String txt) {
        return true;
    }
    
    public final boolean isTextValid() {
        return this.validText;
    }
}
