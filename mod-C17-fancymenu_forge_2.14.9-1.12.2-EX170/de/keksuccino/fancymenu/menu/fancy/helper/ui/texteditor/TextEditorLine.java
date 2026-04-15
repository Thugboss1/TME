// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;
import de.keksuccino.fancymenu.mixin.client.IMixinGuiTextField;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.text.Style;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;
import java.util.ArrayList;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.gui.FontRenderer;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedTextField;

public class TextEditorLine extends AdvancedTextField
{
    private static final Logger LOGGER;
    public TextEditorScreen parent;
    protected String lastTickValue;
    public boolean isInMouseHighlightingMode;
    protected final FontRenderer font2;
    protected final boolean handleSelf2;
    public int textWidth;
    public int lineIndex;
    protected int currentHighlightPosXStart;
    protected int currentHighlightPosXEnd;
    protected int currentCharacterRenderIndex;
    protected static boolean leftRightArrowWasDown;
    
    public TextEditorLine(final FontRenderer font, final int x, final int y, final int width, final int height, final boolean handleSelf, final CharacterFilter characterFilter, final TextEditorScreen parent) {
        super(font, x, y, width, height, handleSelf, characterFilter);
        this.lastTickValue = "";
        this.isInMouseHighlightingMode = false;
        this.textWidth = 0;
        this.lineIndex = 0;
        this.currentHighlightPosXStart = 0;
        this.currentHighlightPosXEnd = 0;
        this.currentCharacterRenderIndex = 0;
        this.parent = parent;
        this.font2 = font;
        this.handleSelf2 = handleSelf;
        this.setBordered(false);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partial) {
        if (this.isInEditorArea()) {
            super.render(mouseX, mouseY, partial);
        }
        this.lastTickValue = this.getValue();
    }
    
    protected ITextComponent getFormattedText(final String text) {
        final List<ITextComponent> chars = new ArrayList<ITextComponent>();
        for (final char c : text.toCharArray()) {
            TextStyle style = TextStyle.EMPTY;
            for (final TextEditorFormattingRule r : this.parent.formattingRules) {
                final TextStyle rs = r.getStyle(c, this.currentCharacterRenderIndex, this.func_146198_h(), this, this.parent.currentRenderCharacterIndexTotal, this.parent);
                if (rs != null && rs != TextStyle.EMPTY) {
                    style = rs.applyTo(style);
                }
            }
            chars.add((ITextComponent)Component.literal(String.valueOf(c)).setStyle(style));
            ++this.currentCharacterRenderIndex;
            final TextEditorScreen parent = this.parent;
            ++parent.currentRenderCharacterIndexTotal;
        }
        final ITextComponent comp = (ITextComponent)Component.literal("");
        for (final ITextComponent c2 : chars) {
            comp.func_150257_a(c2);
        }
        return comp;
    }
    
    @Override
    public void renderButton(final int mouseX, final int mouseY, final float partial) {
        this.currentCharacterRenderIndex = 0;
        this.func_146193_g(this.parent.textColor.getRGB());
        this.setTextColorUneditable(this.parent.textColor.getRGB());
        if (this.isVisible()) {
            if (this.func_146206_l()) {
                AdvancedTextField.fill(0, this.getY(), this.parent.field_146294_l, this.getY() + this.field_146219_i, this.parent.focusedLineColor.getRGB());
            }
            final int textColorInt = this.isEditable() ? this.getAsAccessor().getTextColorFancyMenu() : this.getAsAccessor().getTextColorUneditableFancyMenu();
            final int cursorPos = this.func_146198_h() - this.getAsAccessor().getDisplayPosFancyMenu();
            int highlightPos = this.getAsAccessor().getHighlightPosFancyMenu() - this.getAsAccessor().getDisplayPosFancyMenu();
            final String text = this.getValue();
            final boolean isCursorNotAtStartOrEnd = cursorPos >= 0 && cursorPos <= text.length();
            final boolean renderCursor = this.func_146206_l() && this.getAsAccessor().getFrameFancyMenu() / 6 % 2 == 0 && isCursorNotAtStartOrEnd;
            final int textX = this.getAsAccessor().getBorderedFancyMenu() ? (this.getX() + 4) : (this.getX() + 1);
            final int textY = this.getAsAccessor().getBorderedFancyMenu() ? (this.getY() + (this.field_146219_i - 8) / 2) : (this.getY() + Math.max(0, this.getHeight() / 2) - this.font2.field_78288_b / 2);
            int textXRender = textX;
            if (highlightPos > text.length()) {
                highlightPos = text.length();
            }
            if (!text.isEmpty()) {
                final String textBeforeCursor = isCursorNotAtStartOrEnd ? text.substring(0, cursorPos) : text;
                textXRender = AbstractGui.drawFormattedString(this.font2, this.getFormattedText(textBeforeCursor), textX, textY, textColorInt);
            }
            final boolean isCursorAtEndOfLine = this.func_146198_h() < this.getValue().length() || this.getValue().length() >= this.getAsAccessor().getMaxLengthFancyMenu();
            int cursorPosRender = textXRender;
            if (!isCursorNotAtStartOrEnd) {
                cursorPosRender = ((cursorPos > 0) ? (textX + this.field_146218_h) : textX);
            }
            else if (isCursorAtEndOfLine) {
                cursorPosRender = textXRender - 1;
                --textXRender;
            }
            if (!text.isEmpty() && isCursorNotAtStartOrEnd && cursorPos < text.length()) {
                AbstractGui.drawFormattedString(this.font2, this.getFormattedText(text.substring(cursorPos)), textXRender, textY, textColorInt);
            }
            if (renderCursor) {
                if (isCursorAtEndOfLine) {
                    AdvancedTextField.fill(cursorPosRender, textY - 1, cursorPosRender + 1, textY + 1 + 9, -3092272);
                }
                else {
                    AbstractGui.drawFormattedString(this.font2, (ITextComponent)Component.literal("_"), cursorPosRender, textY, textColorInt);
                }
            }
            if (highlightPos != cursorPos) {
                this.currentHighlightPosXStart = cursorPosRender;
                this.currentHighlightPosXEnd = textX + this.font2.func_78256_a(text.substring(0, highlightPos)) - 1;
                this.getAsAccessor().invokeRenderHighlightFancyMenu(this.currentHighlightPosXStart, textY - 1, this.currentHighlightPosXEnd, textY + 1 + 9);
            }
            else {
                this.currentHighlightPosXStart = 0;
                this.currentHighlightPosXEnd = 0;
            }
        }
    }
    
    public boolean isInEditorArea() {
        return this.getY() + this.getHeight() >= this.parent.getEditorAreaY() && this.getY() <= this.parent.getEditorAreaY() + this.parent.getEditorAreaHeight();
    }
    
    public boolean isHighlightedHovered() {
        if (this.isInEditorArea() && this.currentHighlightPosXStart != this.currentHighlightPosXEnd && this.isHovered()) {
            final int mouseX = MouseInput.getMouseX();
            return mouseX >= Math.min(this.currentHighlightPosXStart, this.currentHighlightPosXEnd) && mouseX <= Math.max(this.currentHighlightPosXStart, this.currentHighlightPosXEnd);
        }
        return false;
    }
    
    public int getActualHeight() {
        int h = this.field_146219_i;
        if (this.getAsAccessor().getBorderedFancyMenu()) {
            h += 2;
        }
        return h;
    }
    
    public IMixinGuiTextField getAsAccessor() {
        return (IMixinGuiTextField)this;
    }
    
    @Override
    public void func_146190_e(final int pos) {
        this.textWidth = this.font2.func_78256_a(this.getValue());
        super.func_146190_e(pos);
        if (pos != this.parent.lastCursorPosSetByUser && this.func_146206_l()) {
            this.parent.lastCursorPosSetByUser = this.func_146198_h();
        }
        this.parent.correctXScroll(this);
    }
    
    @Override
    public void tick() {
        if (!MouseInput.isLeftMouseDown() && this.isInMouseHighlightingMode) {
            this.isInMouseHighlightingMode = false;
        }
        super.tick();
        TextEditorLine.leftRightArrowWasDown = false;
    }
    
    @Override
    public boolean keyPressed(final int keycode, final int i1, final int i2) {
        if (Screen.isCopy(keycode) || Screen.isPaste(keycode) || Screen.isSelectAll(keycode) || Screen.isCut(keycode)) {
            return false;
        }
        if (keycode == 14) {
            return false;
        }
        if ((keycode == 203 || keycode == 205) && this.parent.isInMouseHighlightingMode()) {
            return false;
        }
        if (keycode == 203) {
            if (TextEditorLine.leftRightArrowWasDown) {
                return true;
            }
            if (this.parent.isLineFocused() && this.parent.getFocusedLine() == this && this.func_146198_h() <= 0 && this.parent.getLineIndex(this) > 0) {
                TextEditorLine.leftRightArrowWasDown = true;
                this.parent.goUpLine();
                this.parent.getFocusedLine().moveCursorTo(this.parent.getFocusedLine().getValue().length());
                this.parent.correctYScroll(0);
                return true;
            }
        }
        if (keycode == 205) {
            if (TextEditorLine.leftRightArrowWasDown) {
                return true;
            }
            if (this.parent.isLineFocused() && this.parent.getFocusedLine() == this && this.func_146198_h() >= this.getValue().length() && this.parent.getLineIndex(this) < this.parent.getLineCount() - 1) {
                TextEditorLine.leftRightArrowWasDown = true;
                this.parent.goDownLine(false);
                this.parent.getFocusedLine().moveCursorTo(0);
                this.parent.correctYScroll(0);
                return true;
            }
        }
        return super.keyPressed(keycode, i1, i2);
    }
    
    @Override
    public void deleteChars(final int i) {
        if (!this.parent.justSwitchedLineByWordDeletion) {
            if (this.func_146198_h() == 0 && this.parent.getFocusedLineIndex() > 0) {
                final int lastLineIndex = this.parent.getFocusedLineIndex();
                this.parent.justSwitchedLineByWordDeletion = true;
                this.parent.goUpLine();
                this.parent.getFocusedLine().moveCursorToEnd();
                this.parent.getFocusedLine().insertText(this.getValue());
                this.parent.getFocusedLine().func_146190_e(this.parent.getFocusedLine().func_146198_h() - this.getValue().length());
                this.parent.getFocusedLine().setHighlightPos(this.parent.getFocusedLine().func_146198_h());
                if (lastLineIndex > 0) {
                    this.parent.removeLineAtIndex(this.parent.getFocusedLineIndex() + 1);
                    this.parent.correctYScroll(-1);
                }
            }
            else {
                super.deleteChars(i);
            }
        }
        this.textWidth = this.font2.func_78256_a(this.getValue());
    }
    
    @Override
    public boolean mouseClicked(final double mouseX, final double mouseY, final int mouseButton) {
        if (!this.parent.isMouseInsideEditorArea() || this.parent.rightClickContextMenu.isOpen()) {
            return false;
        }
        if (mouseButton == 0 && this.isHovered() && !this.isInMouseHighlightingMode && this.isVisible()) {
            if (!this.parent.isAtLeastOneLineInHighlightMode()) {
                this.parent.startHighlightLine = this;
            }
            this.isInMouseHighlightingMode = true;
            this.parent.setFocusedLine(Math.max(0, this.parent.getLineIndex(this)));
            super.mouseClicked(mouseX, mouseY, mouseButton);
            this.shiftPressed = false;
            this.setHighlightPos(this.func_146198_h());
        }
        else if (mouseButton == 0 && !this.isHovered()) {
            this.setHighlightPos(this.func_146198_h());
        }
        return this.isInMouseHighlightingMode || mouseButton != 0 || super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    @Override
    public void setValue(final String p_94145_) {
        super.setValue(p_94145_);
        this.textWidth = this.font2.func_78256_a(this.getValue());
    }
    
    @Override
    public void insertText(final String text) {
        super.insertText(text);
        this.textWidth = this.font2.func_78256_a(this.getValue());
    }
    
    @Override
    public void setMaxLength(final int p_94200_) {
        super.setMaxLength(p_94200_);
        this.textWidth = this.font2.func_78256_a(this.getValue());
    }
    
    static {
        LOGGER = LogManager.getLogger();
        TextEditorLine.leftRightArrowWasDown = false;
    }
}
