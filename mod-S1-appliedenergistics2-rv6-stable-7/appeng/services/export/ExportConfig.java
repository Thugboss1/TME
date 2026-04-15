// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.export;

import javax.annotation.Nonnull;

public interface ExportConfig
{
    boolean isExportingItemNamesEnabled();
    
    boolean isCacheEnabled();
    
    boolean isForceRefreshEnabled();
    
    boolean isAdditionalInformationEnabled();
    
    String getCache();
    
    void setCache(@Nonnull final String p0);
    
    void save();
}
