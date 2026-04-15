// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.export;

import net.minecraftforge.common.config.Property;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import net.minecraftforge.common.config.Configuration;

public final class ForgeExportConfig implements ExportConfig
{
    private static final String GENERAL_CATEGORY = "general";
    private static final String CACHE_CATEGORY = "cache";
    private static final String EXPORT_ITEM_NAMES_KEY = "exportItemNames";
    private static final boolean EXPORT_ITEM_NAMES_DEFAULT = true;
    private static final String EXPORT_ITEM_NAMES_DESCRIPTION = "If true, all registered items will be exported containing the internal minecraft name and the localized name to actually find the item you are using. This also contains the item representation of the blocks, but are missing items, which are too much to display e.g. FMP.";
    private static final String ENABLE_FORCE_REFRESH_KEY = "enableForceRefresh";
    private static final boolean ENABLE_FORCE_REFRESH_DEFAULT = false;
    private static final String ENABLE_FORCE_REFRESH_DESCRIPTION = "If true, the CSV exporting will always happen. This will not use the cache to reduce the computation.";
    private static final String ENABLE_CACHE_KEY = "enableCache";
    private static final boolean ENABLE_CACHE_DEFAULT = true;
    private static final String ENABLE_CACHE_DESCRIPTION = "Caching can save processing time, if there are a lot of items.";
    private static final String ENABLE_ADDITIONAL_INFO_KEY = "enableAdditionalInfo";
    private static final boolean ENABLE_ADDITIONAL_INFO_DEFAULT = false;
    private static final String ENABLE_ADDITIONAL_INFO_DESCRIPTION = "Will output more detailed information into the CSV like corresponding items";
    private static final String DIGEST_KEY = "digest";
    private static final String DIGEST_DEFAULT = "";
    private static final String DIGEST_DESCRIPTION = "Digest of all the mods and versions to check if a re-export of the item names is required.";
    private final boolean exportItemNamesEnabled;
    private final boolean cacheEnabled;
    private final boolean forceRefreshEnabled;
    private final boolean additionalInformationEnabled;
    private final String cache;
    private final Configuration config;
    
    public ForgeExportConfig(@Nonnull final Configuration config) {
        this.config = (Configuration)Preconditions.checkNotNull((Object)config);
        this.exportItemNamesEnabled = this.config.getBoolean("exportItemNames", "general", true, "If true, all registered items will be exported containing the internal minecraft name and the localized name to actually find the item you are using. This also contains the item representation of the blocks, but are missing items, which are too much to display e.g. FMP.");
        this.cacheEnabled = this.config.getBoolean("enableCache", "cache", true, "Caching can save processing time, if there are a lot of items.");
        this.additionalInformationEnabled = this.config.getBoolean("enableAdditionalInfo", "general", false, "Will output more detailed information into the CSV like corresponding items");
        this.cache = this.config.getString("digest", "cache", "", "Digest of all the mods and versions to check if a re-export of the item names is required.");
        this.forceRefreshEnabled = this.config.getBoolean("enableForceRefresh", "general", false, "If true, the CSV exporting will always happen. This will not use the cache to reduce the computation.");
    }
    
    @Override
    public boolean isExportingItemNamesEnabled() {
        return this.exportItemNamesEnabled;
    }
    
    @Override
    public boolean isCacheEnabled() {
        return this.cacheEnabled;
    }
    
    @Override
    public boolean isForceRefreshEnabled() {
        return this.forceRefreshEnabled;
    }
    
    @Override
    public boolean isAdditionalInformationEnabled() {
        return this.additionalInformationEnabled;
    }
    
    @Override
    public String getCache() {
        return this.cache;
    }
    
    @Override
    public void setCache(@Nonnull final String digest) {
        final Property digestProperty = this.config.get("cache", "digest", "");
        digestProperty.set(digest);
        this.config.save();
    }
    
    @Override
    public void save() {
        this.config.save();
    }
}
