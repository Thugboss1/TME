// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import java.util.List;

public interface P extends K, N
{
    List<K> q();
    
    default N b_() {
        for (final K child : this.q()) {
            if (child instanceof N && ((N)child).c_()) {
                return (N)child;
            }
        }
        return null;
    }
    
    default boolean c_() {
        return this.b_() != null;
    }
    
    default J a(final J viewport, final K child) {
        final H globalPosition = viewport.c(this.h());
        J sub = viewport.a(globalPosition);
        sub = sub.a(viewport.d().a(new I(globalPosition, this.l())));
        return sub;
    }
    
    public static class a extends RuntimeException
    {
        private final P a;
        private final K b;
        
        public a(final P parent, final K unknownChild) {
            super("The parent widget '" + parent + "' doesn't have '" + unknownChild + "' as a child widget");
            this.a = parent;
            this.b = unknownChild;
        }
        
        public P a() {
            return this.a;
        }
        
        public K b() {
            return this.b;
        }
    }
}
