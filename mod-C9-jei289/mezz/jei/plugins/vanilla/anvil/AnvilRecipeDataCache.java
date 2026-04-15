// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.anvil;

import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;

public class AnvilRecipeDataCache
{
    private static final LoadingCache<AnvilRecipeWrapper, AnvilRecipeDisplayData> cachedDisplayData;
    
    public static AnvilRecipeDisplayData getDisplayData(final AnvilRecipeWrapper recipeWrapper) {
        return (AnvilRecipeDisplayData)AnvilRecipeDataCache.cachedDisplayData.getUnchecked((Object)recipeWrapper);
    }
    
    static {
        cachedDisplayData = CacheBuilder.newBuilder().maximumSize(25L).build((CacheLoader)new CacheLoader<AnvilRecipeWrapper, AnvilRecipeDisplayData>() {
            public AnvilRecipeDisplayData load(final AnvilRecipeWrapper key) {
                return new AnvilRecipeDisplayData();
            }
        });
    }
}
