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

public final class EntryStrList$ extends AbstractFunction1<List<String>, EntryStrList> implements Serializable
{
    public static final EntryStrList$ MODULE$;
    
    static {
        new EntryStrList$();
    }
    
    public final String toString() {
        return "EntryStrList";
    }
    
    public EntryStrList apply(final List<String> v) {
        return new EntryStrList(v);
    }
    
    public Option<List<String>> unapply(final EntryStrList x$0) {
        return (Option<List<String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.v()));
    }
    
    private Object readResolve() {
        return EntryStrList$.MODULE$;
    }
    
    private EntryStrList$() {
        MODULE$ = this;
    }
}
