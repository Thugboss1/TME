// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.function.IntFunction;
import org.apache.commons.lang3.ArrayUtils;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.function.Function;

public class ArrayHelper
{
    public static <T, R> R[] map(final Function<T, R> func, final T... ts) {
        return collect(stream(ts).map((Function<? super T, ? extends R>)func));
    }
    
    public static <T, R> List<R> map(final Function<T, R> func, final List<T> ts) {
        return ts.stream().map((Function<? super Object, ?>)func).collect((Collector<? super Object, ?, List<R>>)Collectors.toList());
    }
    
    public static <T> Stream<T> stream(final T... ts) {
        return Arrays.stream(ts);
    }
    
    public static <T> T[] collect(final Stream<T> str) {
        return (T[])str.collect((Collector<? super T, ?, List<? super T>>)Collectors.toList()).toArray();
    }
    
    public static <T> T[] newArray(final Class<T> type, final int length) {
        return (T[])Array.newInstance(type, length);
    }
    
    public static <T> T[] merge(final T[] a, final T... ts) {
        return (T[])ArrayUtils.addAll((Object[])a, (Object[])ts);
    }
    
    public static <T> T[] merge(T[] a, final T[]... tmat) {
        for (final T[] ts : tmat) {
            a = merge(a, ts);
        }
        return a;
    }
    
    public static <SRC, DST> DST[] transform(final SRC[] src, final Function<SRC, DST> transformer, final IntFunction<DST[]> arrayFactory) {
        final DST[] dst = arrayFactory.apply(src.length);
        for (int i = 0; i < src.length; ++i) {
            dst[i] = transformer.apply(src[i]);
        }
        return dst;
    }
}
