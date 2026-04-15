// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;

public final class POption$ implements Serializable
{
    public static final POption$ MODULE$;
    
    static {
        new POption$();
    }
    
    @Override
    public final String toString() {
        return "POption";
    }
    
    public <T> POption<T> apply(final CallParam<T> p) {
        return new POption<T>(p);
    }
    
    public <T> Option<CallParam<T>> unapply(final POption<T> x$0) {
        return (Option<CallParam<T>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.p()));
    }
    
    private Object readResolve() {
        return POption$.MODULE$;
    }
    
    private POption$() {
        MODULE$ = this;
    }
}
