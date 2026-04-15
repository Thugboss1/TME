// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Some;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.collection.IndexedSeq;
import scala.Serializable;

public final class List4$ implements Serializable
{
    public static final List4$ MODULE$;
    
    static {
        new List4$();
    }
    
    public <T> List4<T> apply(final IndexedSeq<T> x) {
        if (x.length() == 4) {
            return this.from((scala.Function1<Object, T>)x);
        }
        throw new RuntimeException("Wrong number of elements for List4");
    }
    
    public <T> List4<T> from(final Function1<Object, T> f) {
        return new List4<T>((T)f.apply((Object)BoxesRunTime.boxToInteger(0)), (T)f.apply((Object)BoxesRunTime.boxToInteger(1)), (T)f.apply((Object)BoxesRunTime.boxToInteger(2)), (T)f.apply((Object)BoxesRunTime.boxToInteger(3)));
    }
    
    public <T> List4<T> apply(final T v1, final T v2, final T v3, final T v4) {
        return new List4<T>(v1, v2, v3, v4);
    }
    
    public <T> Option<Tuple4<T, T, T, T>> unapply(final List4<T> x$0) {
        return (Option<Tuple4<T, T, T, T>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)x$0.v1(), (Object)x$0.v2(), (Object)x$0.v3(), (Object)x$0.v4())));
    }
    
    private Object readResolve() {
        return List4$.MODULE$;
    }
    
    private List4$() {
        MODULE$ = this;
    }
}
