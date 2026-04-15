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

public final class HDLight$ extends AbstractFunction1<Object, HDLight> implements Serializable
{
    public static final HDLight$ MODULE$;
    
    static {
        new HDLight$();
    }
    
    public final String toString() {
        return "HDLight";
    }
    
    public HDLight apply(final int level) {
        return new HDLight(level);
    }
    
    public Option<Object> unapply(final HDLight x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToInteger(x$0.level())));
    }
    
    private Object readResolve() {
        return HDLight$.MODULE$;
    }
    
    private HDLight$() {
        MODULE$ = this;
    }
}
