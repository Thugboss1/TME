// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.HashMap;
import java.util.function.Function;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.EnumMap;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.Collection;
import org.apache.commons.lang3.tuple.MutablePair;
import java.util.Objects;
import java.util.LinkedList;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import java.util.stream.Collector;

public class XUCollectorHelper
{
    public static <E> Collector<E, ?, List<Pair<E, Integer>>> runs() {
        return Collector.of((Supplier<?>)LinkedList::new, (pairs, e) -> {
            if (!pairs.isEmpty()) {
                final Pair lastValue = pairs.peekLast();
                final Object o;
                if (Objects.equals(e, ((Pair)o).getKey())) {
                    lastValue.setValue((Object)((int)lastValue.getValue() + 1));
                    return;
                }
            }
            pairs.add(new MutablePair(e, (Object)1));
        }, (pairs, pairs2) -> {
            if (pairs.isEmpty()) {
                return pairs2;
            }
            else if (pairs2.isEmpty()) {
                return pairs;
            }
            else {
                final Pair last = pairs.peekLast();
                final Pair first = pairs2.peekFirst();
                if (Objects.equals(last.getValue(), first.getValue())) {
                    final Pair first2 = pairs2.pollFirst();
                    last.setValue((Object)((int)last.getValue() + (int)first2.getValue()));
                }
                pairs.addAll(pairs2);
                return pairs;
            }
        }, pairs -> pairs.stream().map(t -> Pair.of(t.getLeft(), t.getRight())).collect(Collectors.toList()), new Collector.Characteristics[0]);
    }
    
    public static <E extends Enum<E>> Collector<E, ?, EnumMap<E, Integer>> tabulate(final Class<E> clazz) {
        return Collector.of(() -> new int[((Enum[])clazz.getEnumConstants()).length], (array, e) -> {
            e.ordinal();
            final int n;
            ++array[n];
        }, (array1, array2) -> {
            for (int i = 0; i < array2.length; ++i) {
                final int n2;
                array1[n2] += array2[i];
            }
            return array1;
        }, array -> {
            final EnumMap<Object, Integer> map = new EnumMap<Object, Integer>(clazz);
            for (int j = 0; j < array.length; ++j) {
                map.put(((Enum[])clazz.getEnumConstants())[j], array[j]);
            }
            return map;
        }, new Collector.Characteristics[0]);
    }
    
    public static <V> Collector<V, ?, TObjectIntHashMap<V>> tabulate() {
        return (Collector<V, ?, TObjectIntHashMap<V>>)Collector.of((Supplier<?>)TObjectIntHashMap::new, (map, v) -> map.adjustOrPutValue(v, 1, 1), (mapA, mapB) -> {
            mapA.forEachEntry((a, b) -> {
                mapB.adjustOrPutValue(a, b, b);
                return true;
            });
            return mapA;
        }, new Collector.Characteristics[0]);
    }
    
    public static <T, K, V> Collector<T, ?, HashMap<K, V>> toHashMap(final Function<T, K> getKey, final Function<T, V> getValue) {
        return (Collector<T, ?, HashMap<K, V>>)Collector.of((Supplier<?>)HashMap::new, (kvHashMap, t) -> kvHashMap.put(getKey.apply(t), getValue.apply(t)), (kvHashMap, kvHashMap2) -> {
            kvHashMap.putAll(kvHashMap2);
            return kvHashMap;
        }, new Collector.Characteristics[0]);
    }
    
    public static <K, V> Collector<K, ImmutableMap.Builder<K, V>, ImmutableMap<K, V>> makeMap(final Function<K, V> function) {
        return Collector.of(ImmutableMap::builder, (kvBuilder, k) -> kvBuilder.put(k, function.apply(k)), (kvBuilder, kvBuilder2) -> kvBuilder.putAll((Map)kvBuilder2.build()), ImmutableMap.Builder::build, new Collector.Characteristics[0]);
    }
}
