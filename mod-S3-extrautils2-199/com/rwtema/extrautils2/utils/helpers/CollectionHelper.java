// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import gnu.trove.list.array.TCharArrayList;
import com.rwtema.extrautils2.compatibility.StackHelper;
import org.apache.commons.lang3.tuple.Pair;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.ConcurrentModificationException;
import javax.annotation.Nullable;
import gnu.trove.iterator.TObjectIntIterator;
import gnu.trove.map.TObjectIntMap;
import gnu.trove.iterator.TIntObjectIterator;
import gnu.trove.map.TIntObjectMap;
import gnu.trove.iterator.TObjectFloatIterator;
import gnu.trove.map.TObjectFloatMap;
import java.util.Random;
import com.rwtema.extrautils2.utils.XURandom;
import java.util.EnumSet;
import com.rwtema.extrautils2.utils.datastructures.FunctionABBool;
import java.util.EnumMap;
import java.util.function.Function;
import java.util.Map;
import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import gnu.trove.strategy.HashingStrategy;

public class CollectionHelper
{
    public static final char[] CHAR_DIGITS;
    public static final String[] STRING_DIGITS;
    public static HashingStrategy<ItemStack> HASHING_STRATEGY_ITEMSTACK_ITEM;
    public static HashingStrategy<ItemStack> HASHING_STRATEGY_ITEMSTACK;
    
    public static <K, V> HashMap<K, V> newHashMap(final Object... objects) {
        final HashMap<K, V> map = new HashMap<K, V>();
        for (int i = 0; i < objects.length; i += 2) {
            map.put((K)objects[i], (V)objects[i + 1]);
        }
        return map;
    }
    
    public static <K, V> ImmutableMap<K, V> newConstMap(final Object... objects) {
        final ImmutableMap.Builder<K, V> builder = (ImmutableMap.Builder<K, V>)ImmutableMap.builder();
        for (int i = 0; i < objects.length; i += 2) {
            builder.put(objects[i], objects[i + 1]);
        }
        return (ImmutableMap<K, V>)builder.build();
    }
    
    public static <T> Iterable<T> removeNulls(final Iterable<T> iterable) {
        return new Iterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    Iterator<T> iterator = iterable.iterator();
                    T next;
                    
                    @Override
                    public boolean hasNext() {
                        while (this.next == null) {
                            if (!this.iterator.hasNext()) {
                                return false;
                            }
                            this.next = this.iterator.next();
                        }
                        return true;
                    }
                    
                    @Override
                    public T next() {
                        return this.next;
                    }
                    
                    @Override
                    public void remove() {
                    }
                };
            }
        };
    }
    
    public static <K, V, T extends Map<K, V>> T populateMap(final T map, final Object... objects) {
        for (int i = 0; i < objects.length; i += 2) {
            map.put((K)objects[i], (V)objects[i + 1]);
        }
        return map;
    }
    
    public static <K extends Enum<K>, V> EnumMap<K, V> populateEnumMap(final Class<K> clazz, final Function<K, V> function) {
        final EnumMap<K, V> map = new EnumMap<K, V>(clazz);
        for (final K k : clazz.getEnumConstants()) {
            map.put(k, function.apply(k));
        }
        return map;
    }
    
    public static <K extends Enum<K>> EnumMap<K, EnumSet<K>> populateEnumMultiMap(final Class<K> clazz, final FunctionABBool<K, K> function) {
        final EnumMap<K, EnumSet<K>> map = new EnumMap<K, EnumSet<K>>(clazz);
        for (final K input : clazz.getEnumConstants()) {
            final EnumSet<K> set = EnumSet.noneOf(clazz);
            for (final K k2 : clazz.getEnumConstants()) {
                if (function.apply(input, k2)) {
                    set.add(k2);
                }
            }
            map.put(input, set);
        }
        return map;
    }
    
    public static <K> K getRandomElementArray(final K[] ks) {
        final int i = XURandom.rand.nextInt(ks.length);
        return ks[i];
    }
    
    @SafeVarargs
    public static <K> K getRandomElementMulti(final K a, final K... ks) {
        final int i = XURandom.rand.nextInt(ks.length + 1);
        if (i == 0) {
            return a;
        }
        return ks[i - 1];
    }
    
    public static <K> K getRandomElement(final Iterable<K> iterable) {
        return getRandomElement(iterable, XURandom.rand);
    }
    
    public static <K> K getRandomElement(final Iterable<K> iterable, final Random rand) {
        K r = null;
        int t = 0;
        for (final K k : iterable) {
            if (++t == 1 || rand.nextInt(t) == 0) {
                r = k;
            }
        }
        return r;
    }
    
    public static <T> Iterable<ObjectFloatEntry<T>> iterateTOF(final TObjectFloatMap<T> v) {
        return () -> new Iterator<ObjectFloatEntry<Object>>() {
            final TObjectFloatIterator iterator;
            ObjectFloatEntry entry;
            final /* synthetic */ TObjectFloatMap val$v;
            
            {
                this.iterator = this.val$v.iterator();
                this.entry = new ObjectFloatEntry<Object>() {
                    @Override
                    public Object getKey() {
                        return Iterator.this.iterator.key();
                    }
                    
                    @Override
                    public float getValue() {
                        return Iterator.this.iterator.value();
                    }
                };
            }
            
            @Override
            public boolean hasNext() {
                return this.iterator.hasNext();
            }
            
            @Override
            public ObjectFloatEntry<Object> next() {
                this.iterator.advance();
                return this.entry;
            }
        };
    }
    
    public static <T> Iterable<ObjectIntEntry<T>> iterateTIO(final TIntObjectMap<T> v) {
        return () -> new Iterator<ObjectIntEntry<Object>>() {
            final TIntObjectIterator iterator;
            ObjectIntEntry entry;
            final /* synthetic */ TIntObjectMap val$v;
            
            {
                this.iterator = this.val$v.iterator();
                this.entry = new ObjectIntEntry<Object>() {
                    @Override
                    public Object getObject() {
                        return Iterator.this.iterator.value();
                    }
                    
                    @Override
                    public int getInt() {
                        return Iterator.this.iterator.key();
                    }
                };
            }
            
            @Override
            public boolean hasNext() {
                return this.iterator.hasNext();
            }
            
            @Override
            public ObjectIntEntry<Object> next() {
                this.iterator.advance();
                return this.entry;
            }
        };
    }
    
    public static <T> Iterable<ObjectIntEntry<T>> iterateTOI(final TObjectIntMap<T> v) {
        return () -> new Iterator<ObjectIntEntry<Object>>() {
            final TObjectIntIterator iterator;
            ObjectIntEntry entry;
            final /* synthetic */ TObjectIntMap val$v;
            
            {
                this.iterator = this.val$v.iterator();
                this.entry = new ObjectIntEntry<Object>() {
                    @Override
                    public Object getObject() {
                        return Iterator.this.iterator.key();
                    }
                    
                    @Override
                    public int getInt() {
                        return Iterator.this.iterator.value();
                    }
                };
            }
            
            @Override
            public boolean hasNext() {
                return this.iterator.hasNext();
            }
            
            @Override
            public ObjectIntEntry<Object> next() {
                this.iterator.advance();
                return this.entry;
            }
        };
    }
    
    public static <T> Iterable<T> wrapConcurrentErrorReport(final Iterable<T> iterable) {
        final Iterator<T> iterator = iterable.iterator();
        return new Iterable<T>() {
            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>() {
                    private T curValue;
                    @Nullable
                    private T prevValue;
                    
                    @Override
                    public boolean hasNext() {
                        try {
                            return iterator.hasNext();
                        }
                        catch (final ConcurrentModificationException err) {
                            if (this.prevValue == null) {
                                throw err;
                            }
                            throw new ConcurrentModificationException("Comodification error\n Last returned value:" + this.prevValue + ((this.prevValue != null) ? (" (" + this.prevValue.getClass() + ")") : ""), err);
                        }
                    }
                    
                    @Override
                    public T next() {
                        try {
                            this.curValue = iterator.next();
                        }
                        catch (final ConcurrentModificationException err) {
                            if (this.prevValue == null) {
                                throw err;
                            }
                            throw new ConcurrentModificationException("Comodification error\n Last returned value:" + this.prevValue + " (" + this.prevValue.getClass() + ")", err);
                        }
                        this.prevValue = this.curValue;
                        return this.curValue;
                    }
                };
            }
        };
    }
    
    public static <T> void performConcurrentErrorReporting(final Iterable<T> iterable, final Consumer<T> consumer) {
        final Iterator<T> iterator = iterable.iterator();
        T prevValue = null;
        while (iterator.hasNext()) {
            T curValue;
            try {
                curValue = iterator.next();
            }
            catch (final ConcurrentModificationException err) {
                if (prevValue == null) {
                    throw err;
                }
                throw new ConcurrentModificationException("Comodification error\n Last returned value:" + prevValue + " (" + prevValue.getClass() + ")", err);
            }
            prevValue = curValue;
            consumer.accept(curValue);
        }
    }
    
    public static <K, V> Map<K, V> createMap(final Collection<K> collection, final Function<K, V> function) {
        final ImmutableMap.Builder<K, V> builder = (ImmutableMap.Builder<K, V>)ImmutableMap.builder();
        for (final K k : collection) {
            final V apply = function.apply(k);
            if (apply != null) {
                builder.put((Object)k, (Object)apply);
            }
        }
        return (Map<K, V>)builder.build();
    }
    
    public static <K extends Enum<K>, V> EnumMap<K, V> createMap(final Class<K> enumClazz, final Function<K, V> function) {
        final EnumMap<K, V> map = new EnumMap<K, V>(enumClazz);
        for (final K k : enumClazz.getEnumConstants()) {
            final V v = function.apply(k);
            if (v != null) {
                map.put(k, v);
            }
        }
        return map;
    }
    
    @SafeVarargs
    public static <T> ImmutableList<Pair<T, T>> splitInputListofPairs(final T... inputs) {
        final ImmutableList.Builder<Pair<T, T>> builder = (ImmutableList.Builder<Pair<T, T>>)ImmutableList.builder();
        for (int i = 0; i < inputs.length; i += 2) {
            builder.add((Object)Pair.of((Object)inputs[i], (Object)inputs[i + 1]));
        }
        return (ImmutableList<Pair<T, T>>)builder.build();
    }
    
    public static <T> Pair<ImmutableList<T>, ImmutableList<T>> splitInputPairsofList(final T[] inputs) {
        final ImmutableList.Builder<T> builder_a = (ImmutableList.Builder<T>)ImmutableList.builder();
        final ImmutableList.Builder<T> builder_b = (ImmutableList.Builder<T>)ImmutableList.builder();
        for (int i = 0; i < inputs.length; i += 2) {
            builder_a.add((Object)inputs[i]);
            builder_b.add((Object)inputs[i + 1]);
        }
        return (Pair<ImmutableList<T>, ImmutableList<T>>)Pair.of((Object)builder_a.build(), (Object)builder_b.build());
    }
    
    static {
        CollectionHelper.HASHING_STRATEGY_ITEMSTACK_ITEM = (HashingStrategy<ItemStack>)new HashingStrategy<ItemStack>() {
            public int computeHashCode(final ItemStack object) {
                if (StackHelper.isNull(object) || object.func_77973_b() == null) {
                    return 0;
                }
                return object.func_77973_b().hashCode();
            }
            
            public boolean equals(final ItemStack o1, final ItemStack o2) {
                return o1 == o2 || (StackHelper.isNonNull(o1) && StackHelper.isNonNull(o2) && o1.func_77973_b() == o2.func_77973_b());
            }
        };
        CollectionHelper.HASHING_STRATEGY_ITEMSTACK = (HashingStrategy<ItemStack>)new HashingStrategy<ItemStack>() {
            public int computeHashCode(final ItemStack object) {
                if (StackHelper.isNull(object) || object.func_77973_b() == null) {
                    return 0;
                }
                return object.func_77973_b().hashCode() * 31 + object.func_77952_i();
            }
            
            public boolean equals(final ItemStack o1, final ItemStack o2) {
                return o1 == o2 || (StackHelper.isNonNull(o1) && StackHelper.isNonNull(o2) && o1.func_77973_b() == o2.func_77973_b() && o1.func_77952_i() == o2.func_77952_i());
            }
        };
        final TCharArrayList chars = new TCharArrayList(62);
        for (int i = 0; i < 10; ++i) {
            chars.add((char)(48 + i));
        }
        for (int i = 0; i < 26; ++i) {
            chars.add((char)(97 + i));
        }
        for (int i = 0; i < 26; ++i) {
            chars.add((char)(65 + i));
        }
        chars.addAll(new char[] { '_', '-', '=', '+', '%', '@', '!', '?', '*', '^', '$', '&', '#', '~', ':', ';' });
        CHAR_DIGITS = chars.toArray();
        STRING_DIGITS = new String[CollectionHelper.CHAR_DIGITS.length];
        for (int i = 0; i < CollectionHelper.STRING_DIGITS.length; ++i) {
            CollectionHelper.STRING_DIGITS[i] = String.valueOf(CollectionHelper.CHAR_DIGITS[i]);
        }
    }
    
    public interface ObjectFloatEntry<T>
    {
        T getKey();
        
        float getValue();
        
        default ObjectFloatEntry<T> toImmutable() {
            final T key = this.getKey();
            final float value = this.getValue();
            return new ObjectFloatEntry<T>() {
                @Override
                public T getKey() {
                    return key;
                }
                
                @Override
                public float getValue() {
                    return value;
                }
            };
        }
    }
    
    public interface ObjectIntEntry<T>
    {
        T getObject();
        
        int getInt();
        
        default ObjectIntEntry<T> toImmutable() {
            final T key = this.getObject();
            final int value = this.getInt();
            return new ObjectIntEntry<T>() {
                @Override
                public T getObject() {
                    return key;
                }
                
                @Override
                public int getInt() {
                    return value;
                }
            };
        }
    }
}
