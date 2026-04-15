// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction3;

public final class RsRegOredict$ extends AbstractFunction3<String, StackRef, Object, RsRegOredict> implements Serializable
{
    public static final RsRegOredict$ MODULE$;
    
    static {
        new RsRegOredict$();
    }
    
    public final String toString() {
        return "RsRegOredict";
    }
    
    public RsRegOredict apply(final String id, final StackRef spec, final boolean wildcard) {
        return new RsRegOredict(id, spec, wildcard);
    }
    
    public Option<Tuple3<String, StackRef, Object>> unapply(final RsRegOredict x$0) {
        return (Option<Tuple3<String, StackRef, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.id(), (Object)x$0.spec(), (Object)BoxesRunTime.boxToBoolean(x$0.wildcard()))));
    }
    
    private Object readResolve() {
        return RsRegOredict$.MODULE$;
    }
    
    private RsRegOredict$() {
        MODULE$ = this;
    }
}
