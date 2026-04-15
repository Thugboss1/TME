// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import com.google.common.base.Strings;
import mezz.jei.api.IJeiRuntime;
import appeng.integration.abstraction.IJEI;

class JeiRuntimeAdapter implements IJEI
{
    private final IJeiRuntime runtime;
    
    JeiRuntimeAdapter(final IJeiRuntime jeiRuntime) {
        this.runtime = jeiRuntime;
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
    
    @Override
    public String getSearchText() {
        return Strings.nullToEmpty(this.runtime.getIngredientFilter().getFilterText());
    }
    
    @Override
    public void setSearchText(final String searchText) {
        this.runtime.getIngredientFilter().setFilterText(Strings.nullToEmpty(searchText));
    }
}
