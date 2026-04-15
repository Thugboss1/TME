// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraftforge.client.MinecraftForgeClient;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.gui.GuiScreen;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.client.gui.FontRenderer;
import cofh.core.gui.GuiColor;
import cofh.core.gui.GuiContainerCore;

public class ElementTextField extends ElementBase
{
    public int borderColor;
    public int backgroundColor;
    public int disabledColor;
    public int selectedLineColor;
    public int textColor;
    public int selectedTextColor;
    public int defaultCaretColor;
    @Deprecated
    protected int renderStart;
    protected char[] text;
    protected int textLength;
    protected int selectionStart;
    protected int selectionEnd;
    protected int renderStartX;
    protected int renderStartY;
    protected int caret;
    protected int prevCaret;
    protected int caretX;
    private boolean isFocused;
    private boolean canFocusChange;
    private boolean selecting;
    private boolean pressed;
    private byte caretCounter;
    private byte counterOffset;
    protected boolean caretInsert;
    protected boolean smartCaret;
    protected boolean smartCaretCase;
    protected boolean multiline;
    protected boolean enableStencil;
    
    public ElementTextField(final GuiContainerCore gui, final int posX, final int posY, final int width, final int height) {
        this(gui, posX, posY, width, height, (short)32);
    }
    
    public ElementTextField(final GuiContainerCore gui, final int posX, final int posY, final int width, final int height, final short limit) {
        super(gui, posX, posY, width, height);
        this.borderColor = new GuiColor(55, 55, 55).getColor();
        this.backgroundColor = new GuiColor(139, 139, 139).getColor();
        this.disabledColor = new GuiColor(198, 198, 198).getColor();
        this.selectedLineColor = new GuiColor(160, 160, 224).getColor();
        this.textColor = new GuiColor(224, 224, 224).getColor();
        this.selectedTextColor = new GuiColor(224, 224, 224).getColor();
        this.defaultCaretColor = new GuiColor(255, 255, 255).getColor();
        this.canFocusChange = true;
        this.smartCaret = true;
        this.smartCaretCase = true;
        this.multiline = false;
        this.enableStencil = true;
        this.setMaxLength(limit);
    }
    
    public ElementTextField setTextColor(final Number textColor, final Number selectedTextColor) {
        if (textColor != null) {
            this.textColor = textColor.intValue();
        }
        if (selectedTextColor != null) {
            this.selectedTextColor = selectedTextColor.intValue();
        }
        return this;
    }
    
    public ElementTextField setSelectionColor(final Number selectedLineColor, final Number defaultCaretColor) {
        if (selectedLineColor != null) {
            this.selectedLineColor = selectedLineColor.intValue();
        }
        if (defaultCaretColor != null) {
            this.defaultCaretColor = defaultCaretColor.intValue();
        }
        return this;
    }
    
    public ElementTextField setBackgroundColor(final Number backgroundColor, final Number disabledColor, final Number borderColor) {
        if (backgroundColor != null) {
            this.backgroundColor = backgroundColor.intValue();
        }
        if (disabledColor != null) {
            this.disabledColor = disabledColor.intValue();
        }
        if (borderColor != null) {
            this.borderColor = borderColor.intValue();
        }
        return this;
    }
    
    public ElementTextField setMultiline(final boolean multi) {
        this.multiline = multi;
        return this;
    }
    
    public ElementTextField setFocusable(final boolean focusable) {
        this.canFocusChange = focusable;
        return this;
    }
    
    public ElementTextField setFocused(final boolean focused) {
        if (this.isFocusable()) {
            this.isFocused = focused;
            this.resetCaretFlash();
        }
        return this;
    }
    
    public ElementTextField setText(final String text) {
        this.selectionStart = 0;
        this.selectionEnd = this.textLength;
        this.writeText(text);
        return this;
    }
    
    public ElementTextField setMaxLength(final short limit) {
        final char[] oldText = this.text;
        this.text = new char[limit];
        this.textLength = Math.min(limit, this.textLength);
        if (oldText != null) {
            System.arraycopy(oldText, 0, this.text, 0, this.textLength);
        }
        this.findRenderStart();
        return this;
    }
    
    public int getContentLength() {
        return this.textLength;
    }
    
    public int getMaxLength() {
        return this.text.length;
    }
    
    @Deprecated
    public int getMaxStringLength() {
        return this.text.length;
    }
    
    public boolean isFocused() {
        return this.isEnabled() && this.isFocused;
    }
    
    public boolean isFocusable() {
        return this.canFocusChange;
    }
    
    public int getContentHeight() {
        final FontRenderer font = this.getFontRenderer();
        int height = font.field_78288_b;
        if (this.multiline) {
            for (int i = 0; i < this.textLength; ++i) {
                if (this.text[i] == '\n') {
                    height += font.field_78288_b;
                }
            }
        }
        return height;
    }
    
    public int getVisibleHeight() {
        final FontRenderer font = this.getFontRenderer();
        int height = font.field_78288_b;
        if (this.multiline) {
            for (int i = 0; i < this.textLength; ++i) {
                if (this.text[i] == '\n') {
                    height += font.field_78288_b;
                }
            }
        }
        return Math.min(height - this.renderStartY, this.sizeY);
    }
    
    public int getContentWidth() {
        final FontRenderer font = this.getFontRenderer();
        int width = 0;
        for (int i = 0; i < this.textLength; ++i) {
            width += font.func_78263_a(this.text[i]);
        }
        return width;
    }
    
    public int getVisibleWidth() {
        final FontRenderer font = this.getFontRenderer();
        int width = 0;
        final int endX = this.sizeX - 1;
        int maxWidth = 0;
        if (this.multiline) {
            for (int i = 0; i < this.textLength; ++i) {
                final char c = this.text[i];
                final int charW = font.func_78263_a(c);
                if (c == '\n') {
                    maxWidth = Math.max(maxWidth, width);
                    width = 0;
                }
                else {
                    width += charW;
                }
                if (width - this.renderStartX >= endX) {
                    maxWidth = endX + this.renderStartX;
                    break;
                }
            }
            maxWidth -= this.renderStartX;
        }
        else {
            for (int i = this.renderStartX; i < this.textLength; ++i) {
                final char c = this.text[i];
                final int charW = font.func_78263_a(c);
                maxWidth += charW;
                if (maxWidth >= endX) {
                    maxWidth = endX;
                    break;
                }
            }
        }
        return maxWidth;
    }
    
    public String getText() {
        return new String(this.text, 0, this.textLength);
    }
    
    public String getSelectedText() {
        if (this.selectionStart != this.selectionEnd) {
            return new String(this.text, this.selectionStart, this.selectionEnd);
        }
        return this.getText();
    }
    
    public void writeText(final String text) {
        int i = 0;
        for (int e = text.length(); i < e && this.insertCharacter(text.charAt(i)); ++i) {}
        this.clearSelection();
        this.findRenderStart();
        this.onCharacterEntered(i > 0);
    }
    
    public boolean isAllowedCharacter(final char charTyped) {
        return (this.multiline && charTyped == '\n') || ChatAllowedCharacters.func_71566_a(charTyped);
    }
    
    protected boolean onEnter() {
        if (this.multiline) {
            boolean typed;
            if (this.caretInsert && this.selectionStart == this.selectionEnd) {
                this.caretInsert = false;
                typed = this.insertCharacter('\n');
                this.caretInsert = true;
            }
            else {
                typed = this.insertCharacter('\n');
            }
            this.clearSelection();
            this.findRenderStart();
            this.onCharacterEntered(typed);
            this.resetCaretFlash();
            return true;
        }
        return false;
    }
    
    protected void onFocusLost() {
    }
    
    protected void onCharacterEntered(final boolean success) {
    }
    
    protected void resetCaretFlash() {
        final int v = Minecraft.func_71410_x().field_71456_v.func_73834_c();
        this.counterOffset = (byte)(v - this.counterOffset & 0x3F);
        this.counterOffset += (byte)(v - this.counterOffset & 0x3F);
        this.caretCounter = 0;
    }
    
    protected boolean insertCharacter(final char charTyped) {
        if (!this.isAllowedCharacter(charTyped)) {
            return true;
        }
        if (this.selectionStart != this.selectionEnd) {
            if (this.caret == this.selectionStart) {
                ++this.caret;
            }
            this.text[this.selectionStart++] = charTyped;
            return true;
        }
        final int len = this.getMaxLength();
        if ((this.caretInsert && this.caret == len) || this.textLength == len) {
            return false;
        }
        if (!this.caretInsert || (this.multiline && this.text[this.caret] == '\n')) {
            if (this.caret < this.textLength) {
                System.arraycopy(this.text, this.caret, this.text, this.caret + 1, this.textLength - this.caret);
            }
            ++this.textLength;
        }
        this.text[this.caret++] = charTyped;
        return true;
    }
    
    protected void findRenderStart() {
        this.caret = MathHelper.clamp(this.caret, 0, this.textLength);
        if (this.selectionStart == this.selectionEnd) {
            final int caret = this.caret;
            this.selectionEnd = caret;
            this.selectionStart = caret;
        }
        if (this.multiline) {
            this.findRenderStartML();
            return;
        }
        this.renderStartY = 0;
        if (this.caret < this.renderStartX) {
            this.renderStartX = this.caret;
            return;
        }
        final FontRenderer font = this.getFontRenderer();
        final int endX = this.sizeX - 2;
        int i = this.renderStartX;
        int width = 0;
        while (i < this.caret) {
            width += font.func_78263_a(this.text[i]);
            while (width >= endX) {
                width -= font.func_78263_a(this.text[this.renderStartX++]);
                if (this.renderStartX >= this.textLength) {
                    return;
                }
            }
            ++i;
        }
    }
    
    protected void findRenderStartML() {
        if (this.caret == this.textLength && this.textLength == 0) {
            final int n = 0;
            this.renderStartY = n;
            this.renderStartX = n;
            return;
        }
        final FontRenderer font = this.getFontRenderer();
        int widthLeft = 0;
        int breaksAbove = 0;
        int i = this.caret;
        while (i-- > 0) {
            char c = this.text[i];
            if (c == '\n') {
                while (i > 0) {
                    c = this.text[i];
                    if (c == '\n') {
                        breaksAbove += font.field_78288_b;
                    }
                    --i;
                }
                break;
            }
            widthLeft += font.func_78263_a(c);
        }
        this.caretX = widthLeft;
        int pos = Math.max(0, (this.sizeY - 2) / font.field_78288_b) * font.field_78288_b;
        if (this.caret > 0 && this.text[this.caret - 1] == '\n') {
            this.renderStartX = 0;
            if (this.caret == this.textLength) {
                this.renderStartY -= pos;
                this.renderStartY &= ~this.renderStartY >> 31;
            }
        }
        while (breaksAbove - this.renderStartY < 0) {
            this.renderStartY -= font.field_78288_b;
        }
        while (breaksAbove - this.renderStartY >= pos) {
            this.renderStartY += font.field_78288_b;
        }
        final int dir = (this.prevCaret > this.caret) ? 1 : -1;
        int j = 0;
        while (widthLeft - this.renderStartX < 0) {
            final char c2 = this.text[this.caret + j];
            if (c2 == '\n') {
                break;
            }
            this.renderStartX -= font.func_78263_a(c2);
            j += dir;
        }
        this.renderStartX &= ~this.renderStartX >> 31;
        pos = this.sizeX - 2 - 3;
        j = 0;
        while (widthLeft - this.renderStartX >= pos) {
            this.renderStartX += font.func_78263_a(this.text[this.caret - j]);
            ++j;
        }
        this.prevCaret = this.caret;
    }
    
    protected void clearSelection() {
        if (this.selectionStart != this.selectionEnd) {
            if (this.selectionEnd < this.textLength) {
                System.arraycopy(this.text, this.selectionEnd, this.text, this.selectionStart, this.textLength - this.selectionEnd);
            }
            this.textLength -= this.selectionEnd - this.selectionStart;
            final int selectionStart = this.selectionStart;
            this.caret = selectionStart;
            this.selectionEnd = selectionStart;
            this.findRenderStart();
            this.onCharacterEntered(true);
        }
    }
    
    protected final int seekNextCaretLocation(final int pos) {
        return this.seekNextCaretLocation(pos, true);
    }
    
    protected int seekNextCaretLocation(int pos, final boolean forward) {
        final int dir = forward ? 1 : -1;
        final int e = forward ? this.textLength : 0;
        if (pos != e) {
            pos += dir;
        }
        char prevChar = (pos == this.textLength) ? '\0' : this.text[pos];
        if (!forward) {
            if (pos != e && Character.isSpaceChar(prevChar)) {
                pos += (Character.isSpaceChar(this.text[pos + dir]) ? 0 : dir);
            }
        }
        else if (pos != e && Character.isSpaceChar(prevChar)) {
            pos -= (Character.isSpaceChar(this.text[pos - dir]) ? 0 : dir);
        }
        prevChar = this.text[pos];
        int i = pos;
        if (this.smartCaret) {
            final boolean originalCase = Character.isUpperCase(prevChar);
            while (i != e) {
                final char curChar = this.text[i];
                final boolean dig = Character.isLetterOrDigit(curChar) != Character.isLetterOrDigit(prevChar);
                final boolean caze = !dig && Character.isUpperCase(curChar) != Character.isUpperCase(prevChar);
                final boolean space = Character.isWhitespace(prevChar) != Character.isWhitespace(curChar);
                if (dig || (caze & this.smartCaretCase) || space) {
                    int o = 0;
                    if (this.smartCaretCase && caze) {
                        o = ((originalCase && Character.isUpperCase(prevChar)) ? (-dir) : 0);
                    }
                    else if (space) {
                        if (forward) {
                            if (i != e && !Character.isWhitespace(this.text[i + dir])) {
                                o = (Character.isWhitespace(curChar) ? 1 : 0);
                            }
                        }
                        else {
                            o = 1;
                        }
                    }
                    return i + o;
                }
                prevChar = curChar;
                i += dir;
            }
        }
        else {
            while (i != e) {
                final char curChar2 = this.text[i];
                if (Character.isSpaceChar(curChar2) != Character.isSpaceChar(prevChar)) {
                    return i;
                }
                i += dir;
            }
        }
        return forward ? this.textLength : 0;
    }
    
    @Override
    public boolean onKeyTyped(final char charTyped, final int keyTyped) {
        if (!this.isFocused()) {
            return false;
        }
        switch (charTyped) {
            case '\u0001': {
                final int textLength = this.textLength;
                this.caret = textLength;
                this.selectionEnd = textLength;
                this.selectionStart = 0;
                this.findRenderStart();
                return true;
            }
            case '\u0003': {
                if (this.selectionStart != this.selectionEnd) {
                    GuiScreen.func_146275_d(this.getSelectedText());
                }
                return true;
            }
            case '\u0018': {
                if (this.selectionStart != this.selectionEnd) {
                    GuiScreen.func_146275_d(this.getSelectedText());
                    this.clearSelection();
                    this.resetCaretFlash();
                }
                return true;
            }
            case '\u0016': {
                this.writeText(GuiScreen.func_146277_j());
                this.resetCaretFlash();
                return true;
            }
            default: {
                switch (keyTyped) {
                    case 1: {
                        this.setFocused(false);
                        return !this.isFocused();
                    }
                    case 28:
                    case 156: {
                        return this.onEnter();
                    }
                    case 210: {
                        if (GuiScreen.func_146272_n()) {
                            this.writeText(GuiScreen.func_146277_j());
                            this.resetCaretFlash();
                        }
                        else {
                            this.caretInsert = !this.caretInsert;
                        }
                        return true;
                    }
                    case 218: {
                        this.clearSelection();
                        this.resetCaretFlash();
                        return true;
                    }
                    case 211: {
                        boolean changed = false;
                        if (!GuiScreen.func_146272_n()) {
                            if (this.selectionStart != this.selectionEnd) {
                                this.clearSelection();
                            }
                            else if (GuiScreen.func_146271_m()) {
                                final int size = this.seekNextCaretLocation(this.caret, true) - this.caret;
                                this.selectionStart = this.caret;
                                this.selectionEnd = this.caret + size;
                                this.clearSelection();
                            }
                            else {
                                if (this.caret < this.textLength && this.textLength > 0) {
                                    --this.textLength;
                                    System.arraycopy(this.text, this.caret + 1, this.text, this.caret, this.textLength - this.caret);
                                    changed = true;
                                }
                                this.findRenderStart();
                                this.onCharacterEntered(changed);
                            }
                            this.resetCaretFlash();
                            return true;
                        }
                    }
                    case 14: {
                        boolean changed = false;
                        boolean calledEntered = true;
                        boolean onBreak = false;
                        if (this.selectionStart != this.selectionEnd) {
                            this.clearSelection();
                        }
                        else if (GuiScreen.func_146271_m()) {
                            final int size2 = this.seekNextCaretLocation(this.caret, false) - this.caret;
                            this.selectionStart = this.caret + size2;
                            this.selectionEnd = this.caret;
                            this.clearSelection();
                        }
                        else {
                            calledEntered = false;
                            if (this.caret > 0 && this.textLength > 0) {
                                if (this.caret != this.textLength) {
                                    System.arraycopy(this.text, this.caret, this.text, this.caret - 1, this.textLength - this.caret);
                                }
                                final char[] text = this.text;
                                final int caret = this.caret - 1;
                                this.caret = caret;
                                onBreak = (text[caret] == '\n');
                                --this.textLength;
                                changed = true;
                            }
                        }
                        final int old = this.caret;
                        if (!onBreak) {
                            int i = 3;
                            while (i-- > 0 && this.caret > 1 && this.text[this.caret - 1] != '\n') {
                                --this.caret;
                            }
                        }
                        this.findRenderStart();
                        this.caret = old;
                        if (!calledEntered) {
                            this.onCharacterEntered(changed);
                        }
                        this.resetCaretFlash();
                        return true;
                    }
                    case 199: {
                        int begin = 0;
                        if (!GuiScreen.func_146271_m()) {
                            for (int j = this.caret - 1; j > 0; --j) {
                                if (this.text[j] == '\n') {
                                    begin = Math.min(j + 1, this.textLength);
                                    break;
                                }
                            }
                        }
                        if (GuiScreen.func_146272_n()) {
                            if (this.caret >= this.selectionEnd) {
                                this.selectionEnd = this.selectionStart;
                            }
                            this.selectionStart = begin;
                        }
                        else {
                            final int n = begin;
                            this.selectionEnd = n;
                            this.selectionStart = n;
                        }
                        this.caret = begin;
                        this.findRenderStart();
                        this.resetCaretFlash();
                        return true;
                    }
                    case 207: {
                        int end = this.textLength;
                        if (!GuiScreen.func_146271_m()) {
                            for (int k = this.caret; k < this.textLength; ++k) {
                                if (this.text[k] == '\n') {
                                    end = k;
                                    break;
                                }
                            }
                        }
                        if (GuiScreen.func_146272_n()) {
                            if (this.caret <= this.selectionStart) {
                                this.selectionStart = this.selectionEnd;
                            }
                            this.selectionEnd = end;
                        }
                        else {
                            final int n2 = end;
                            this.selectionEnd = n2;
                            this.selectionStart = n2;
                        }
                        this.caret = end;
                        this.findRenderStart();
                        this.resetCaretFlash();
                        return true;
                    }
                    case 203:
                    case 205: {
                        int size3 = (keyTyped == 203) ? -1 : 1;
                        boolean shiftCaret = false;
                        if (GuiScreen.func_146271_m()) {
                            size3 = this.seekNextCaretLocation(this.caret, keyTyped == 205) - this.caret;
                        }
                        else if (StringHelper.isAltKeyDown() && GuiScreen.func_146272_n()) {
                            this.caret = this.seekNextCaretLocation(this.caret, keyTyped == 205);
                            final int caret2 = this.caret;
                            this.selectionEnd = caret2;
                            this.selectionStart = caret2;
                            size3 = this.seekNextCaretLocation(this.caret, keyTyped != 205) - this.caret;
                            shiftCaret = true;
                        }
                        if (!GuiScreen.func_146272_n()) {
                            final int caret3 = this.caret;
                            this.selectionEnd = caret3;
                            this.selectionStart = caret3;
                        }
                        int t = this.caret;
                        this.caret = MathHelper.clamp(this.caret + size3, 0, this.textLength);
                        size3 = this.caret - t;
                        if (GuiScreen.func_146272_n()) {
                            if (this.caret == this.selectionStart + size3) {
                                this.selectionStart = this.caret;
                            }
                            else if (this.caret == this.selectionEnd + size3) {
                                this.selectionEnd = this.caret;
                            }
                            if (this.selectionStart > this.selectionEnd) {
                                t = this.selectionStart;
                                this.selectionStart = this.selectionEnd;
                                this.selectionEnd = t;
                            }
                        }
                        if (shiftCaret) {
                            this.caret -= size3;
                        }
                        this.findRenderStart();
                        this.resetCaretFlash();
                        return true;
                    }
                    case 200:
                    case 208: {
                        if (!this.multiline) {
                            return false;
                        }
                        if (!GuiScreen.func_146272_n()) {
                            final int caret4 = this.caret;
                            this.selectionEnd = caret4;
                            this.selectionStart = caret4;
                        }
                        final int dir = (keyTyped == 200) ? -1 : 1;
                        final int end = (dir == -1) ? 0 : this.textLength;
                        int l = this.caret;
                        final int pos = this.caretX;
                        final int old = l;
                        while (l != end) {
                            if ((dir != -1 || l != this.caret) && this.text[l] == '\n') {
                                if (l != end) {
                                    l += dir;
                                    break;
                                }
                                return true;
                            }
                            else {
                                l += dir;
                            }
                        }
                        if (dir == -1) {
                            while (l > 0 && this.text[l] != '\n') {
                                --l;
                            }
                            if (l == 0) {
                                if (this.text[0] == '\n') {
                                    this.caret = 0;
                                    this.findRenderStart();
                                    this.caretX = pos;
                                }
                            }
                            else {
                                ++l;
                            }
                        }
                        final FontRenderer font = this.getFontRenderer();
                        int width = 0;
                        while (l <= this.textLength) {
                            final char c = (l < this.textLength) ? this.text[l] : '\0';
                            if (l == this.textLength || c == '\n' || width >= pos) {
                                this.caret = l;
                                this.findRenderStart();
                                this.caretX = pos;
                                break;
                            }
                            width += font.func_78263_a(c);
                            ++l;
                        }
                        final int size3 = this.caret - old;
                        if (GuiScreen.func_146272_n()) {
                            if (this.selectionStart == this.selectionEnd) {
                                final int n3 = old;
                                this.selectionEnd = n3;
                                this.selectionStart = n3;
                            }
                            if (this.caret == this.selectionStart + size3) {
                                this.selectionStart = this.caret;
                            }
                            else if (this.caret == this.selectionEnd + size3) {
                                this.selectionEnd = this.caret;
                            }
                            if (this.selectionStart > this.selectionEnd) {
                                final int t2 = this.selectionStart;
                                this.selectionStart = this.selectionEnd;
                                this.selectionEnd = t2;
                            }
                        }
                        this.resetCaretFlash();
                        return true;
                    }
                    default: {
                        if (this.isAllowedCharacter(charTyped)) {
                            final boolean typed = this.insertCharacter(charTyped);
                            this.clearSelection();
                            this.findRenderStart();
                            this.onCharacterEntered(typed);
                            return true;
                        }
                        return false;
                    }
                }
                break;
            }
        }
    }
    
    @Override
    public boolean onMousePressed(final int mouseX, final int mouseY, final int mouseButton) {
        this.pressed = (mouseButton == 0);
        this.selecting = (mouseButton == 0 && this.isFocused());
        if (this.selecting) {
            if (this.textLength == 0) {
                final int selectionStart = 0;
                this.caret = selectionStart;
                this.selectionEnd = selectionStart;
                this.selectionStart = selectionStart;
            }
            else {
                final FontRenderer font = this.getFontRenderer();
                int posX = mouseX - this.posX - 1;
                int posY = mouseY - this.posY - 1;
                Label_0372: {
                    if (!this.multiline) {
                        int i = this.renderStartX;
                        int width = 0;
                        int charW;
                        do {
                            charW = font.func_78263_a(this.text[i]);
                        } while ((width += charW) <= posX && ++i < this.textLength);
                        final int selectionStart2 = i;
                        this.caret = selectionStart2;
                        this.selectionEnd = selectionStart2;
                        this.selectionStart = selectionStart2;
                    }
                    else {
                        posX += this.renderStartX;
                        posY += this.renderStartY;
                        int maxX = 0;
                        boolean found = false;
                        int j = 0;
                        int width2 = 0;
                        int height = font.field_78288_b;
                        while (j < this.textLength) {
                            final char c = this.text[j];
                            int charW2 = 0;
                            if (c == '\n') {
                                if (height > posY) {
                                    maxX = j;
                                    break;
                                }
                                found = false;
                                width2 = 0;
                                height += font.field_78288_b;
                            }
                            else {
                                charW2 = font.func_78263_a(c);
                            }
                            if (!found) {
                                maxX = j;
                            }
                            if ((width2 += charW2) > posX || ++j >= this.textLength) {
                                if (posY < height || j >= this.textLength) {
                                    final int selectionStart3 = j;
                                    this.caret = selectionStart3;
                                    this.selectionEnd = selectionStart3;
                                    this.selectionStart = selectionStart3;
                                    break Label_0372;
                                }
                                ++j;
                                found = true;
                            }
                        }
                        final int selectionStart4 = maxX;
                        this.caret = selectionStart4;
                        this.selectionEnd = selectionStart4;
                        this.selectionStart = selectionStart4;
                    }
                }
                this.findRenderStart();
            }
        }
        this.setFocused(true);
        return true;
    }
    
    @Override
    public void update(final int mouseX, final int mouseY) {
        this.caretCounter = (byte)(Minecraft.func_71410_x().field_71456_v.func_73834_c() - this.counterOffset & 0x3F);
    }
    
    @Override
    public void onMouseReleased(final int mouseX, final int mouseY) {
        if (!this.pressed) {
            final boolean focus = this.isFocused();
            this.setFocused(false);
            if (focus && !this.isFocused()) {
                this.onFocusLost();
            }
        }
        final boolean b = false;
        this.selecting = b;
        this.pressed = b;
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        this.drawModalRect(this.posX - 1, this.posY - 1, this.posX + this.sizeX + 1, this.posY + this.sizeY + 1, this.borderColor);
        this.drawModalRect(this.posX, this.posY, this.posX + this.sizeX, this.posY + this.sizeY, this.isEnabled() ? this.backgroundColor : this.disabledColor);
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
        boolean enableStencil = this.enableStencil;
        int bit = -1;
        if (enableStencil) {
            bit = MinecraftForgeClient.reserveStencilBit();
            if (bit == -1) {
                enableStencil = false;
            }
            else {
                GL11.glEnable(2960);
                this.drawStencil(this.posX + 1, this.posY + 1, this.posX + this.sizeX - 1, this.posY + this.sizeY - 1, 1 << bit);
            }
        }
        final FontRenderer font = this.getFontRenderer();
        final char[] text = this.text;
        final int startX = this.posX + 1 - (this.multiline ? this.renderStartX : 0);
        final int endX = this.sizeX - 1;
        final int startY = this.posY + 1 - this.renderStartY;
        final int endY = startY + font.field_78288_b;
        int drawY = this.renderStartY + Math.max(0, (this.sizeY - 2) / font.field_78288_b) * font.field_78288_b;
        if (enableStencil && this.sizeY - (drawY - this.renderStartY) > 2) {
            drawY += font.field_78288_b;
        }
        final int drawX = endX + (this.multiline ? this.renderStartX : 0);
        int i = this.multiline ? 0 : this.renderStartX;
        int width = 0;
        int height = 0;
        while (i <= this.textLength) {
            final boolean end = i == this.textLength;
            boolean draw = height >= this.renderStartY && width < drawX && height < drawY;
            int charW = 2;
            char c = '\0';
            Label_0790: {
                if (!end) {
                    c = text[i];
                    if (draw) {
                        charW = ((this.multiline && c == '\n') ? 2 : font.func_78263_a(c));
                    }
                    final int tWidth = width + charW;
                    if (this.multiline) {
                        if (!enableStencil) {
                            draw &= (width >= this.renderStartX);
                        }
                        draw &= (tWidth > this.renderStartX);
                    }
                    if (!enableStencil && tWidth > endX) {
                        draw = false;
                        if (!this.multiline) {
                            break;
                        }
                        if (c != '\n') {
                            break Label_0790;
                        }
                    }
                }
                final boolean drawCaret = draw && i == this.caret && (this.caretCounter & 0x1F) < 16 && this.isFocused();
                if (drawCaret) {
                    int caretEnd = width + 2;
                    if (this.caretInsert) {
                        caretEnd = width + charW;
                    }
                    this.drawModalRect(startX + width, startY - 1 + height, startX + caretEnd, endY + height, (0xFF000000 & this.defaultCaretColor) | (~this.defaultCaretColor & 0xFFFFFF));
                }
                if (draw && !end) {
                    final boolean selected = i >= this.selectionStart & i < this.selectionEnd;
                    if (selected) {
                        this.drawModalRect(startX + width, startY + height, startX + width + charW, endY + height, this.selectedLineColor);
                    }
                    if (c != '\n') {
                        font.func_78276_b(String.valueOf(c), startX + width, startY + height, selected ? this.selectedTextColor : this.textColor);
                    }
                }
                if (drawCaret) {
                    int caretEnd = width + 2;
                    if (this.caretInsert) {
                        caretEnd = width + charW;
                    }
                    GlStateManager.func_179147_l();
                    GlStateManager.func_179112_b(775, 0);
                    this.gui.drawSizedRect(startX + width, startY - 1 + height, startX + caretEnd, endY + height, -1);
                    GlStateManager.func_179084_k();
                }
                if (c == '\n') {
                    height += font.field_78288_b;
                    width = (charW = 0);
                    if (height > drawY) {
                        break;
                    }
                }
                width += charW;
                if (!this.multiline && width > endX) {
                    break;
                }
            }
            ++i;
        }
        if (enableStencil) {
            GL11.glDisable(2960);
            MinecraftForgeClient.releaseStencilBit(bit);
        }
    }
}
