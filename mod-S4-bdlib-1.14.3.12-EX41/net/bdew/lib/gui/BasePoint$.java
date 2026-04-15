// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.math.Numeric;
import scala.Serializable;

public final class BasePoint$ implements Serializable
{
    public static final BasePoint$ MODULE$;
    
    static {
        new BasePoint$();
    }
    
    @Override
    public final String toString() {
        return "BasePoint";
    }
    
    public <T> BasePoint<T> apply(final T x, final T y, final Numeric<T> evidence$1) {
        return new BasePoint<T>(x, y, evidence$1);
    }
    
    public <T> Option<Tuple2<T, T>> unapply(final BasePoint<T> x$0) {
        return (Option<Tuple2<T, T>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.x(), (Object)x$0.y())));
    }
    
    private Object readResolve() {
        return BasePoint$.MODULE$;
    }
    
    private BasePoint$() {
        MODULE$ = this;
    }
}
