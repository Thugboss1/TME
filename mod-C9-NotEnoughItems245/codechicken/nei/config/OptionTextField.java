// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import codechicken.lib.vec.Rectangle4i;
import java.util.List;
import codechicken.lib.gui.GuiDraw;
import codechicken.nei.widget.TextField;

public class OptionTextField extends Option
{
    private boolean focused;
    private TextField textField;
    
    public OptionTextField(final String name) {
        super(name);
        this.focused = false;
        this.textField = new TextField("") {
            @Override
            public boolean isValid(final String string) {
                return super.isValid(string) && OptionTextField.this.isValidInput(string);
            }
            
            @Override
            public void onTextChange(final String oldText) {
                if (this.focused() && OptionTextField.this.isValidValue(this.text()) && (!OptionTextField.this.defaulting() || !this.text().equals(OptionTextField.this.getTag().getValue()))) {
                    OptionTextField.this.getTag().setValue(this.text());
                }
            }
            
            @Override
            public boolean focused() {
                return OptionTextField.this.focused;
            }
            
            @Override
            public void setFocus(final boolean focus) {
                if (!focus && !OptionTextField.this.isValidValue(this.text())) {
                    this.setText(OptionTextField.this.renderTag().getValue());
                }
                OptionTextField.this.focused = focus;
            }
        };
        this.textField.h = 20;
    }
    
    @Override
    public void onAdded(final GuiOptionList.OptionScrollSlot slot) {
        super.onAdded(slot);
    }
    
    @Override
    public void update() {
        this.textField.update();
        if (!this.textField.focused()) {
            this.textField.setText(this.renderTag().getValue());
        }
    }
    
    public String getPrefix() {
        return this.translateN(this.name, new Object[0]);
    }
    
    @Override
    public void draw(final int mousex, final int mousey, final float frame) {
        GuiDraw.drawString(this.getPrefix(), 10, 6, -1);
        this.textField.w = this.slot.slotWidth() - GuiDraw.getStringWidth(this.getPrefix()) - 16;
        this.textField.x = this.slot.slotWidth() - this.textField.w;
        this.textField.draw(mousex, mousey);
    }
    
    @Override
    public void keyTyped(final char c, final int keycode) {
        this.textField.handleKeyPress(keycode, c);
    }
    
    @Override
    public void mouseClicked(final int mousex, final int mousey, final int button) {
        if (this.textField.contains(mousex, mousey)) {
            this.textField.handleClick(mousex, mousey, button);
        }
    }
    
    @Override
    public void onMouseClicked(final int mousex, final int mousey, final int button) {
        this.textField.onGuiClick(mousex, mousey);
    }
    
    @Override
    public List<String> handleTooltip(final int mousex, final int mousey, final List<String> currenttip) {
        if (new Rectangle4i(10, 0, this.textField.x - 10, 20).contains(mousex, mousey)) {
            final String tip = this.translateN(this.name + ".tip", new Object[0]);
            if (!tip.equals(this.name + ".tip")) {
                currenttip.add(tip);
            }
        }
        return currenttip;
    }
    
    public boolean isValidInput(final String s) {
        return true;
    }
    
    public boolean isValidValue(final String s) {
        return true;
    }
}
