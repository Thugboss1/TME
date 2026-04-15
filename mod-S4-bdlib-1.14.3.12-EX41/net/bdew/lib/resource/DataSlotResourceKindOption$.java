// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction2;

public final class DataSlotResourceKindOption$ extends AbstractFunction2<String, DataSlotContainer, DataSlotResourceKindOption> implements Serializable
{
    public static final DataSlotResourceKindOption$ MODULE$;
    
    static {
        new DataSlotResourceKindOption$();
    }
    
    public final String toString() {
        return "DataSlotResourceKindOption";
    }
    
    public DataSlotResourceKindOption apply(final String name, final DataSlotContainer parent) {
        return new DataSlotResourceKindOption(name, parent);
    }
    
    public Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotResourceKindOption x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotResourceKindOption$.MODULE$;
    }
    
    private DataSlotResourceKindOption$() {
        MODULE$ = this;
    }
}
