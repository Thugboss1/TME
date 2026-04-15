// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.Some;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import scala.math.Numeric;
import scala.Serializable;

public final class BaseRect$ implements Serializable
{
    public static final BaseRect$ MODULE$;
    
    static {
        new BaseRect$();
    }
    
    @Override
    public final String toString() {
        return "BaseRect";
    }
    
    public <T> BaseRect<T> apply(final T x, final T y, final T w, final T h, final Numeric<T> evidence$1) {
        return new BaseRect<T>(x, y, w, h, evidence$1);
    }
    
    public <T> Option<Tuple4<T, T, T, T>> unapply(final BaseRect<T> x$0) {
        return (Option<Tuple4<T, T, T, T>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)x$0.x(), (Object)x$0.y(), (Object)x$0.w(), (Object)x$0.h())));
    }
    
    private Object readResolve() {
        return BaseRect$.MODULE$;
    }
    
    private BaseRect$() {
        MODULE$ = this;
    }
}
