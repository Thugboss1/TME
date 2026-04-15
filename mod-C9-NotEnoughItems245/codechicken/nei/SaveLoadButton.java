// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import codechicken.lib.gui.GuiDraw;
import org.lwjgl.input.Keyboard;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.client.gui.GuiScreen;
import codechicken.nei.util.NEIClientUtils;
import codechicken.nei.widget.Button;

public abstract class SaveLoadButton extends Button
{
    public boolean saved;
    public long backdowntime;
    public int backs;
    public int cursorCounter;
    public boolean focused;
    
    public SaveLoadButton(final String s) {
        super(s);
    }
    
    @Override
    public boolean handleClick(final int mousex, final int mousey, final int button) {
        if (button == 1) {
            this.label = "";
            this.onTextChange();
            this.focused = true;
            NEIClientUtils.playClickSound();
            return true;
        }
        return super.handleClick(mousex, mousey, button);
    }
    
    public abstract void onTextChange();
    
    @Override
    public void onGuiClick(final int i, final int j) {
        if (!this.contains(i, j)) {
            this.focused = false;
        }
    }
    
    @Override
    public boolean handleKeyPress(final int keyID, final char keyChar) {
        if (!this.focused) {
            return false;
        }
        if (keyID == 14) {
            if (this.label.length() > 0) {
                this.label = this.label.substring(0, this.label.length() - 1);
                this.onTextChange();
                this.backdowntime = System.currentTimeMillis();
            }
        }
        else if (keyID == 28) {
            this.focused = false;
        }
        else if (keyChar == '\u0016') {
            String pastestring = GuiScreen.func_146277_j();
            if (pastestring == null) {
                pastestring = "";
            }
            this.label += pastestring;
            this.onTextChange();
        }
        else if (ChatAllowedCharacters.func_71566_a(keyChar)) {
            this.label += keyChar;
            this.onTextChange();
        }
        return true;
    }
    
    @Override
    public void update() {
        ++this.cursorCounter;
        if (this.backdowntime > 0L) {
            if (Keyboard.isKeyDown(14) && this.label.length() > 5) {
                if (System.currentTimeMillis() - this.backdowntime > 200.0f / (1.0f + this.backs * 0.3f)) {
                    this.label = this.label.substring(0, this.label.length() - 1);
                    this.onTextChange();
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
    
    @Override
    public void draw(final int mousex, final int mousey) {
        super.draw(mousex, mousey);
        if (this.focused && this.cursorCounter / 6 % 2 == 0) {
            GuiDraw.drawString("_", this.x + (this.w + GuiDraw.getStringWidth(this.getRenderLabel())) / 2, this.y + (this.h - 8) / 2, -1);
        }
    }
    
    @Override
    public String getRenderLabel() {
        return NEIClientUtils.translate(this.saved ? "load" : "save", new Object[0]) + " " + this.label;
    }
}
