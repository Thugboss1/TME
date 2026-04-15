// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import java.util.function.Consumer;

public class ai
{
    public static void a(final K root, final a order, final Consumer<K> consumer) {
        if (order == a.PRE_ORDER) {
            consumer.accept(root);
        }
        if (root instanceof P) {
            for (final K child : ((P)root).q()) {
                a(child, order, consumer);
            }
        }
        if (order == a.POST_ORDER) {
            consumer.accept(root);
        }
    }
    
    private ai() {
    }
    
    public enum a
    {
        PRE_ORDER, 
        POST_ORDER;
    }
}
