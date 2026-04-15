// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class HDSpawnDebug$ extends AbstractFunction1<Object, HDSpawnDebug> implements Serializable
{
    public static final HDSpawnDebug$ MODULE$;
    
    static {
        new HDSpawnDebug$();
    }
    
    public final String toString() {
        return "HDSpawnDebug";
    }
    
    public HDSpawnDebug apply(final boolean debug) {
        return new HDSpawnDebug(debug);
    }
    
    public Option<Object> unapply(final HDSpawnDebug x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToBoolean(x$0.debug())));
    }
    
    private Object readResolve() {
        return HDSpawnDebug$.MODULE$;
    }
    
    private HDSpawnDebug$() {
        MODULE$ = this;
    }
}
