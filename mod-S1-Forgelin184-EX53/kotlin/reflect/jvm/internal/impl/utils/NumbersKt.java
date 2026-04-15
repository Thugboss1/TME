// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class NumbersKt
{
    @NotNull
    public static final NumberWithRadix extractRadix(@NotNull final String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        NumberWithRadix numberWithRadix;
        if (StringsKt__StringsJVMKt.startsWith$default(value, "0x", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(value, "0X", false, 2, null)) {
            final String substring = value.substring(2);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
            numberWithRadix = new NumberWithRadix(substring, 16);
        }
        else if (StringsKt__StringsJVMKt.startsWith$default(value, "0b", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(value, "0B", false, 2, null)) {
            final String substring2 = value.substring(2);
            Intrinsics.checkExpressionValueIsNotNull(substring2, "(this as java.lang.String).substring(startIndex)");
            numberWithRadix = new NumberWithRadix(substring2, 2);
        }
        else {
            numberWithRadix = new NumberWithRadix(value, 10);
        }
        return numberWithRadix;
    }
}
