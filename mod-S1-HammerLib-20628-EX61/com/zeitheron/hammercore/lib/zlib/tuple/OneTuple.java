// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.tuple;

import java.util.Arrays;

public class OneTuple<P1>
{
    protected P1 p1;
    
    public OneTuple(final P1 p1) {
        this.p1 = p1;
    }
    
    public P1 get() {
        return this.p1;
    }
    
    public boolean isAtomic() {
        return false;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + Arrays.asList(this.p1);
    }
    
    public static class Atomic<P1> extends OneTuple<P1>
    {
        public Atomic(final P1 p1) {
            super(p1);
        }
        
        @Override
        public boolean isAtomic() {
            return true;
        }
        
        public void set(final P1 p1) {
            this.p1 = p1;
        }
        
        public void set1(final P1 p1) {
            this.p1 = p1;
        }
    }
}
