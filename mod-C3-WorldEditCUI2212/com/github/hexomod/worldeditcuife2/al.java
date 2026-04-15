// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class al
{
    @SafeVarargs
    public static <E> List<E> a(final List<E> base, final E... append) {
        final List<E> newList = new ArrayList<E>(base.size() + append.length);
        newList.addAll((Collection<? extends E>)base);
        Collections.addAll(newList, append);
        return newList;
    }
}
