// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction2;

public final class DataSlotErrorStates$ extends AbstractFunction2<String, DataSlotContainer, DataSlotErrorStates> implements Serializable
{
    public static final DataSlotErrorStates$ MODULE$;
    
    static {
        new DataSlotErrorStates$();
    }
    
    public final String toString() {
        return "DataSlotErrorStates";
    }
    
    public DataSlotErrorStates apply(final String name, final DataSlotContainer parent) {
        return new DataSlotErrorStates(name, parent);
    }
    
    public Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotErrorStates x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotErrorStates$.MODULE$;
    }
    
    private DataSlotErrorStates$() {
        MODULE$ = this;
    }
}
