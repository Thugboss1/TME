// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.ArrayList;

public class RoundRobinList<E> extends ArrayList<E>
{
    private int lastIndex;
    
    public E next() {
        final E e = this.get(this.lastIndex);
        this.skip(1);
        return e;
    }
    
    public void skip(final int steps) {
        this.setPos(this.lastIndex + steps);
    }
    
    public void backward(final int steps) {
        int s;
        for (s = this.lastIndex - steps; s < 0; s += this.size()) {}
        this.setPos(s);
    }
    
    public int getPos() {
        return this.lastIndex;
    }
    
    public void setPos(final int i) {
        this.lastIndex = Math.abs(i) % this.size();
    }
}
