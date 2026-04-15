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

public final class EntryModifierDiv$ extends AbstractFunction1<Object, EntryModifierDiv> implements Serializable
{
    public static final EntryModifierDiv$ MODULE$;
    
    static {
        new EntryModifierDiv$();
    }
    
    public final String toString() {
        return "EntryModifierDiv";
    }
    
    public EntryModifierDiv apply(final float v) {
        return new EntryModifierDiv(v);
    }
    
    public Option<Object> unapply(final EntryModifierDiv x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToFloat(x$0.v())));
    }
    
    private Object readResolve() {
        return EntryModifierDiv$.MODULE$;
    }
    
    private EntryModifierDiv$() {
        MODULE$ = this;
    }
}
