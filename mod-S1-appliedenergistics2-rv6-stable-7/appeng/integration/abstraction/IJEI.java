// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.abstraction;

import appeng.integration.IIntegrationModule;

public interface IJEI extends IIntegrationModule
{
    default String getSearchText() {
        return "";
    }
    
    default void setSearchText(final String searchText) {
    }
    
    public static class Stub extends IIntegrationModule.Stub implements IJEI
    {
    }
}
