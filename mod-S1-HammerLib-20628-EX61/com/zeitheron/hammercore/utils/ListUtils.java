// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Random;
import java.util.List;

public class ListUtils
{
    public static <T> ArrayList<T> randomizeList(final List<T> list, final Random rand) {
        final ArrayList<T> sublist = new ArrayList<T>();
        ArrayList<T> clist = new ArrayList<T>((Collection<? extends T>)list);
        while (!clist.isEmpty()) {
            final int index = rand.nextInt(clist.size());
            final T t = clist.remove(index);
            sublist.add(t);
        }
        clist.clear();
        clist = null;
        return sublist;
    }
    
    public static <T> T random(final List<T> list, final Random rand) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(rand.nextInt(list.size()));
    }
}
