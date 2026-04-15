// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import net.minecraft.util.text.TextFormatting;
import java.util.List;
import java.util.Collection;
import java.util.function.Predicate;
import java.util.function.Consumer;
import codechicken.lib.util.ArrayUtils;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Locale;

public class DataUtils
{
    public static String[] arrayToLowercase(final String[] array) {
        final String[] lowercaseArray = new String[array.length];
        for (int i = 0; i < array.length; ++i) {
            lowercaseArray[i] = array[i].toLowerCase(Locale.ENGLISH);
        }
        return lowercaseArray;
    }
    
    public static String[] arrayToString(final Object[] array) {
        final String[] lowercaseArray = new String[array.length];
        for (int i = 0; i < array.length; ++i) {
            lowercaseArray[i] = String.valueOf(array[i]);
        }
        return lowercaseArray;
    }
    
    public static Object[] arrayShift(final Object[] input, final int shift) {
        final Object[] newArray = new Object[input.length];
        for (int i = 0; i < input.length; ++i) {
            int newPos = (i + shift) % input.length;
            if (newPos < 0) {
                newPos += input.length;
            }
            newArray[newPos] = input[i];
        }
        return newArray;
    }
    
    public static <T> int count(final Iterable<T> iterable, final Function<T, Boolean> check) {
        int counter = 0;
        for (final T value : iterable) {
            if (check.apply(value)) {
                ++counter;
            }
        }
        return counter;
    }
    
    public static <T> int count(final T[] iterable, final Function<T, Boolean> check) {
        return ArrayUtils.count((Object[])iterable, (Function)check);
    }
    
    public static <E> void forEach(final E[] elements, final Consumer<E> consumer) {
        for (final E element : elements) {
            consumer.accept(element);
        }
    }
    
    public static <E> void forEachMatch(final E[] elements, final Predicate<E> matcher, final Consumer<E> consumer) {
        for (final E element : elements) {
            if (matcher.test(element)) {
                consumer.accept(element);
            }
        }
    }
    
    public static <E> void forEachMatch(final Iterable<E> elements, final Predicate<E> matcher, final Consumer<E> consumer) {
        for (final E element : elements) {
            if (matcher.test(element)) {
                consumer.accept(element);
            }
        }
    }
    
    public static <E> void addIf(final Iterable<E> elements, final Collection<E> addTo, final Predicate<E> matcher) {
        for (final E element : elements) {
            if (matcher.test(element)) {
                addTo.add(element);
            }
        }
    }
    
    public static <E> E firstMatch(final Iterable<E> elements, final Predicate<E> matcher) {
        for (final E element : elements) {
            if (matcher.test(element)) {
                return element;
            }
        }
        return null;
    }
    
    public static <E> boolean contains(final E[] elements, final Predicate<E> matcher) {
        for (final E element : elements) {
            if (matcher.test(element)) {
                return true;
            }
        }
        return false;
    }
    
    public static long[] toPrimitive(final Long[] array) {
        final long[] result = new long[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i];
        }
        return result;
    }
    
    public static int[] toPrimitive(final Integer[] array) {
        final int[] result = new int[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i];
        }
        return result;
    }
    
    public static short[] toPrimitive(final Short[] array) {
        final short[] result = new short[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i];
        }
        return result;
    }
    
    public static byte[] toPrimitive(final Byte[] array) {
        final byte[] result = new byte[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i];
        }
        return result;
    }
    
    public static double[] toPrimitive(final Double[] array) {
        final double[] result = new double[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i];
        }
        return result;
    }
    
    public static float[] toPrimitive(final Float[] array) {
        final float[] result = new float[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i];
        }
        return result;
    }
    
    public static boolean[] toPrimitive(final Boolean[] array) {
        final boolean[] result = new boolean[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i];
        }
        return result;
    }
    
    public static long[] longListToArray(final List<Long> list) {
        final long[] result = new long[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    public static int[] intListToArray(final List<Integer> list) {
        final int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    public static short[] shortListToArray(final List<Short> list) {
        final short[] result = new short[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    public static byte[] byteListToArray(final List<Byte> list) {
        final byte[] result = new byte[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    public static double[] doubleListToArray(final List<Double> list) {
        final double[] result = new double[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    public static float[] floatListToArray(final List<Float> list) {
        final float[] result = new float[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    public static boolean[] boolListToArray(final List<Boolean> list) {
        final boolean[] result = new boolean[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    public static int formatColour(final TextFormatting formatting) {
        switch (formatting) {
            case BLACK: {
                return 0;
            }
            case DARK_BLUE: {
                return 170;
            }
            case DARK_GREEN: {
                return 43520;
            }
            case DARK_AQUA: {
                return 43690;
            }
            case DARK_RED: {
                return 11141120;
            }
            case DARK_PURPLE: {
                return 11141290;
            }
            case GOLD: {
                return 16755200;
            }
            case GRAY: {
                return 11184810;
            }
            case DARK_GRAY: {
                return 5592405;
            }
            case BLUE: {
                return 5592575;
            }
            case GREEN: {
                return 5635925;
            }
            case AQUA: {
                return 5636095;
            }
            case RED: {
                return 16733525;
            }
            case LIGHT_PURPLE: {
                return 16733695;
            }
            case YELLOW: {
                return 16777045;
            }
            case WHITE: {
                return 16777215;
            }
            default: {
                return 16777215;
            }
        }
    }
}
