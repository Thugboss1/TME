// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import java.util.List;
import net.minecraft.client.gui.Gui;
import com.creativemd.creativecore.common.gui.client.style.Style;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.util.ChatAllowedCharacters;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;

public class GuiTextfield extends GuiFocusControl
{
    public String text;
    public int cursorPosition;
    private int scrollOffset;
    public int maxLength;
    public int selEnd;
    public char[] allowedChars;
    private int cursorCounter;
    private int enabledColor;
    private int disabledColor;
    
    public GuiTextfield(final String text, final int x, final int y, final int width) {
        this(text, x, y, width, 16);
    }
    
    public GuiTextfield(final String text, final int x, final int y, final int width, final int height) {
        this(text, text, x, y, width, height);
    }
    
    public GuiTextfield(final String name, final String text, final int x, final int y, final int width, final int height) {
        super(name, x, y, width, height);
        this.text = "";
        this.scrollOffset = 0;
        this.maxLength = 32;
        this.selEnd = 0;
        this.enabledColor = 14737632;
        this.disabledColor = 7368816;
        this.text = text;
    }
    
    public GuiTextfield setFloatOnly() {
        this.allowedChars = new char[] { '-', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '.' };
        return this;
    }
    
    public GuiTextfield setNumbersIncludingNegativeOnly() {
        this.allowedChars = new char[] { '-', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
        return this;
    }
    
    public GuiTextfield setNumbersOnly() {
        this.allowedChars = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' };
        return this;
    }
    
    public int getScrollOffset() {
        return this.scrollOffset;
    }
    
    public boolean hasSelectedText() {
        return this.selEnd != -1 && this.selEnd != this.cursorPosition;
    }
    
    public String getSelectedText() {
        if (this.hasSelectedText() && this.text != null) {
            return this.text.substring(Math.min(this.cursorPosition, this.selEnd), Math.max(this.cursorPosition, this.selEnd));
        }
        return "";
    }
    
    @Override
    public boolean mousePressed(final int posX, final int posY, final int button) {
        final boolean wasFocused = this.focused;
        super.mousePressed(posX, posY, button);
        if (this.focused && !wasFocused) {
            this.cursorCounter = 0;
        }
        final int l = posX - (this.posX - this.width / 2);
        final String s = GuiRenderHelper.instance.font.func_78269_a(this.text.substring(this.scrollOffset), this.getWidth());
        this.setCursorPosition(GuiRenderHelper.instance.font.func_78269_a(s, l).length() + this.scrollOffset);
        return true;
    }
    
    public void writeText(final String text) {
        String s1 = "";
        String s2 = ChatAllowedCharacters.func_71565_a(text);
        String s3 = "";
        final char[] chars = s2.toCharArray();
        if (this.allowedChars != null) {
            for (int i = 0; i < chars.length; ++i) {
                if (ArrayUtils.contains(this.allowedChars, chars[i])) {
                    s3 += chars[i];
                }
            }
            s2 = s3;
        }
        int i = (this.cursorPosition < this.selEnd) ? this.cursorPosition : this.selEnd;
        final int j = (this.cursorPosition < this.selEnd) ? this.selEnd : this.cursorPosition;
        int k = this.maxLength - this.text.length() - (i - this.selEnd);
        final boolean flag = false;
        if (k < 0 && this.maxLength < this.text.length()) {
            k = 0;
        }
        if (this.text.length() > 0) {
            s1 += this.text.substring(0, i);
        }
        int l;
        if (k < s2.length()) {
            s1 += s2.substring(0, k);
            l = k;
        }
        else {
            s1 += s2;
            l = s2.length();
        }
        if (this.text.length() > 0 && j < this.text.length()) {
            s1 += this.text.substring(j);
        }
        this.text = s1;
        this.moveCursorBy(i - this.selEnd + l);
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    public void moveCursorBy(final int offset) {
        this.setCursorPosition(this.selEnd + offset);
    }
    
    public int getNthWordFromCursor(final int pos) {
        return this.getNthWordFromPos(pos, this.cursorPosition);
    }
    
    public int getNthWordFromPos(final int pos, final int cursorPos) {
        return this.func_146197_a(pos, this.cursorPosition, true);
    }
    
    public int func_146197_a(final int p_146197_1_, final int p_146197_2_, final boolean p_146197_3_) {
        int k = p_146197_2_;
        final boolean flag1 = p_146197_1_ < 0;
        for (int l = Math.abs(p_146197_1_), i1 = 0; i1 < l; ++i1) {
            if (flag1) {
                while (p_146197_3_ && k > 0 && this.text.charAt(k - 1) == ' ') {
                    --k;
                }
                while (k > 0 && this.text.charAt(k - 1) != ' ') {
                    --k;
                }
            }
            else {
                final int j1 = this.text.length();
                k = this.text.indexOf(32, k);
                if (k == -1) {
                    k = j1;
                }
                else {
                    while (p_146197_3_ && k < j1 && this.text.charAt(k) == ' ') {
                        ++k;
                    }
                }
            }
        }
        return k;
    }
    
    public void deleteWords(final int pos) {
        if (this.text.length() != 0) {
            if (this.selEnd != this.cursorPosition) {
                this.writeText("");
            }
            else {
                this.deleteFromCursor(this.getNthWordFromCursor(pos) - this.cursorPosition);
            }
        }
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    @Override
    public ArrayList<String> getTooltip() {
        final ArrayList<String> strings = new ArrayList<String>();
        return strings;
    }
    
    public void deleteFromCursor(final int pos) {
        if (this.text.length() != 0) {
            if (this.selEnd != this.cursorPosition) {
                this.writeText("");
            }
            else {
                final boolean flag = pos < 0;
                final int j = flag ? (this.cursorPosition + pos) : this.cursorPosition;
                final int k = flag ? this.cursorPosition : (this.cursorPosition + pos);
                String s = "";
                if (j >= 0) {
                    s = this.text.substring(0, j);
                }
                if (k < this.text.length()) {
                    s += this.text.substring(k);
                }
                this.text = s;
                if (flag) {
                    this.moveCursorBy(pos);
                }
            }
        }
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    public int getWidth() {
        return this.width - 8;
    }
    
    public void setSelectionPos(int p_146199_1_) {
        final int j = this.text.length();
        p_146199_1_ = MathHelper.func_76125_a(p_146199_1_, 0, j);
        this.selEnd = p_146199_1_;
        if (GuiRenderHelper.instance.font != null) {
            if (this.scrollOffset > j) {
                this.scrollOffset = j;
            }
            final int k = this.getWidth();
            final String s = GuiRenderHelper.instance.font.func_78269_a(this.text.substring(this.scrollOffset), k);
            final int l = s.length() + this.scrollOffset;
            if (p_146199_1_ == this.scrollOffset) {
                this.scrollOffset -= GuiRenderHelper.instance.font.func_78262_a(this.text, k, true).length();
            }
            if (p_146199_1_ > l) {
                this.scrollOffset += p_146199_1_ - l;
            }
            else if (p_146199_1_ <= this.scrollOffset) {
                this.scrollOffset -= this.scrollOffset - p_146199_1_;
            }
            this.scrollOffset = MathHelper.func_76125_a(this.scrollOffset, 0, j);
        }
    }
    
    public void setCursorPosition(final int pos) {
        this.cursorPosition = pos;
        this.setSelectionPos(this.cursorPosition = MathHelper.func_76125_a(this.cursorPosition, 0, this.text.length()));
    }
    
    public void setCursorPositionZero() {
        this.setCursorPosition(0);
    }
    
    public void setCursorPositionEnd() {
        this.setCursorPosition(this.text.length());
    }
    
    @Override
    public boolean onKeyPressed(final char character, final int key) {
        if (!this.focused) {
            return false;
        }
        if (GuiScreen.func_175278_g(key)) {
            this.setCursorPositionEnd();
            this.setSelectionPos(0);
            return true;
        }
        if (GuiScreen.func_175280_f(key)) {
            GuiScreen.func_146275_d(this.getSelectedText());
            return true;
        }
        if (GuiScreen.func_175279_e(key)) {
            if (this.enabled) {
                this.writeText(GuiScreen.func_146277_j());
            }
            return true;
        }
        if (GuiScreen.func_175277_d(key)) {
            GuiScreen.func_146275_d(this.getSelectedText());
            if (this.enabled) {
                this.writeText("");
            }
            return true;
        }
        switch (key) {
            case 14: {
                if (GuiScreen.func_146271_m()) {
                    if (this.enabled) {
                        this.deleteWords(-1);
                    }
                }
                else if (this.enabled) {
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
                        this.setSelectionPos(this.getNthWordFromPos(-1, this.selEnd));
                    }
                    else {
                        this.setSelectionPos(this.selEnd - 1);
                    }
                }
                else if (GuiScreen.func_146271_m()) {
                    this.setCursorPosition(this.getNthWordFromCursor(-1));
                }
                else {
                    this.moveCursorBy(-1);
                }
                return true;
            }
            case 205: {
                if (GuiScreen.func_146272_n()) {
                    if (GuiScreen.func_146271_m()) {
                        this.setSelectionPos(this.getNthWordFromPos(1, this.selEnd));
                    }
                    else {
                        this.setSelectionPos(this.selEnd + 1);
                    }
                }
                else if (GuiScreen.func_146271_m()) {
                    this.setCursorPosition(this.getNthWordFromCursor(1));
                }
                else {
                    this.moveCursorBy(1);
                }
                return true;
            }
            case 207: {
                if (GuiScreen.func_146272_n()) {
                    this.setSelectionPos(this.text.length());
                }
                else {
                    this.setCursorPositionEnd();
                }
                return true;
            }
            case 211: {
                if (GuiScreen.func_146271_m()) {
                    if (this.enabled) {
                        this.deleteWords(1);
                    }
                }
                else if (this.enabled) {
                    this.deleteFromCursor(1);
                }
                return true;
            }
            default: {
                if (ChatAllowedCharacters.func_71566_a(character)) {
                    if (this.enabled) {
                        this.writeText(Character.toString(character));
                    }
                    return true;
                }
                return false;
            }
        }
    }
    
    public void updateCursorCounter() {
        ++this.cursorCounter;
    }
    
    public void onTextChange() {
    }
    
    private void drawCursorVertical(int startX, int startY, int endX, int endY) {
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
        if (endX > this.posX + this.width) {
            endX = this.posX + this.width;
        }
        if (startX > this.posX + this.width) {
            startX = this.posX + this.width;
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
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        this.scrollOffset = MathHelper.func_76125_a(this.scrollOffset, 0, this.text.length());
        final int i = this.enabled ? this.enabledColor : this.disabledColor;
        final int j = this.cursorPosition - this.scrollOffset;
        int k = this.selEnd - this.scrollOffset;
        final String s = GuiRenderHelper.instance.font.func_78269_a(this.text.substring(this.scrollOffset), this.getWidth());
        final boolean flag = j >= 0 && j <= s.length();
        final boolean flag2 = this.focused && this.cursorCounter / 6 % 2 == 0 && flag;
        final int l = 4;
        final int i2 = (this.height - this.getContentOffset() - GuiRenderHelper.instance.getFontHeight()) / 2;
        int j2 = l;
        if (k > s.length()) {
            k = s.length();
        }
        if (s.length() > 0) {
            final String s2 = flag ? s.substring(0, j) : s;
            j2 = GuiRenderHelper.instance.font.func_175063_a(s2, (float)l, (float)i2, i);
        }
        final boolean flag3 = this.cursorPosition < this.text.length() || this.text.length() >= this.maxLength;
        int k2 = j2;
        if (!flag) {
            k2 = ((j > 0) ? (l + this.width) : l);
        }
        else if (flag3) {
            k2 = j2 - 1;
            --j2;
        }
        if (s.length() > 0 && flag && j < s.length()) {
            GuiRenderHelper.instance.font.func_175063_a(s.substring(j), (float)j2, (float)i2, i);
        }
        if (flag2) {
            if (flag3) {
                Gui.func_73734_a(k2, i2 - 1, k2 + 1, i2 + 1 + GuiRenderHelper.instance.getFontHeight(), -3092272);
            }
            else {
                GuiRenderHelper.instance.font.func_175063_a("_", (float)k2, (float)i2, i);
            }
        }
        if (k != j) {
            final int l2 = l + GuiRenderHelper.instance.font.func_78256_a(s.substring(0, k));
            this.drawCursorVertical(k2, i2 - 1, l2 - 1, i2 + 1 + GuiRenderHelper.instance.getFontHeight());
        }
    }
    
    public float parseFloat() {
        try {
            return Float.parseFloat(this.text);
        }
        catch (final NumberFormatException e) {
            return 0.0f;
        }
    }
    
    public int parseInteger() {
        try {
            return Integer.parseInt(this.text);
        }
        catch (final NumberFormatException e) {
            return 0;
        }
    }
}
