// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;

public final class ParamSimple$ implements Serializable
{
    public static final ParamSimple$ MODULE$;
    
    static {
        new ParamSimple$();
    }
    
    @Override
    public final String toString() {
        return "ParamSimple";
    }
    
    public <R, T> ParamSimple<R, T> apply(final String name, final Class<R> runtimeClass) {
        return new ParamSimple<R, T>(name, runtimeClass);
    }
    
    public <R, T> Option<Tuple2<String, Class<R>>> unapply(final ParamSimple<R, T> x$0) {
        return (Option<Tuple2<String, Class<R>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.runtimeClass())));
    }
    
    private Object readResolve() {
        return ParamSimple$.MODULE$;
    }
    
    private ParamSimple$() {
        MODULE$ = this;
    }
}
