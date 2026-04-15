// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum RenderingFormat
{
    PLAIN, 
    HTML;
    
    @NotNull
    public abstract String escape(@NotNull final String p0);
    
    static final class PLAIN extends RenderingFormat
    {
        @NotNull
        @Override
        public String escape(@NotNull final String string) {
            Intrinsics.checkParameterIsNotNull(string, "string");
            return string;
        }
        
        PLAIN(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
            super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1, null);
        }
    }
    
    static final class HTML extends RenderingFormat
    {
        @NotNull
        @Override
        public String escape(@NotNull final String string) {
            Intrinsics.checkParameterIsNotNull(string, "string");
            return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
        
        HTML(final String $enum_name_or_ordinal$0, final int $enum_name_or_ordinal$1) {
            super($enum_name_or_ordinal$0, $enum_name_or_ordinal$1, null);
        }
    }
}
