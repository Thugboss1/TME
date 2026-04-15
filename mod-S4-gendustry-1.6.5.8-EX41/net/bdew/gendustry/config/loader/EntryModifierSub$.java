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

public final class EntryModifierSub$ extends AbstractFunction1<Object, EntryModifierSub> implements Serializable
{
    public static final EntryModifierSub$ MODULE$;
    
    static {
        new EntryModifierSub$();
    }
    
    public final String toString() {
        return "EntryModifierSub";
    }
    
    public EntryModifierSub apply(final float v) {
        return new EntryModifierSub(v);
    }
    
    public Option<Object> unapply(final EntryModifierSub x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToFloat(x$0.v())));
    }
    
    private Object readResolve() {
        return EntryModifierSub$.MODULE$;
    }
    
    private EntryModifierSub$() {
        MODULE$ = this;
    }
}
