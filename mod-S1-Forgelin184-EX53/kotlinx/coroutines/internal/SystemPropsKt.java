// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 4, d1 = { "kotlinx/coroutines/internal/SystemPropsKt__SystemPropsKt", "kotlinx/coroutines/internal/SystemPropsKt__SystemProps_commonKt" })
public final class SystemPropsKt
{
    public static final int getAVAILABLE_PROCESSORS() {
        return SystemPropsKt__SystemPropsKt.getAVAILABLE_PROCESSORS();
    }
    
    @Nullable
    public static final String systemProp(@NotNull final String propertyName) {
        return SystemPropsKt__SystemPropsKt.systemProp(propertyName);
    }
    
    public static final boolean systemProp(@NotNull final String propertyName, final boolean defaultValue) {
        return SystemPropsKt__SystemProps_commonKt.systemProp(propertyName, defaultValue);
    }
    
    public static final int systemProp(@NotNull final String propertyName, final int defaultValue, final int minValue, final int maxValue) {
        return SystemPropsKt__SystemProps_commonKt.systemProp(propertyName, defaultValue, minValue, maxValue);
    }
    
    public static final long systemProp(@NotNull final String propertyName, final long defaultValue, final long minValue, final long maxValue) {
        return SystemPropsKt__SystemProps_commonKt.systemProp(propertyName, defaultValue, minValue, maxValue);
    }
}
