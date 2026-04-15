// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction2;

public final class DataSlotPos$ extends AbstractFunction2<String, DataSlotContainer, DataSlotPos> implements Serializable
{
    public static final DataSlotPos$ MODULE$;
    
    static {
        new DataSlotPos$();
    }
    
    public final String toString() {
        return "DataSlotPos";
    }
    
    public DataSlotPos apply(final String name, final DataSlotContainer parent) {
        return new DataSlotPos(name, parent);
    }
    
    public Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotPos x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotPos$.MODULE$;
    }
    
    private DataSlotPos$() {
        MODULE$ = this;
    }
}
