// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.collection;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.NonNullList;

public class NonNullLists
{
    private static final NonNullList<?> EMPTY_NN_LIST;
    
    public static <T> NonNullList<T> wrapNonnull(final List<T> delegate) {
        return new DelegatingNonNullList<T>(delegate);
    }
    
    public static <T> NonNullList<T> emptyNonnullList() {
        return (NonNullList<T>)NonNullLists.EMPTY_NN_LIST;
    }
    
    public static <T> NonNullList<T> nonnullListOf(final T element) {
        return wrapNonnull((List<T>)Collections.singletonList((T)element));
    }
    
    public static <T> NonNullList<T> nonnullListOf(final T first, final T... elements) {
        return wrapNonnull((List<T>)Lists.asList((Object)first, (Object[])elements));
    }
    
    static {
        EMPTY_NN_LIST = wrapNonnull(Collections.emptyList());
    }
    
    private static class DelegatingNonNullList<T> extends NonNullList<T>
    {
        DelegatingNonNullList(final List<T> delegate) {
            super((List)delegate, (Object)null);
        }
    }
}
