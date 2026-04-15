// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class EntryDouble$ extends AbstractFunction1<Object, EntryDouble> implements Serializable
{
    public static final EntryDouble$ MODULE$;
    
    static {
        new EntryDouble$();
    }
    
    public final String toString() {
        return "EntryDouble";
    }
    
    public EntryDouble apply(final double v) {
        return new EntryDouble(v);
    }
    
    public Option<Object> unapply(final EntryDouble x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToDouble(x$0.v())));
    }
    
    private Object readResolve() {
        return EntryDouble$.MODULE$;
    }
    
    private EntryDouble$() {
        MODULE$ = this;
    }
}
