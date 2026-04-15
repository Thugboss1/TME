// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.lootlist;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.StackRef;
import scala.Tuple2;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

public final class EntryLootList$ extends AbstractFunction1<List<Tuple2<Object, StackRef>>, EntryLootList> implements Serializable
{
    public static final EntryLootList$ MODULE$;
    
    static {
        new EntryLootList$();
    }
    
    public final String toString() {
        return "EntryLootList";
    }
    
    public EntryLootList apply(final List<Tuple2<Object, StackRef>> list) {
        return new EntryLootList(list);
    }
    
    public Option<List<Tuple2<Object, StackRef>>> unapply(final EntryLootList x$0) {
        return (Option<List<Tuple2<Object, StackRef>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.list()));
    }
    
    private Object readResolve() {
        return EntryLootList$.MODULE$;
    }
    
    private EntryLootList$() {
        MODULE$ = this;
    }
}
