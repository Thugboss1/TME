// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.math;

import java.util.List;

public class NumHelper
{
    public static int[] toPrim(final List<Integer> ints) {
        int i = 0;
        ints.removeIf(i -> i == null);
        final int[] a = new int[ints.size()];
        for (i = 0; i < ints.size(); ++i) {
            a[i] = ints.get(i);
        }
        return a;
    }
}
