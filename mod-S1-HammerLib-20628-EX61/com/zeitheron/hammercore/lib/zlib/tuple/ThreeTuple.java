// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.tuple;

import java.util.Arrays;

public class ThreeTuple<P1, P2, P3>
{
    protected P1 p1;
    protected P2 p2;
    protected P3 p3;
    
    public ThreeTuple(final P1 p1, final P2 p2, final P3 p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }
    
    public P1 get1() {
        return this.p1;
    }
    
    public P2 get2() {
        return this.p2;
    }
    
    public P3 get3() {
        return this.p3;
    }
    
    public boolean isAtomic() {
        return false;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + Arrays.asList(this.p1, this.p2, this.p3);
    }
    
    public static class Atomic<P1, P2, P3> extends ThreeTuple<P1, P2, P3>
    {
        public Atomic(final P1 p1, final P2 p2, final P3 p3) {
            super(p1, p2, p3);
        }
        
        @Override
        public boolean isAtomic() {
            return true;
        }
        
        public void set(final P1 p1, final P2 p2, final P3 p3) {
            this.p1 = p1;
            this.p2 = p2;
            this.p3 = p3;
        }
        
        public void set1(final P1 p1) {
            this.p1 = p1;
        }
        
        public void set2(final P2 p2) {
            this.p2 = p2;
        }
        
        public void set3(final P3 p3) {
            this.p3 = p3;
        }
    }
}
