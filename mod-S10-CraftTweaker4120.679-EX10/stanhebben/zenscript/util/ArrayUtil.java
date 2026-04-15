// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import java.lang.reflect.Array;
import java.util.Objects;
import java.util.Arrays;

public class ArrayUtil
{
    public static boolean[] add(boolean[] array, final boolean item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static byte[] add(byte[] array, final byte item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static char[] add(char[] array, final char item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static double[] add(double[] array, final double item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static float[] add(float[] array, final float item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static int[] add(int[] array, final int item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static long[] add(long[] array, final long item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static short[] add(short[] array, final short item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static <T> T[] add(T[] array, final T item) {
        final int size = array.length;
        array = Arrays.copyOfRange(array, 0, size + 1);
        array[size] = item;
        return array;
    }
    
    public static <T> boolean contains(final T[] array, final T toCheck) {
        for (final T item : array) {
            if (Objects.equals(item, toCheck)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean contains(final boolean[] array, final boolean toCheck) {
        for (final boolean item : array) {
            if (item == toCheck) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean contains(final byte[] array, final byte toCheck) {
        for (final byte item : array) {
            if (item == toCheck) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean contains(final char[] array, final char toCheck) {
        for (final char item : array) {
            if (item == toCheck) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean contains(final double[] array, final double toCheck) {
        for (final double item : array) {
            if (item == toCheck) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean contains(final float[] array, final float toCheck) {
        for (final float item : array) {
            if (item == toCheck) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean contains(final int[] array, final int toCheck) {
        for (final int item : array) {
            if (item == toCheck) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean contains(final long[] array, final long toCheck) {
        for (final long item : array) {
            if (item == toCheck) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean contains(final short[] array, final short toCheck) {
        for (final short item : array) {
            if (item == toCheck) {
                return true;
            }
        }
        return false;
    }
    
    public static <T> T[] inverse(final T[] array) {
        return inverse(array, array.length);
    }
    
    public static <T> T[] inverse(final T[] array, final int length) {
        final Class<T[]> clazz = (Class<T[]>)array.getClass();
        final T[] out = clazz.cast(Array.newInstance(clazz.getComponentType(), length));
        for (int index = 0; index < array.length; ++index) {
            out[length - index - 1] = array[index];
        }
        return out;
    }
}
