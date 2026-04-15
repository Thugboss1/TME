// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import java.util.LinkedList;
import java.lang.reflect.Array;
import java.util.function.Function;
import java.util.Objects;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class ArrayUtils
{
    public static String[] arrayToLowercase(final String[] array) {
        final String[] copy = new String[array.length];
        for (int i = 0; i < array.length; ++i) {
            copy[i] = array[i].toLowerCase();
        }
        return copy;
    }
    
    public static Map<String, String> convertKeyValueArrayToMap(final String[] array) {
        final HashMap<String, String> map = new HashMap<String, String>();
        for (final String entry : array) {
            final String[] split = entry.split("=");
            map.put(split[0], split[1]);
        }
        return map;
    }
    
    public static List<String> prefixStringList(final String prefix, final List<String> list) {
        final List<String> finalList = new ArrayList<String>();
        for (final String string : list) {
            finalList.add(prefix + string);
        }
        return finalList;
    }
    
    @SafeVarargs
    public static <T> boolean containsKeys(final Map<T, ?> map, final T... keys) {
        for (final T object : keys) {
            if (!map.containsKey(object)) {
                return false;
            }
        }
        return true;
    }
    
    public static <T> T[] addToArrayFirstNull(T[] array, final T value) {
        int nullIndex = -1;
        for (int i = 0; i < array.length; ++i) {
            final T v = array[i];
            if (v == null) {
                nullIndex = i;
                break;
            }
        }
        if (nullIndex == -1) {
            final T[] copy = createNewArray(array, array.length + 1);
            System.arraycopy(array, 0, copy, 0, array.length);
            nullIndex = array.length;
            array = copy;
        }
        array[nullIndex] = value;
        return array;
    }
    
    public static <T> List<T> addAllNoNull(final T[] array, final List<T> list) {
        for (final T value : array) {
            if (value != null) {
                list.add(value);
            }
        }
        return list;
    }
    
    public static <T> boolean isEmpty(final T[] array) {
        for (final T value : array) {
            if (value != null) {
                return false;
            }
        }
        return true;
    }
    
    public static <T> int countNoNull(final T[] array) {
        return count(array, Objects::nonNull);
    }
    
    public static <T> int count(final T[] array, final Function<T, Boolean> check) {
        int counter = 0;
        for (final T value : array) {
            if (check.apply(value)) {
                ++counter;
            }
        }
        return counter;
    }
    
    @Deprecated
    public static <T> void fillArray(final T[] array, final T value) {
        fill(array, value);
    }
    
    public static <T> T[] fill(final T[] array, final T value) {
        for (int i = 0; i < array.length; ++i) {
            T newValue = value;
            if (value instanceof Copyable) {
                newValue = ((Copyable)value).copy();
            }
            array[i] = newValue;
        }
        return array;
    }
    
    public static <T> void fillArray(final T[] array, final T value, final Function<T, Boolean> check) {
        for (int i = 0; i < array.length; ++i) {
            if (check.apply(array[i])) {
                T newValue = value;
                if (value instanceof Copyable) {
                    newValue = ((Copyable)value).copy();
                }
                array[i] = newValue;
            }
        }
    }
    
    public static <I, O> List<O> applyArray(final Function<I, O> function, final I... array) {
        final List<O> finalList = new ArrayList<O>();
        for (final I i : array) {
            finalList.add(function.apply(i));
        }
        return finalList;
    }
    
    public static void arrayCopy(final Object src, final int srcPos, final Object dst, final int destPos, final int length) {
        System.arraycopy(src, srcPos, dst, destPos, length);
        if (dst instanceof Copyable[]) {
            final Object[] oa = (Object[])dst;
            final Copyable<Object>[] c = (Copyable<Object>[])dst;
            for (int i = destPos; i < destPos + length; ++i) {
                if (c[i] != null) {
                    oa[i] = c[i].copy();
                }
            }
        }
    }
    
    public static <T> int indexOf(final T[] array, final T object) {
        if (object == null) {
            for (int i = 0; i < array.length; ++i) {
                if (array[i] == null) {
                    return i;
                }
            }
        }
        else {
            for (int i = 0; i < array.length; ++i) {
                if (object.equals(array[i])) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    public static <T> T[] createNewArray(final T[] array) {
        return createNewArray(array, array.length);
    }
    
    public static <T> T[] createNewArray(final T[] array, final int length) {
        final Class<? extends T[]> newType = (Class<? extends T[]>)array.getClass();
        T[] copy;
        if (newType.equals(Object[].class)) {
            copy = (T[])new Object[length];
        }
        else {
            copy = newArray(newType.getComponentType(), length);
        }
        return copy;
    }
    
    public static <T> T[] newArray(final Class<T> arrayClass, final int length) {
        return (T[])Array.newInstance(arrayClass, length);
    }
    
    public static <T> T[] rollArray(final T[] input, final int shift) {
        final T[] newArray = createNewArray(input);
        for (int i = 0; i < input.length; ++i) {
            int newPos = (i + shift) % input.length;
            if (newPos < 0) {
                newPos += input.length;
            }
            newArray[newPos] = input[i];
        }
        return newArray;
    }
    
    public static <T> boolean contains(final T[] input, final T element) {
        for (final T test : input) {
            if (Objects.equals(test, element)) {
                return true;
            }
        }
        return false;
    }
    
    public static <T> T[] inverse(final T[] input, final T[] allElements) {
        final List<T> list = new LinkedList<T>();
        for (final T e : allElements) {
            if (!contains(input, e)) {
                list.add(e);
            }
        }
        return list.toArray((T[])createNewArray((T[])input, list.size()));
    }
    
    public static <T> boolean isNullOrContainsNull(final T[] input) {
        if (input != null) {
            for (final T t : input) {
                if (t == null) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public static List<Integer> toList(final int[] arr) {
        final List<Integer> list = new ArrayList<Integer>();
        for (final int i : arr) {
            list.add(i);
        }
        return list;
    }
}
