// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.function.Predicate;
import java.util.List;

public class ListUtils
{
    public static void removeNullValues(final List<?> list) {
        for (int i = list.size() - 1; i >= 0; --i) {
            if (list.get(i) == null) {
                list.remove(i);
            }
        }
    }
    
    public static <E> void removeAll(final List<E> list, @Nullable final Predicate<E> f) {
        if (f == null) {
            list.clear();
        }
        else {
            for (int i = list.size() - 1; i >= 0; --i) {
                if (f.test(list.get(i))) {
                    list.remove(i);
                }
            }
        }
    }
    
    public static <E> List<E> sortToNew(final Collection<E> c, final Comparator<? super E> comparator) {
        if (c.isEmpty()) {
            return Collections.emptyList();
        }
        final List<E> list = new ArrayList<E>(c.size());
        list.addAll((Collection<? extends E>)c);
        list.sort(comparator);
        return list;
    }
    
    public static boolean trim(final List<?> list, int t) {
        if (list.size() > t) {
            while (list.size() > t) {
                list.remove(t);
                --t;
            }
            return true;
        }
        return false;
    }
    
    public static <E> List<E> clone(final Collection<E> c) {
        if (c.isEmpty()) {
            return Collections.emptyList();
        }
        final ArrayList<E> list1 = new ArrayList<E>(c.size());
        list1.addAll((Collection<? extends E>)c);
        return list1;
    }
    
    public static boolean containsAny(final Collection<?> c, final Collection<?> c1) {
        for (final Object o : c1) {
            if (c.contains(o)) {
                return true;
            }
        }
        return false;
    }
    
    public static <E> List<E> flip(final List<E> list) {
        if (list.isEmpty()) {
            return list;
        }
        final int s = list.size();
        final ArrayList<E> al1 = new ArrayList<E>(s);
        for (int i = 0; i < s; ++i) {
            al1.add(list.get(s - i - 1));
        }
        return al1;
    }
    
    public static <E> List<E> clearAndCopy(final List<E> list) {
        final ArrayList<E> list2 = new ArrayList<E>((Collection<? extends E>)list);
        list.clear();
        return list2;
    }
}
