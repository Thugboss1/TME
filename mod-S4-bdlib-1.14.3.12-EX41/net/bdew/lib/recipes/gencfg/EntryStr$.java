// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class EntryStr$ extends AbstractFunction1<String, EntryStr> implements Serializable
{
    public static final EntryStr$ MODULE$;
    
    static {
        new EntryStr$();
    }
    
    public final String toString() {
        return "EntryStr";
    }
    
    public EntryStr apply(final String v) {
        return new EntryStr(v);
    }
    
    public Option<String> unapply(final EntryStr x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.v()));
    }
    
    private Object readResolve() {
        return EntryStr$.MODULE$;
    }
    
    private EntryStr$() {
        MODULE$ = this;
    }
}
