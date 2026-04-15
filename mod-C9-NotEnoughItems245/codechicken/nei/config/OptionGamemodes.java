// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import codechicken.nei.LayoutManager;
import codechicken.lib.vec.Rectangle4i;

public class OptionGamemodes extends OptionStringSet
{
    public OptionGamemodes(final String name) {
        super(name);
        this.options.add("creative");
        this.options.add("creative+");
        this.options.add("adventure");
    }
    
    @Override
    public void drawIcons() {
        int x = this.buttonX();
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(132, 12, 12, 12));
        x += 24;
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(156, 12, 12, 12));
        x += 24;
        LayoutManager.drawIcon(x + 4, 4, new Rectangle4i(168, 12, 12, 12));
        x += 24;
    }
}
