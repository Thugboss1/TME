// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

public class Set3<A, B, C>
{
    private A a;
    private B b;
    private C c;
    
    public Set3(final A x, final B y, final C z) {
        this.a = x;
        this.b = y;
        this.c = z;
    }
    
    public A getA() {
        return this.a;
    }
    
    public B getB() {
        return this.b;
    }
    
    public C getC() {
        return this.c;
    }
    
    public void setA(final A x) {
        this.a = x;
    }
    
    public void setB(final B y) {
        this.b = y;
    }
    
    public void setC(final C z) {
        this.c = z;
    }
    
    public static <A, B, C> Set3<A, B, C> of(final A a, final B b, final C c) {
        return new Set3<A, B, C>(a, b, c);
    }
    
    @Override
    public int hashCode() {
        return (this.b.hashCode() + this.c.hashCode() * 31) * 31 + this.a.hashCode();
    }
    
    @Override
    public boolean equals(final Object var1) {
        if (this == var1) {
            return true;
        }
        if (!(var1 instanceof Set3)) {
            return false;
        }
        final Set3 var2 = (Set3)var1;
        if (this.a != null) {
            if (!this.a.equals(var2.a)) {
                return false;
            }
        }
        else if (var2.a != null) {
            return false;
        }
        if (this.b != null) {
            if (!this.b.equals(var2.b)) {
                return false;
            }
        }
        else if (var2.b != null) {
            return false;
        }
        if (this.c != null) {
            if (!this.c.equals(var2.c)) {
                return false;
            }
        }
        else if (var2.c != null) {
            return false;
        }
        return true;
    }
    
    @Override
    public String toString() {
        return "Set3: [" + String.valueOf(this.a) + ", " + String.valueOf(this.b) + ", " + String.valueOf(this.c) + "]";
    }
}
