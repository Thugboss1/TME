// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ChatAllowedCharacters;
import javax.annotation.Nonnull;

public class WidgetTextInput extends WidgetBase implements IWidgetKeyInput, IWidgetMouseInput, IWidgetClientTick
{
    private static final int PADDING = 1;
    @Nonnull
    private String text;
    private int maxStringLength;
    private int cursorCounter;
    private boolean canLoseFocus;
    private boolean isFocused;
    private int lineScrollOffset;
    private int cursorPosition;
    private int selectionEnd;
    
    public WidgetTextInput(final int x, final int y, final int w, @Nonnull final String text) {
        super(x, y, w, 11);
        this.text = "";
        this.maxStringLength = 32;
        this.canLoseFocus = true;
        this.text = text;
    }
    
    @Override
    public void updateClient() {
        ++this.cursorCounter;
    }
    
    @Nonnull
    public String getText() {
        return this.text;
    }
    
    public void setText(@Nonnull final String textIn) {
        if (this.isValidText(textIn)) {
            if (textIn.length() > this.maxStringLength) {
                this.text = textIn.substring(0, this.maxStringLength);
            }
            else {
                this.text = textIn;
            }
            this.setCursorPositionEnd();
            this.onValueChanged();
        }
    }
    
    public String getSelectedText() {
        final int i = (this.cursorPosition < this.selectionEnd) ? this.cursorPosition : this.selectionEnd;
        final int j = (this.cursorPosition < this.selectionEnd) ? this.selectionEnd : this.cursorPosition;
        return this.text.substring(i, j);
    }
    
    public void writeText(final String textToWrite) {
        String s = "";
        final String s2 = ChatAllowedCharacters.func_71565_a(textToWrite);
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
        if (this.isValidText(s)) {
            this.text = s;
            this.moveCursorBy(i - this.selectionEnd + l);
            this.onValueChanged();
        }
    }
    
    protected void onValueChanged() {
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
                if (this.isValidText(s)) {
                    this.text = s;
                    if (flag) {
                        this.moveCursorBy(num);
                    }
                    this.onValueChanged();
                }
            }
        }
    }
    
    protected boolean isValidText(@Nonnull final String s) {
        return true;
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
    
    public void setCursorPositionZero() {
        this.setCursorPosition(0);
    }
    
    public void setCursorPositionEnd() {
        this.setCursorPosition(this.text.length());
    }
    
    @SideOnly(Side.CLIENT)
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
        if (endX > this.x + this.w) {
            endX = this.x + this.w;
        }
        if (startX > this.x + this.w) {
            startX = this.x + this.w;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final IVertexBuffer vertexbuffer = CompatClientHelper.wrap(tessellator.func_178180_c());
        GlStateManager.func_179131_c(0.0f, 0.0f, 255.0f, 255.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179115_u();
        GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
        vertexbuffer.begin(7, DefaultVertexFormats.field_181705_e);
        vertexbuffer.pos(startX, endY, 0.0).endVertex();
        vertexbuffer.pos(endX, endY, 0.0).endVertex();
        vertexbuffer.pos(endX, startY, 0.0).endVertex();
        vertexbuffer.pos(startX, startY, 0.0).endVertex();
        tessellator.func_78381_a();
        GlStateManager.func_179134_v();
        GlStateManager.func_179098_w();
    }
    
    public int getMaxStringLength() {
        return this.maxStringLength;
    }
    
    public void setMaxStringLength(final int length) {
        this.maxStringLength = length;
        if (this.text.length() > length) {
            this.text = this.text.substring(0, length);
            this.onValueChanged();
        }
    }
    
    public int getCursorPosition() {
        return this.cursorPosition;
    }
    
    public void setCursorPosition(final int pos) {
        this.cursorPosition = pos;
        final int i = this.text.length();
        this.setSelectionPos(this.cursorPosition = MathHelper.func_76125_a(this.cursorPosition, 0, i));
    }
    
    public boolean isFocused() {
        return this.isFocused;
    }
    
    public void setFocused(final boolean isFocusedIn) {
        if (isFocusedIn && !this.isFocused) {
            this.cursorCounter = 0;
        }
        this.isFocused = isFocusedIn;
    }
    
    public int getSelectionEnd() {
        return this.selectionEnd;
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
        if (this.getFontRendererInstance() != null) {
            if (this.lineScrollOffset > i) {
                this.lineScrollOffset = i;
            }
            final int j = this.getW();
            final String s = this.getFontRendererInstance().func_78269_a(this.text.substring(this.lineScrollOffset), j);
            final int k = s.length() + this.lineScrollOffset;
            if (position == this.lineScrollOffset) {
                this.lineScrollOffset -= this.getFontRendererInstance().func_78262_a(this.text, j, true).length();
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
    
    @Override
    public boolean keyTyped(final char key, final int keyCode) {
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
        final boolean shiftKeyDown = GuiScreen.func_146272_n();
        final boolean ctrlKeyDown = GuiScreen.func_146271_m();
        switch (keyCode) {
            case 14: {
                if (ctrlKeyDown) {
                    this.deleteWords(-1);
                }
                else {
                    this.deleteFromCursor(-1);
                }
                return true;
            }
            case 199: {
                if (shiftKeyDown) {
                    this.setSelectionPos(0);
                }
                else {
                    this.setCursorPositionZero();
                }
                return true;
            }
            case 203: {
                if (shiftKeyDown) {
                    if (ctrlKeyDown) {
                        this.setSelectionPos(this.getNthWordFromPos(-1, this.getSelectionEnd()));
                    }
                    else {
                        this.setSelectionPos(this.getSelectionEnd() - 1);
                    }
                }
                else if (ctrlKeyDown) {
                    this.setCursorPosition(this.getNthWordFromCursor(-1));
                }
                else {
                    this.moveCursorBy(-1);
                }
                return true;
            }
            case 205: {
                if (shiftKeyDown) {
                    if (ctrlKeyDown) {
                        this.setSelectionPos(this.getNthWordFromPos(1, this.getSelectionEnd()));
                    }
                    else {
                        this.setSelectionPos(this.getSelectionEnd() + 1);
                    }
                }
                else if (ctrlKeyDown) {
                    this.setCursorPosition(this.getNthWordFromCursor(1));
                }
                else {
                    this.moveCursorBy(1);
                }
                return true;
            }
            case 207: {
                if (shiftKeyDown) {
                    this.setSelectionPos(this.text.length());
                }
                else {
                    this.setCursorPositionEnd();
                }
                return true;
            }
            case 211: {
                if (ctrlKeyDown) {
                    this.deleteWords(1);
                }
                else {
                    this.deleteFromCursor(1);
                }
                return true;
            }
            default: {
                if (ChatAllowedCharacters.func_71566_a(key)) {
                    this.writeText(Character.toString(key));
                    return true;
                }
                return false;
            }
        }
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
        if (this.canLoseFocus) {
            this.setFocused(mouseOver);
        }
        if (this.isFocused && mouseOver) {
            if (mouseButton == 0) {
                int i = mouseX - this.getX();
                --i;
                final String s = this.getFontRendererInstance().func_78269_a(this.text.substring(this.lineScrollOffset), this.getW());
                this.setCursorPosition(this.getFontRendererInstance().func_78269_a(s, i).length() + this.lineScrollOffset);
            }
            else if (mouseButton == 1) {
                this.setText("");
            }
        }
    }
    
    @Override
    public void mouseReleased(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
    }
    
    @Override
    public void mouseClickMove(final int mouseX, final int mouseY, final int mouseButton, final long timeSinceLastMove, final boolean mouseOver) {
    }
    
    @Override
    public void mouseWheelScroll(final int delta, final boolean mouseOver) {
    }
    
    @Override
    public void mouseTick(final int mouseX, final int mouseY, final boolean mouseOver) {
    }
    
    @Override
    public boolean usesMouseWheel() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRendererInstance() {
        return Minecraft.func_71410_x().field_71466_p;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        final int w = this.getW();
        final int x1 = guiLeft + this.getX();
        gui.func_73729_b(x1, guiTop + this.getY(), 0, 102, w / 2, 11);
        gui.func_73729_b(x1 + w / 2, guiTop + this.getY(), 90 - w / 2, 102, w / 2, 11);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        final int i = 14737632;
        final int j = this.cursorPosition - this.lineScrollOffset;
        int k = this.selectionEnd - this.lineScrollOffset;
        final String s = this.getFontRendererInstance().func_78269_a(this.text.substring(this.lineScrollOffset), this.getW());
        final boolean flag = j >= 0 && j <= s.length();
        final boolean flag2 = this.isFocused && this.cursorCounter / 6 % 2 == 0 && flag;
        final int l = this.x + 1;
        final int i2 = this.y + 1;
        int j2 = l;
        if (k > s.length()) {
            k = s.length();
        }
        if (!s.isEmpty()) {
            final String s2 = flag ? s.substring(0, j) : s;
            j2 = this.getFontRendererInstance().func_175063_a(s2, (float)l, (float)i2, i);
        }
        final boolean flag3 = this.cursorPosition < this.text.length() || this.text.length() >= this.getMaxStringLength();
        int k2 = j2;
        if (!flag) {
            k2 = ((j > 0) ? (l + this.w) : l);
        }
        else if (flag3) {
            k2 = j2 - 1;
            --j2;
        }
        if (!s.isEmpty() && flag && j < s.length()) {
            j2 = this.getFontRendererInstance().func_175063_a(s.substring(j), (float)j2, (float)i2, i);
        }
        if (flag2) {
            if (flag3) {
                Gui.func_73734_a(k2, i2 - 1, k2 + 1, i2 + 1 + this.getFontRendererInstance().field_78288_b, -3092272);
            }
            else {
                this.getFontRendererInstance().func_175063_a("_", (float)k2, (float)i2, i);
            }
        }
        if (k != j) {
            final int l2 = l + this.getFontRendererInstance().func_78256_a(s.substring(0, k));
            this.drawCursorVertical(k2, i2 - 1, l2 - 1, i2 + 1 + this.getFontRendererInstance().field_78288_b);
        }
    }
}
