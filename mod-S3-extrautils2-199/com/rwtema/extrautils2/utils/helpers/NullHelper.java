// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.function.Function;
import com.rwtema.extrautils2.ExtraUtils2;
import java.util.Optional;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public class NullHelper
{
    public static final Object dummy;
    
    @Nullable
    public static <T> T nullable(@Nullable final T t) {
        if (NullHelper.dummy != null) {
            return (T)NullHelper.dummy;
        }
        return t;
    }
    
    public static boolean checkShouldBeNull(@Nullable final Object obj) {
        return obj != NullHelper.dummy;
    }
    
    public static <T> Optional<T> deobfOptional(final Supplier<T> supplier) {
        return ExtraUtils2.deobf_folder ? Optional.of(supplier.get()) : Optional.empty();
    }
    
    public static <T, P> Optional<T> deobfOptional(final Function<P, T> func, final P parameter) {
        return ExtraUtils2.deobf_folder ? Optional.of(func.apply(parameter)) : Optional.empty();
    }
    
    public static <T, R> R ifelse(final T t, final Function<T, R> notNull, final Supplier<R> isNull) {
        return (t == null) ? isNull.get() : notNull.apply(t);
    }
    
    static {
        dummy = null;
    }
}
