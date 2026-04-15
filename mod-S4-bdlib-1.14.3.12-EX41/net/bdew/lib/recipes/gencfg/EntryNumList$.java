// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

public final class EntryNumList$ extends AbstractFunction1<List<Object>, EntryNumList> implements Serializable
{
    public static final EntryNumList$ MODULE$;
    
    static {
        new EntryNumList$();
    }
    
    public final String toString() {
        return "EntryNumList";
    }
    
    public EntryNumList apply(final List<Object> v) {
        return new EntryNumList(v);
    }
    
    public Option<List<Object>> unapply(final EntryNumList x$0) {
        return (Option<List<Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.v()));
    }
    
    private Object readResolve() {
        return EntryNumList$.MODULE$;
    }
    
    private EntryNumList$() {
        MODULE$ = this;
    }
}
