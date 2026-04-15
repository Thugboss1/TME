// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.jei.gui;

import codechicken.nei.jei.EnumItemBrowser;
import codechicken.nei.config.OptionCycled;

public abstract class ItemBrowserButton extends OptionCycled
{
    public ItemBrowserButton(final String name) {
        super(name, EnumItemBrowser.values().length);
    }
    
    @Override
    public boolean cycle() {
        int next = this.value();
        do {
            next = (next + 1) % this.count;
        } while (!this.optionValid(next));
        if (next == this.value()) {
            return false;
        }
        this.getTag().setIntValue(next);
        this.setValue(EnumItemBrowser.values()[next]);
        return true;
    }
    
    protected abstract void setValue(final EnumItemBrowser p0);
    
    @Override
    public boolean optionValid(final int index) {
        return EnumItemBrowser.values()[index].isValid();
    }
}
