// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import codechicken.nei.util.NEIClientUtils;
import codechicken.nei.widget.TextField;

public class ItemQuantityField extends TextField
{
    public ItemQuantityField(final String ident) {
        super(ident);
        this.centered = true;
    }
    
    @Override
    public boolean isValid(final String string) {
        if (string.equals("")) {
            return true;
        }
        try {
            return Integer.parseInt(string) >= 0;
        }
        catch (final NumberFormatException nfe) {
            return false;
        }
    }
    
    public int intValue() {
        return this.intValue(this.text());
    }
    
    public int intValue(final String s) {
        try {
            return Integer.parseInt(s);
        }
        catch (final NumberFormatException nfe) {
            return 0;
        }
    }
    
    @Override
    public void loseFocus() {
        this.setText(Integer.toString(NEIClientConfig.getItemQuantity()));
    }
    
    @Override
    public void onTextChange(final String oldText) {
        if (this.intValue(oldText) != this.intValue()) {
            NEIClientUtils.setItemQuantity(this.intValue());
        }
    }
}
