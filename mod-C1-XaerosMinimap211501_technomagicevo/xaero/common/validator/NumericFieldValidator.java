// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.validator;

import net.minecraft.client.gui.GuiTextField;

public class NumericFieldValidator
{
    protected StringBuilder stringBuilder;
    
    public NumericFieldValidator() {
        this.stringBuilder = new StringBuilder();
    }
    
    protected boolean charIsValid(final char c, final int index) {
        return (c >= '0' && c <= '9') || (c == '-' && index == 0);
    }
    
    public void validate(final GuiTextField field) {
        final String text = field.func_146179_b();
        final char[] charArray = text.toCharArray();
        this.stringBuilder.delete(0, this.stringBuilder.length());
        boolean validated = true;
        for (int i = 0; i < charArray.length; ++i) {
            if (!this.charIsValid(charArray[i], i)) {
                validated = false;
            }
            else {
                this.stringBuilder.append(charArray[i]);
            }
        }
        validated = this.checkNumberFormat(validated);
        if (!validated) {
            field.func_146180_a(this.stringBuilder.toString());
        }
    }
    
    protected boolean checkNumberFormat(boolean validated) {
        boolean validFormat = false;
        while (!validFormat) {
            try {
                if (this.stringBuilder.length() != 0 && (this.stringBuilder.length() != 1 || this.stringBuilder.charAt(0) != '-')) {
                    Integer.parseInt(this.stringBuilder.toString());
                }
                validFormat = true;
            }
            catch (final NumberFormatException e) {
                this.stringBuilder.deleteCharAt(this.stringBuilder.length() - 1);
                validated = false;
            }
        }
        return validated;
    }
}
