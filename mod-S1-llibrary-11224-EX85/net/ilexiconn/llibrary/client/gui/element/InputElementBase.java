// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.FontRenderer;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class InputElementBase<T extends IElementGUI> extends Element<T>
{
    protected String text;
    private boolean selected;
    private int lineScrollOffset;
    private int cursorPosition;
    private int selectionEnd;
    private int cursorCounter;
    private boolean editable;
    
    public InputElementBase(final T gui, final float posX, final float posY, final int width, final boolean editable, final String text) {
        super(gui, posX, posY, width, 12);
        this.text = text;
        this.editable = editable;
    }
    
    protected abstract void onSubmit();
    
    protected abstract boolean allowKey(final int p0);
    
    @Override
    public void update() {
        ++this.cursorCounter;
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        this.drawRectangle(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight(), this.editable ? LLibrary.CONFIG.getSecondaryColor() : LLibrary.CONFIG.getSecondarySubcolor());
        final int cursor = this.cursorPosition - this.lineScrollOffset;
        int cursorEnd = this.selectionEnd - this.lineScrollOffset;
        final FontRenderer fontRenderer = this.gui.getFontRenderer();
        final String displayString = fontRenderer.func_78269_a(this.text.substring(this.lineScrollOffset), this.getWidth());
        final boolean verticalCursor = cursor >= 0 && cursor <= displayString.length();
        final boolean renderCursor = this.selected && this.cursorCounter / 6 % 2 == 0 && verticalCursor;
        final float x = this.getPosX();
        final float y = this.getPosY();
        float line = x;
        if (cursorEnd > displayString.length()) {
            cursorEnd = displayString.length();
        }
        if (!displayString.isEmpty()) {
            final String s = verticalCursor ? displayString.substring(0, cursor) : displayString;
            line = (float)fontRenderer.func_175065_a(s, x + 3.0f, y + 1.0f + this.getHeight() / 2 - fontRenderer.field_78288_b / 2, LLibrary.CONFIG.getTextColor(), false);
        }
        final boolean renderVerticalCursor = this.cursorPosition < this.text.length();
        float lineX = line;
        if (!verticalCursor) {
            lineX = ((cursor > 0) ? (x + this.getWidth()) : x);
        }
        else if (renderVerticalCursor) {
            lineX = line - 1.0f;
            --line;
        }
        if (!displayString.isEmpty() && verticalCursor && cursor < displayString.length()) {
            fontRenderer.func_175065_a(displayString.substring(cursor), line + 1.0f, y + 1.0f + this.getHeight() / 2 - fontRenderer.field_78288_b / 2, LLibrary.CONFIG.getTextColor(), false);
        }
        if (renderCursor) {
            if (renderVerticalCursor) {
                this.drawRectangle(lineX, y, 1.0, this.getHeight() / 2 - fontRenderer.field_78288_b / 2 + 1 + fontRenderer.field_78288_b, LLibrary.CONFIG.getPrimaryColor());
            }
            else {
                fontRenderer.func_175065_a("_", (cursor == 0) ? (lineX + 3.0f) : lineX, y + 1.0f + this.getHeight() / 2 - fontRenderer.field_78288_b / 2, LLibrary.CONFIG.getPrimaryColor(), false);
            }
        }
        if (cursorEnd != cursor) {
            final float selectionWidth = x + fontRenderer.func_78256_a(displayString.substring(0, cursorEnd));
            this.drawCursorVertical(lineX + (float)((this.selectionEnd <= this.cursorPosition) ? 1 : 0), y, selectionWidth + ((this.selectionEnd < this.cursorPosition) ? 2 : 3), y + this.getHeight() / 2 - fontRenderer.field_78288_b / 2 + 1.0f + fontRenderer.field_78288_b);
        }
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        final boolean newSelected = this.isMouseSelecting(mouseX, mouseY);
        if (!newSelected && this.selected) {
            this.onSubmit();
        }
        this.selected = newSelected;
        if (this.selected && button == 0 && this.editable) {
            final int width = (int)(mouseX - this.getPosX() - 1.0f);
            final FontRenderer fontRenderer = this.gui.getFontRenderer();
            final String displayString = fontRenderer.func_78269_a(this.text.substring(this.lineScrollOffset), this.getWidth());
            this.setCursorPosition(fontRenderer.func_78269_a(displayString, width).length() + this.lineScrollOffset);
        }
        return false;
    }
    
    @Override
    public boolean keyPressed(final char character, final int key) {
        if (!this.selected) {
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
            this.writeText(GuiScreen.func_146277_j());
            return true;
        }
        if (GuiScreen.func_175277_d(key)) {
            GuiScreen.func_146275_d(this.getSelectedText());
            this.writeText("");
            return true;
        }
        if (key == 28) {
            this.onSubmit();
            return true;
        }
        switch (key) {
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
                        this.setSelectionPos(this.getNthWordFromPos(1, this.selectionEnd));
                    }
                    else {
                        this.setSelectionPos(this.selectionEnd + 1);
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
                    this.deleteWords(1);
                }
                else {
                    this.deleteFromCursor(1);
                }
                return true;
            }
            default: {
                if (ChatAllowedCharacters.func_71566_a(character) && this.allowKey(key)) {
                    this.writeText(Character.toString(character));
                    return true;
                }
                return false;
            }
        }
    }
    
    private boolean isMouseSelecting(final float mouseX, final float mouseY) {
        return mouseX >= this.getPosX() && mouseX < this.getPosX() + this.getWidth() && mouseY >= this.getPosY() && mouseY < this.getPosY() + this.getHeight();
    }
    
    public void select() {
        this.selected = true;
        this.setCursorPositionEnd();
    }
    
    public String getText() {
        return this.text;
    }
    
    public String getSelectedText() {
        final int start = (this.cursorPosition < this.selectionEnd) ? this.cursorPosition : this.selectionEnd;
        final int end = (this.cursorPosition < this.selectionEnd) ? this.selectionEnd : this.cursorPosition;
        return this.text.substring(start, end);
    }
    
    public void writeText(final String text) {
        String newText = "";
        final String allowedText = ChatAllowedCharacters.func_71565_a(text);
        final int start = (this.cursorPosition < this.selectionEnd) ? this.cursorPosition : this.selectionEnd;
        final int end = (this.cursorPosition < this.selectionEnd) ? this.selectionEnd : this.cursorPosition;
        if (!this.text.isEmpty()) {
            newText += this.text.substring(0, start);
        }
        newText += allowedText;
        if (!this.text.isEmpty() && end < this.text.length()) {
            newText += this.text.substring(end);
        }
        this.text = newText;
        this.moveCursorBy(start - this.selectionEnd + allowedText.length());
    }
    
    public void deleteWords(final int amount) {
        if (!this.text.isEmpty()) {
            if (this.selectionEnd != this.cursorPosition) {
                this.writeText("");
            }
            else {
                this.deleteFromCursor(this.getNthWordFromCursor(amount) - this.cursorPosition);
            }
        }
    }
    
    public void deleteFromCursor(final int amount) {
        if (!this.text.isEmpty()) {
            if (this.selectionEnd != this.cursorPosition) {
                this.writeText("");
            }
            else {
                final boolean delete = amount < 0;
                final int start = delete ? (this.cursorPosition + amount) : this.cursorPosition;
                final int end = delete ? this.cursorPosition : (this.cursorPosition + amount);
                String nextText = "";
                if (start >= 0) {
                    nextText = this.text.substring(0, start);
                }
                if (end < this.text.length()) {
                    nextText += this.text.substring(end);
                }
                this.text = nextText;
                if (delete) {
                    this.moveCursorBy(amount);
                }
            }
        }
    }
    
    public int getNthWordFromCursor(final int numWords) {
        return this.getNthWordFromPos(numWords, this.cursorPosition);
    }
    
    public int getNthWordFromPos(final int n, final int position) {
        return this.getNthWordFromPosWhitespace(n, position, true);
    }
    
    public int getNthWordFromPosWhitespace(final int n, final int position, final boolean skipWhitespace) {
        int currentPos = position;
        final boolean flag = n < 0;
        for (int j = Math.abs(n), k = 0; k < j; ++k) {
            if (!flag) {
                final int l = this.text.length();
                currentPos = this.text.indexOf(32, currentPos);
                if (currentPos == -1) {
                    currentPos = l;
                }
                else {
                    while (skipWhitespace && currentPos < l && this.text.charAt(currentPos) == ' ') {
                        ++currentPos;
                    }
                }
            }
            else {
                while (skipWhitespace && currentPos > 0 && this.text.charAt(currentPos - 1) == ' ') {
                    --currentPos;
                }
                while (currentPos > 0 && this.text.charAt(currentPos - 1) != ' ') {
                    --currentPos;
                }
            }
        }
        return currentPos;
    }
    
    public void moveCursorBy(final int amount) {
        this.setCursorPosition(this.selectionEnd + amount);
    }
    
    public void setCursorPosition(final int position) {
        this.cursorPosition = position;
        this.setSelectionPos(this.cursorPosition = MathHelper.func_76125_a(this.cursorPosition, 0, this.text.length()));
    }
    
    public void setCursorPositionZero() {
        this.setCursorPosition(0);
    }
    
    public void setCursorPositionEnd() {
        this.setCursorPosition(this.text.length());
    }
    
    public void setSelectionPos(int position) {
        final int textLength = this.text.length();
        if (position > textLength) {
            position = textLength;
        }
        else if (position < 0) {
            position = 0;
        }
        this.selectionEnd = position;
        if (this.lineScrollOffset > textLength) {
            this.lineScrollOffset = textLength;
        }
        final FontRenderer fontRenderer = this.gui.getFontRenderer();
        final String displayText = fontRenderer.func_78269_a(this.text.substring(this.lineScrollOffset), this.getWidth());
        final int offset = displayText.length() + this.lineScrollOffset;
        if (position == this.lineScrollOffset) {
            this.lineScrollOffset -= fontRenderer.func_78262_a(this.text, this.getWidth(), true).length();
        }
        if (position > offset) {
            this.lineScrollOffset += position - offset;
        }
        else if (position <= this.lineScrollOffset) {
            this.lineScrollOffset -= this.lineScrollOffset - position;
        }
        this.lineScrollOffset = MathHelper.func_76125_a(this.lineScrollOffset, 0, textLength);
    }
    
    public void clearText() {
        this.setCursorPositionZero();
        this.text = "";
    }
    
    public void setText(final String text) {
        this.setCursorPosition(text.length());
        this.text = text;
    }
    
    public void setEditable(final boolean editable) {
        this.editable = editable;
    }
    
    private void drawCursorVertical(float startX, float startY, float endX, float endY) {
        if (startX < endX) {
            final float prevStartX = startX;
            startX = endX;
            endX = prevStartX;
        }
        if (startY < endY) {
            final float prevStartY = startY;
            startY = endY;
            endY = prevStartY;
        }
        if (endX > this.getPosX() + this.getWidth()) {
            endX = this.getPosY() + this.getWidth();
        }
        if (startX > this.getPosX() + this.getWidth()) {
            startX = this.getPosY() + this.getWidth();
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        GlStateManager.func_179131_c(0.0f, 0.0f, 255.0f, 255.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179115_u();
        GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        buffer.func_181662_b((double)startX, (double)endY, 0.0).func_181675_d();
        buffer.func_181662_b((double)endX, (double)endY, 0.0).func_181675_d();
        buffer.func_181662_b((double)endX, (double)startY, 0.0).func_181675_d();
        buffer.func_181662_b((double)startX, (double)startY, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179134_v();
        GlStateManager.func_179098_w();
    }
}
