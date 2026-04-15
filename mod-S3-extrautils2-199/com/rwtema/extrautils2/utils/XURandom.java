// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.Random;

public class XURandom
{
    public static final Random rand;
    
    @SafeVarargs
    public static <E> E getRandomElement(final E... arr) {
        return arr[XURandom.rand.nextInt(arr.length)];
    }
    
    public static <E extends Enum<E>> E getRandomEnum(final Class<E> clazz) {
        return getRandomElement(clazz.getEnumConstants());
    }
    
    public static <E> E getRandomElement(final List<E> list) {
        return list.get(XURandom.rand.nextInt(list.size()));
    }
    
    @Nonnull
    public static int[] createRandomOrder(final int n, int[] arr) {
        if (arr == null || arr.length != n) {
            arr = new int[n];
            for (int i = 0; i < n; ++i) {
                arr[i] = i;
            }
        }
        for (int j = n; j > 1; --j) {
            final int k = XURandom.rand.nextInt(j);
            final int temp = arr[j - 1];
            arr[j - 1] = arr[k];
            arr[k] = temp;
        }
        return arr;
    }
    
    static {
        rand = new Random();
    }
}
