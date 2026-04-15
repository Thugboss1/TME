// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import codechicken.nei.LayoutManager;
import org.lwjgl.input.Keyboard;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.client.gui.GuiScreen;
import codechicken.lib.gui.GuiDraw;

public abstract class TextField extends Widget
{
    private String text;
    public boolean centered;
    public long backdowntime;
    public int backs;
    public String identifier;
    public int cursorCounter;
    
    public TextField(final String ident) {
        this.text = "";
        this.identifier = ident;
    }
    
    public int getTextColour() {
        return this.focused() ? -2039584 : -7303024;
    }
    
    public void drawBox() {
        GuiDraw.drawRect(this.x, this.y, this.w, this.h, -6250336);
        GuiDraw.drawRect(this.x + 1, this.y + 1, this.w - 2, this.h - 2, -16777216);
    }
    
    @Override
    public void draw(final int mousex, final int mousey) {
        this.drawBox();
        String drawtext = this.text;
        int textWidth;
        try {
            while ((textWidth = GuiDraw.getStringWidth(drawtext)) > this.w - 14) {
                drawtext = drawtext.substring(1);
            }
        }
        catch (final Exception e) {
            return;
        }
        if (this.focused() && this.cursorCounter / 6 % 2 == 0) {
            drawtext += '_';
        }
        final int textx = this.centered ? (this.x + (this.w - textWidth) / 2) : (this.x + 4);
        final int texty = this.y + (this.h + 1) / 2 - 3;
        GuiDraw.drawString(drawtext, textx, texty, this.getTextColour());
    }
    
    @Override
    public void onGuiClick(final int mousex, final int mousey) {
        if (!this.contains(mousex, mousey)) {
            this.setFocus(false);
        }
    }
    
    @Override
    public boolean handleClick(final int mousex, final int mousey, final int button) {
        if (button == 1) {
            this.setText("");
        }
        this.setFocus(true);
        return true;
    }
    
    @Override
    public boolean handleKeyPress(final int keyID, final char keyChar) {
        if (!this.focused()) {
            return false;
        }
        if (keyID == 14) {
            if (this.text.length() > 0) {
                this.setText(this.text.substring(0, this.text.length() - 1));
                this.backdowntime = System.currentTimeMillis();
            }
        }
        else if (keyID == 28 || keyID == 1) {
            this.setFocus(false);
            this.onExit();
        }
        else if (keyChar == '\u0016') {
            String pastestring = GuiScreen.func_146277_j();
            if (pastestring == null) {
                pastestring = "";
            }
            if (this.isValid(this.text + pastestring)) {
                this.setText(this.text + pastestring);
            }
        }
        else if (this.isValid(this.text + keyChar)) {
            this.setText(this.text + keyChar);
        }
        return true;
    }
    
    public void onExit() {
    }
    
    public abstract void onTextChange(final String p0);
    
    public boolean isValid(final String string) {
        return ChatAllowedCharacters.func_71566_a(string.charAt(string.length() - 1));
    }
    
    @Override
    public void update() {
        ++this.cursorCounter;
        if (this.backdowntime > 0L) {
            if (Keyboard.isKeyDown(14) && this.text.length() > 0) {
                if (System.currentTimeMillis() - this.backdowntime > 200.0f / (1.0f + this.backs * 0.3f)) {
                    this.setText(this.text.substring(0, this.text.length() - 1));
                    this.backdowntime = System.currentTimeMillis();
                    ++this.backs;
                }
            }
            else {
                this.backdowntime = 0L;
                this.backs = 0;
            }
        }
    }
    
    public void setText(final String s) {
        final String oldText = this.text;
        this.text = this.filterText(s);
        this.onTextChange(oldText);
    }
    
    public void setText(final String s, final boolean updateJEI) {
        if (updateJEI) {
            this.setText(s);
        }
        else {
            this.text = this.filterText(s);
        }
    }
    
    public String filterText(final String s) {
        return s;
    }
    
    public void setFocus(final boolean focus) {
        if (focus) {
            LayoutManager.setInputFocused(this);
        }
        else if (this.focused()) {
            LayoutManager.setInputFocused(null);
        }
    }
    
    public boolean focused() {
        return LayoutManager.getInputFocused() == this;
    }
    
    public String text() {
        return this.text;
    }
}
