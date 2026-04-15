// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.gui;

import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.client.gui.GuiScreen;

public class GuiCCTextField extends GuiWidget
{
    private String text;
    private boolean isFocused;
    private boolean isEnabled;
    public int maxStringLength;
    public int cursorCounter;
    public String actionCommand;
    private String allowedCharacters;
    
    public GuiCCTextField(final int x, final int y, final int width, final int height, final String text) {
        super(x, y, width, height);
        this.isFocused = false;
        this.isEnabled = true;
        this.text = text;
    }
    
    public GuiCCTextField setActionCommand(final String s) {
        this.actionCommand = s;
        return this;
    }
    
    public void setText(final String s) {
        if (s.equals(this.text)) {
            return;
        }
        final String oldText = this.text;
        this.text = s;
        this.onTextChanged(oldText);
    }
    
    public void onTextChanged(final String oldText) {
    }
    
    public final String getText() {
        return this.text;
    }
    
    public final boolean isEnabled() {
        return this.isEnabled;
    }
    
    public void setEnabled(final boolean b) {
        this.isEnabled = b;
        if (!this.isEnabled && this.isFocused) {
            this.setFocused(false);
        }
    }
    
    public final boolean isFocused() {
        return this.isFocused;
    }
    
    @Override
    public void update() {
        ++this.cursorCounter;
    }
    
    @Override
    public void keyTyped(final char c, final int keycode) {
        if (!this.isEnabled || !this.isFocused) {
            return;
        }
        if (c == '\u0016') {
            final String s = GuiScreen.func_146277_j();
            if (s == null || s.equals("")) {
                return;
            }
            for (int i = 0; i < s.length(); ++i) {
                if (this.text.length() == this.maxStringLength) {
                    return;
                }
                final char tc = s.charAt(i);
                if (this.canAddChar(tc)) {
                    this.setText(this.text + tc);
                }
            }
        }
        if (keycode == 28) {
            this.setFocused(false);
            this.sendAction(this.actionCommand, this.getText());
        }
        if (keycode == 14 && this.text.length() > 0) {
            this.setText(this.text.substring(0, this.text.length() - 1));
        }
        if ((this.text.length() < this.maxStringLength || this.maxStringLength == 0) && this.canAddChar(c)) {
            this.setText(this.text + c);
        }
    }
    
    public boolean canAddChar(final char c) {
        return (this.allowedCharacters == null) ? ChatAllowedCharacters.func_71566_a(c) : (this.allowedCharacters.indexOf(c) >= 0);
    }
    
    @Override
    public void mouseClicked(final int x, final int y, final int button) {
        if (this.isEnabled && this.pointInside(x, y)) {
            this.setFocused(true);
            if (button == 1) {
                this.setText("");
            }
        }
        else {
            this.setFocused(false);
        }
    }
    
    public void setFocused(final boolean focus) {
        if (focus == this.isFocused) {
            return;
        }
        this.isFocused = focus;
        this.onFocusChanged();
    }
    
    public void onFocusChanged() {
        if (this.isFocused) {
            this.cursorCounter = 0;
        }
    }
    
    @Override
    public void draw(final int i, final int j, final float f) {
        this.drawBackground();
        this.drawText();
    }
    
    public void drawBackground() {
        func_73734_a(this.x - 1, this.y - 1, this.x + this.width + 1, this.y + this.height + 1, -6250336);
        func_73734_a(this.x, this.y, this.x + this.width, this.y + this.height, -16777216);
    }
    
    public String getDrawText() {
        String s = this.getText();
        if (this.isEnabled && this.isFocused && this.cursorCounter / 6 % 2 == 0) {
            s += "_";
        }
        return s;
    }
    
    public void drawText() {
        this.func_73731_b(this.fontRenderer, this.getDrawText(), this.x + 4, this.y + this.height / 2 - 4, this.getTextColour());
    }
    
    public int getTextColour() {
        return this.isEnabled ? 14737632 : 7368816;
    }
    
    public GuiCCTextField setMaxStringLength(final int i) {
        this.maxStringLength = i;
        return this;
    }
    
    public GuiCCTextField setAllowedCharacters(final String s) {
        this.allowedCharacters = s;
        return this;
    }
}
