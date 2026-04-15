// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple5;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction5;

public final class TVertex$ extends AbstractFunction5<Object, Object, Object, Object, Object, TVertex> implements Serializable
{
    public static final TVertex$ MODULE$;
    
    static {
        new TVertex$();
    }
    
    public final String toString() {
        return "TVertex";
    }
    
    public TVertex apply(final float x, final float y, final float z, final float u, final float v) {
        return new TVertex(x, y, z, u, v);
    }
    
    public Option<Tuple5<Object, Object, Object, Object, Object>> unapply(final TVertex x$0) {
        return (Option<Tuple5<Object, Object, Object, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple5((Object)BoxesRunTime.boxToFloat(x$0.x()), (Object)BoxesRunTime.boxToFloat(x$0.y()), (Object)BoxesRunTime.boxToFloat(x$0.z()), (Object)BoxesRunTime.boxToFloat(x$0.u()), (Object)BoxesRunTime.boxToFloat(x$0.v()))));
    }
    
    private Object readResolve() {
        return TVertex$.MODULE$;
    }
    
    private TVertex$() {
        MODULE$ = this;
    }
}
