// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.List;

public class ListHelper
{
    public static <K> int replace(final List<K> list, final Predicate<K> matcher, final Function<K, K> replacer) {
        int c = 0;
        for (int i = 0; i < list.size(); ++i) {
            final K k = list.get(i);
            if (matcher.test(k)) {
                final K v = replacer.apply(k);
                if (v == null) {
                    list.remove(i);
                    --i;
                }
                else {
                    list.set(i, v);
                }
                ++c;
            }
        }
        return c;
    }
}
