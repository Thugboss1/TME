// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction3;

public final class Vertex$ extends AbstractFunction3<Object, Object, Object, Vertex> implements Serializable
{
    public static final Vertex$ MODULE$;
    
    static {
        new Vertex$();
    }
    
    public final String toString() {
        return "Vertex";
    }
    
    public Vertex apply(final float x, final float y, final float z) {
        return new Vertex(x, y, z);
    }
    
    public Option<Tuple3<Object, Object, Object>> unapply(final Vertex x$0) {
        return (Option<Tuple3<Object, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)BoxesRunTime.boxToFloat(x$0.x()), (Object)BoxesRunTime.boxToFloat(x$0.y()), (Object)BoxesRunTime.boxToFloat(x$0.z()))));
    }
    
    private Object readResolve() {
        return Vertex$.MODULE$;
    }
    
    private Vertex$() {
        MODULE$ = this;
    }
}
