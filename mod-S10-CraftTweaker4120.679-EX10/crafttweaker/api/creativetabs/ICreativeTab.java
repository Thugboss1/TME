// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.creativetabs;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.creativetabs.ICreativeTab")
@ZenRegister
public interface ICreativeTab
{
    @ZenMethod
    void setBackgroundImageName(final String p0);
    
    @ZenGetter("searchBarWidth")
    int getSearchBarWidth();
    
    @ZenGetter("tabLabel")
    String getTabLabel();
    
    @ZenMethod
    void setNoScrollBar();
    
    @ZenMethod
    void setNoTitle();
    
    Object getInternal();
}
