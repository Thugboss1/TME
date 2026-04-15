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

public final class HDColor$ extends AbstractFunction1<Object, HDColor> implements Serializable
{
    public static final HDColor$ MODULE$;
    
    static {
        new HDColor$();
    }
    
    public final String toString() {
        return "HDColor";
    }
    
    public HDColor apply(final int color) {
        return new HDColor(color);
    }
    
    public Option<Object> unapply(final HDColor x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToInteger(x$0.color())));
    }
    
    private Object readResolve() {
        return HDColor$.MODULE$;
    }
    
    private HDColor$() {
        MODULE$ = this;
    }
}
