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

public final class EntryModifierMul$ extends AbstractFunction1<Object, EntryModifierMul> implements Serializable
{
    public static final EntryModifierMul$ MODULE$;
    
    static {
        new EntryModifierMul$();
    }
    
    public final String toString() {
        return "EntryModifierMul";
    }
    
    public EntryModifierMul apply(final float v) {
        return new EntryModifierMul(v);
    }
    
    public Option<Object> unapply(final EntryModifierMul x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToFloat(x$0.v())));
    }
    
    private Object readResolve() {
        return EntryModifierMul$.MODULE$;
    }
    
    private EntryModifierMul$() {
        MODULE$ = this;
    }
}
