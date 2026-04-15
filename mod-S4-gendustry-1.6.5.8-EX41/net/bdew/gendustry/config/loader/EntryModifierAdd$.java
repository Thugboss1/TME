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

public final class EntryModifierAdd$ extends AbstractFunction1<Object, EntryModifierAdd> implements Serializable
{
    public static final EntryModifierAdd$ MODULE$;
    
    static {
        new EntryModifierAdd$();
    }
    
    public final String toString() {
        return "EntryModifierAdd";
    }
    
    public EntryModifierAdd apply(final float v) {
        return new EntryModifierAdd(v);
    }
    
    public Option<Object> unapply(final EntryModifierAdd x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToFloat(x$0.v())));
    }
    
    private Object readResolve() {
        return EntryModifierAdd$.MODULE$;
    }
    
    private EntryModifierAdd$() {
        MODULE$ = this;
    }
}
