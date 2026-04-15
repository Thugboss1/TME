// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import appeng.integration.abstraction.IJEI;

public class JEIModule implements IJEI
{
    private IJEI jei;
    
    public JEIModule() {
        this.jei = new Stub();
    }
    
    public void setJei(final IJEI jei) {
        this.jei = jei;
    }
    
    public IJEI getJei() {
        return this.jei;
    }
    
    @Override
    public String getSearchText() {
        return this.jei.getSearchText();
    }
    
    @Override
    public void setSearchText(final String searchText) {
        this.jei.setSearchText(searchText);
    }
    
    @Override
    public boolean isEnabled() {
        return this.jei.isEnabled();
    }
}
