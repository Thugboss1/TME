// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction2;

public final class DataSlotPower$ extends AbstractFunction2<String, DataSlotContainer, DataSlotPower> implements Serializable
{
    public static final DataSlotPower$ MODULE$;
    
    static {
        new DataSlotPower$();
    }
    
    public final String toString() {
        return "DataSlotPower";
    }
    
    public DataSlotPower apply(final String name, final DataSlotContainer parent) {
        return new DataSlotPower(name, parent);
    }
    
    public Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotPower x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotPower$.MODULE$;
    }
    
    private DataSlotPower$() {
        MODULE$ = this;
    }
}
