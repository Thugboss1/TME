// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.util;

public class Tuple3<A, B, C>
{
    private A a;
    private B b;
    private C c;
    
    public Tuple3() {
        this(null, null, null);
    }
    
    public Tuple3(final A a, final B b, final C c) {
        this.set(a, b, c);
    }
    
    public A getA() {
        return this.a;
    }
    
    public void setA(final A a) {
        this.a = a;
    }
    
    public B getB() {
        return this.b;
    }
    
    public void setB(final B b) {
        this.b = b;
    }
    
    public C getC() {
        return this.c;
    }
    
    public void setC(final C c) {
        this.c = c;
    }
    
    public void set(final A a, final B b, final C c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
}
