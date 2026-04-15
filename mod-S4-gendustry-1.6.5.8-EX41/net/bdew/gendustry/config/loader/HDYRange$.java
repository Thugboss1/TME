// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.runtime.BoxesRunTime;
import scala.Some;
import scala.Tuple2$mcII$sp;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class HDYRange$ extends AbstractFunction2<Object, Object, HDYRange> implements Serializable
{
    public static final HDYRange$ MODULE$;
    
    static {
        new HDYRange$();
    }
    
    public final String toString() {
        return "HDYRange";
    }
    
    public HDYRange apply(final int min, final int max) {
        return new HDYRange(min, max);
    }
    
    public Option<Tuple2<Object, Object>> unapply(final HDYRange x$0) {
        return (Option<Tuple2<Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2$mcII$sp(x$0.min(), x$0.max())));
    }
    
    private Object readResolve() {
        return HDYRange$.MODULE$;
    }
    
    private HDYRange$() {
        MODULE$ = this;
    }
}
