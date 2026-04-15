// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.jei.gui;

import codechicken.nei.jei.JEIIntegrationManager;
import codechicken.nei.jei.EnumItemBrowser;

public class SearchBoxButton extends ItemBrowserButton
{
    public SearchBoxButton(final String name) {
        super(name);
    }
    
    @Override
    protected void setValue(final EnumItemBrowser itemBrowser) {
        JEIIntegrationManager.setSearchBoxOwner(itemBrowser);
    }
}
