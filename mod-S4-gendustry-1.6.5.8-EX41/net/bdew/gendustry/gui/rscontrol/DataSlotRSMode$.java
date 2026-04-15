// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui.rscontrol;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction2;

public final class DataSlotRSMode$ extends AbstractFunction2<String, DataSlotContainer, DataSlotRSMode> implements Serializable
{
    public static final DataSlotRSMode$ MODULE$;
    
    static {
        new DataSlotRSMode$();
    }
    
    public final String toString() {
        return "DataSlotRSMode";
    }
    
    public DataSlotRSMode apply(final String name, final DataSlotContainer parent) {
        return new DataSlotRSMode(name, parent);
    }
    
    public Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotRSMode x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotRSMode$.MODULE$;
    }
    
    private DataSlotRSMode$() {
        MODULE$ = this;
    }
}
