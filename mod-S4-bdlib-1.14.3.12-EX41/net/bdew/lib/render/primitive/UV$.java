// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class UV$ extends AbstractFunction2<Object, Object, UV> implements Serializable
{
    public static final UV$ MODULE$;
    
    static {
        new UV$();
    }
    
    public final String toString() {
        return "UV";
    }
    
    public UV apply(final float u, final float v) {
        return new UV(u, v);
    }
    
    public Option<Tuple2<Object, Object>> unapply(final UV x$0) {
        return (Option<Tuple2<Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)BoxesRunTime.boxToFloat(x$0.u()), (Object)BoxesRunTime.boxToFloat(x$0.v()))));
    }
    
    private Object readResolve() {
        return UV$.MODULE$;
    }
    
    private UV$() {
        MODULE$ = this;
    }
}
