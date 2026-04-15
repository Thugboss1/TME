// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.math.MathHelper;
import com.google.common.base.Predicates;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import net.minecraft.client.gui.FontRenderer;
import com.google.common.base.Predicate;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiTextField extends MGuiElementBase
{
    private String text;
    private int maxStringLength;
    private int cursorCounter;
    private boolean enableBackgroundDrawing;
    private boolean canLoseFocus;
    private boolean isFocused;
    private boolean isEnabled;
    private int lineScrollOffset;
    private int cursorPosition;
    private int selectionEnd;
    private int enabledColor;
    private int disabledColor;
    private IMGuiListener listener;
    private Predicate<String> validator;
    private FontRenderer fontRendererInstance;
    public int fillColour;
    public int borderColour;
    
    public MGuiTextField(final IModularGui modularGui, final FontRenderer fontRendererInstance) {
        super(modularGui);
        this.text = "";
        this.maxStringLength = 64;
        this.enableBackgroundDrawing = true;
        this.canLoseFocus = true;
        this.isEnabled = true;
        this.enabledColor = 14737632;
        this.disabledColor = 7368816;
        this.validator = (Predicate<String>)Predicates.alwaysTrue();
        this.fillColour = -10526880;
        this.borderColour = -16777216;
        this.fontRendererInstance = fontRendererInstance;
    }
    
    public MGuiTextField(final IModularGui modularGui, final int xPos, final int yPos, final FontRenderer fontRendererInstance) {
        super(modularGui, xPos, yPos);
        this.text = "";
        this.maxStringLength = 64;
        this.enableBackgroundDrawing = true;
        this.canLoseFocus = true;
        this.isEnabled = true;
        this.enabledColor = 14737632;
        this.disabledColor = 7368816;
        this.validator = (Predicate<String>)Predicates.alwaysTrue();
        this.fillColour = -10526880;
        this.borderColour = -16777216;
        this.fontRendererInstance = fontRendererInstance;
    }
    
    public MGuiTextField(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize, final FontRenderer fontRendererInstance) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.text = "";
        this.maxStringLength = 64;
        this.enableBackgroundDrawing = true;
        this.canLoseFocus = true;
        this.isEnabled = true;
        this.enabledColor = 14737632;
        this.disabledColor = 7368816;
        this.validator = (Predicate<String>)Predicates.alwaysTrue();
        this.fillColour = -10526880;
        this.borderColour = -16777216;
        this.fontRendererInstance = fontRendererInstance;
    }
    
    public MGuiTextField setListener(final IMGuiListener listener) {
        this.listener = listener;
        return this;
    }
    
    public void updateCursorCounter() {
        ++this.cursorCounter;
    }
    
    public MGuiTextField setText(final String textIn) {
        if (this.validator.apply((Object)textIn)) {
            if (textIn.length() > this.maxStringLength) {
                this.text = textIn.substring(0, this.maxStringLength);
            }
            else {
                this.text = textIn;
            }
            this.setCursorPositionEnd();
        }
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public String getSelectedText() {
        final int i = (this.cursorPosition < this.selectionEnd) ? this.cursorPosition : this.selectionEnd;
        final int j = (this.cursorPosition < this.selectionEnd) ? this.selectionEnd : this.cursorPosition;
        return this.text.substring(i, j);
    }
    
    public void setValidator(final Predicate<String> theValidator) {
        this.validator = theValidator;
    }
    
    public void writeText(final String textToWrite) {
        String s = "";
        final String s2 = textToWrite;
        final int i = (this.cursorPosition < this.selectionEnd) ? this.cursorPosition : this.selectionEnd;
        final int j = (this.cursorPosition < this.selectionEnd) ? this.selectionEnd : this.cursorPosition;
        final int k = this.maxStringLength - this.text.length() - (i - j);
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
        if (this.validator.apply((Object)s)) {
            this.text = s;
            this.moveCursorBy(i - this.selectionEnd + l);
            if (this.listener != null) {
                this.listener.onMGuiEvent("TEXT_FIELD_CHANGED", this);
            }
        }
    }
    
    public void deleteWords(final int num) {
        if (!this.text.isEmpty()) {
            if (this.selectionEnd != this.cursorPosition) {
                this.writeText("");
            }
            else {
                this.deleteFromCursor(this.getNthWordFromCursor(num) - this.cursorPosition);
            }
        }
    }
    
    public void deleteFromCursor(final int num) {
        if (!this.text.isEmpty()) {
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
                if (this.validator.apply((Object)s)) {
                    this.text = s;
                    if (flag) {
                        this.moveCursorBy(num);
                    }
                    if (this.listener != null) {
                        this.listener.onMGuiEvent("TEXT_FIELD_CHANGED", this);
                    }
                }
            }
        }
    }
    
    public int getNthWordFromCursor(final int numWords) {
        return this.getNthWordFromPos(numWords, this.getCursorPosition());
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
    
    public void moveCursorBy(final int num) {
        this.setCursorPosition(this.selectionEnd + num);
    }
    
    public void setCursorPosition(final int pos) {
        this.cursorPosition = pos;
        final int i = this.text.length();
        this.setSelectionPos(this.cursorPosition = MathHelper.func_76125_a(this.cursorPosition, 0, i));
    }
    
    public void setCursorPositionZero() {
        this.setCursorPosition(0);
    }
    
    public void setCursorPositionEnd() {
        this.setCursorPosition(this.text.length());
    }
    
    public boolean keyTyped(final char typedChar, final int keyCode) {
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
            if (this.isEnabled) {
                this.writeText(GuiScreen.func_146277_j());
            }
            return true;
        }
        if (GuiScreen.func_175277_d(keyCode)) {
            GuiScreen.func_146275_d(this.getSelectedText());
            if (this.isEnabled) {
                this.writeText("");
            }
            return true;
        }
        switch (keyCode) {
            case 28: {
                if (this.listener != null) {
                    this.listener.onMGuiEvent("TEXT_FIELD_ENTER", this);
                }
                return true;
            }
            case 14: {
                if (GuiScreen.func_146271_m()) {
                    if (this.isEnabled) {
                        this.deleteWords(-1);
                    }
                }
                else if (this.isEnabled) {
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
                        this.setSelectionPos(this.getNthWordFromPos(-1, this.getSelectionEnd()));
                    }
                    else {
                        this.setSelectionPos(this.getSelectionEnd() - 1);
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
                        this.setSelectionPos(this.getNthWordFromPos(1, this.getSelectionEnd()));
                    }
                    else {
                        this.setSelectionPos(this.getSelectionEnd() + 1);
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
                    if (this.isEnabled) {
                        this.deleteWords(1);
                    }
                }
                else if (this.isEnabled) {
                    this.deleteFromCursor(1);
                }
                return true;
            }
            default: {
                if (ChatAllowedCharacters.func_71566_a(typedChar)) {
                    if (this.isEnabled) {
                        this.writeText(Character.toString(typedChar));
                    }
                    return true;
                }
                return false;
            }
        }
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        final boolean mouseOver = this.isMouseOver(mouseX, mouseY);
        if (this.canLoseFocus) {
            this.setFocused(mouseOver);
        }
        if (this.isFocused && mouseOver && mouseButton == 0) {
            int i = mouseX - this.xPos;
            if (this.enableBackgroundDrawing) {
                i -= 4;
            }
            final String s = this.fontRendererInstance.func_78269_a(this.text.substring(this.lineScrollOffset), this.getWidth());
            this.setCursorPosition(this.fontRendererInstance.func_78269_a(s, i).length() + this.lineScrollOffset);
        }
        else if (this.isFocused && mouseOver && mouseButton == 1) {
            this.setText("");
        }
        return mouseOver;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawTextBox();
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void drawTextBox() {
        if (this.getEnableBackgroundDrawing()) {
            this.drawBorderedRect(this.xPos, this.yPos, this.xSize, this.ySize, 1.0, this.fillColour, this.borderColour);
        }
        final int i = this.isEnabled ? this.enabledColor : this.disabledColor;
        final int j = this.cursorPosition - this.lineScrollOffset;
        int k = this.selectionEnd - this.lineScrollOffset;
        final String s = this.fontRendererInstance.func_78269_a(this.text.substring(this.lineScrollOffset), this.getWidth());
        final boolean flag = j >= 0 && j <= s.length();
        final boolean flag2 = this.isFocused && this.cursorCounter / 6 % 2 == 0 && flag;
        final int l = this.enableBackgroundDrawing ? (this.xPos + 4) : this.xPos;
        final int i2 = this.enableBackgroundDrawing ? (this.yPos + (this.ySize - 8) / 2) : this.yPos;
        int j2 = l;
        if (k > s.length()) {
            k = s.length();
        }
        if (!s.isEmpty()) {
            final String s2 = flag ? s.substring(0, j) : s;
            j2 = this.drawString(this.fontRendererInstance, s2, (float)l, (float)i2, i, true);
        }
        final boolean flag3 = this.cursorPosition < this.text.length() || this.text.length() >= this.getMaxStringLength();
        int k2 = j2;
        if (!flag) {
            k2 = ((j > 0) ? (l + this.xPos) : l);
        }
        else if (flag3) {
            k2 = j2 - 1;
            --j2;
        }
        if (!s.isEmpty() && flag && j < s.length()) {
            this.drawString(this.fontRendererInstance, s.substring(j), (float)j2, (float)i2, i, true);
        }
        if (flag2) {
            if (flag3) {
                this.drawRect(k2, i2 - 1, k2 + 1, i2 + 1 + this.fontRendererInstance.field_78288_b, -3092272);
            }
            else {
                this.drawString(this.fontRendererInstance, "_", (float)k2, (float)i2, i, true);
            }
        }
        if (k != j) {
            final int l2 = l + this.fontRendererInstance.func_78256_a(s.substring(0, k));
            this.drawCursorVertical(k2, i2 - 1, l2 - 1, i2 + 1 + this.fontRendererInstance.field_78288_b);
        }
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
        if (endX > this.xPos + this.xSize) {
            endX = this.xPos + this.xSize;
        }
        if (startX > this.xPos + this.xSize) {
            startX = this.xPos + this.xSize;
        }
        final double zLevel = this.getRenderZLevel();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        GlStateManager.func_179131_c(0.0f, 0.0f, 255.0f, 255.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179115_u();
        GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        vertexbuffer.func_181662_b((double)startX, (double)endY, zLevel).func_181675_d();
        vertexbuffer.func_181662_b((double)endX, (double)endY, zLevel).func_181675_d();
        vertexbuffer.func_181662_b((double)endX, (double)startY, zLevel).func_181675_d();
        vertexbuffer.func_181662_b((double)startX, (double)startY, zLevel).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179134_v();
        GlStateManager.func_179098_w();
    }
    
    public MGuiTextField setMaxStringLength(final int length) {
        this.maxStringLength = length;
        if (this.text.length() > length) {
            this.text = this.text.substring(0, length);
        }
        return this;
    }
    
    public int getMaxStringLength() {
        return this.maxStringLength;
    }
    
    public int getCursorPosition() {
        return this.cursorPosition;
    }
    
    public boolean getEnableBackgroundDrawing() {
        return this.enableBackgroundDrawing;
    }
    
    public void setEnableBackgroundDrawing(final boolean enableBackgroundDrawingIn) {
        this.enableBackgroundDrawing = enableBackgroundDrawingIn;
    }
    
    public void setTextColor(final int color) {
        this.enabledColor = color;
    }
    
    public void setDisabledTextColour(final int color) {
        this.disabledColor = color;
    }
    
    public void setFocused(final boolean isFocusedIn) {
        if (isFocusedIn && !this.isFocused) {
            this.cursorCounter = 0;
        }
        this.isFocused = isFocusedIn;
    }
    
    public boolean isFocused() {
        return this.isFocused;
    }
    
    @Override
    public MGuiTextField setEnabled(final boolean enabled) {
        super.setEnabled(this.isEnabled = enabled);
        return this;
    }
    
    public int getSelectionEnd() {
        return this.selectionEnd;
    }
    
    public int getWidth() {
        return this.getEnableBackgroundDrawing() ? (this.xSize - 8) : this.xSize;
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
        if (this.fontRendererInstance != null) {
            if (this.lineScrollOffset > i) {
                this.lineScrollOffset = i;
            }
            final int j = this.getWidth();
            final String s = this.fontRendererInstance.func_78269_a(this.text.substring(this.lineScrollOffset), j);
            final int k = s.length() + this.lineScrollOffset;
            if (position == this.lineScrollOffset) {
                this.lineScrollOffset -= this.fontRendererInstance.func_78262_a(this.text, j, true).length();
            }
            if (position > k) {
                this.lineScrollOffset += position - k;
            }
            else if (position <= this.lineScrollOffset) {
                this.lineScrollOffset -= this.lineScrollOffset - position;
            }
            this.lineScrollOffset = MathHelper.func_76125_a(this.lineScrollOffset, 0, i);
        }
    }
    
    public void setCanLoseFocus(final boolean canLoseFocusIn) {
        this.canLoseFocus = canLoseFocusIn;
    }
    
    public void setColours(final int fillColour, final int borderColour) {
        this.fillColour = fillColour;
        this.borderColour = borderColour;
    }
}
