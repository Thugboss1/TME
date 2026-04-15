// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.minecraft.item.Item;
import scala.runtime.AbstractFunction2;

public final class ItemResource$ extends AbstractFunction2<Item, Object, ItemResource> implements Serializable
{
    public static final ItemResource$ MODULE$;
    
    static {
        new ItemResource$();
    }
    
    public final String toString() {
        return "ItemResource";
    }
    
    public ItemResource apply(final Item item, final int meta) {
        return new ItemResource(item, meta);
    }
    
    public Option<Tuple2<Item, Object>> unapply(final ItemResource x$0) {
        return (Option<Tuple2<Item, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.item(), (Object)BoxesRunTime.boxToInteger(x$0.meta()))));
    }
    
    private Object readResolve() {
        return ItemResource$.MODULE$;
    }
    
    private ItemResource$() {
        MODULE$ = this;
    }
}
