// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.research.theorycraft;

import thecodex6824.thaumicaugmentation.common.TAConfigHolder;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import com.google.common.collect.ImmutableSet;

public final class CardHelper
{
    private static ImmutableSet<String> BLOCKED;
    
    private CardHelper() {
    }
    
    private static void updateBlockList() {
        CardHelper.BLOCKED = (ImmutableSet<String>)ImmutableSet.copyOf((Object[])TAConfig.deniedCategories.getValue());
    }
    
    public static boolean isCategoryBlocked(final String category) {
        return CardHelper.BLOCKED.contains((Object)category);
    }
    
    public static boolean removeBlockedCategories(final Collection<String> removeFrom) {
        return removeFrom.removeAll((Collection<?>)CardHelper.BLOCKED);
    }
    
    static {
        CardHelper.BLOCKED = (ImmutableSet<String>)ImmutableSet.of();
        TAConfigHolder.addListener(CardHelper::updateBlockList);
        updateBlockList();
    }
}
