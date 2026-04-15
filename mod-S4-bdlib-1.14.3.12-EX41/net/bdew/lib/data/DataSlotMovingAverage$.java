// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction3;

public final class DataSlotMovingAverage$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotMovingAverage> implements Serializable
{
    public static final DataSlotMovingAverage$ MODULE$;
    
    static {
        new DataSlotMovingAverage$();
    }
    
    public final String toString() {
        return "DataSlotMovingAverage";
    }
    
    public DataSlotMovingAverage apply(final String name, final DataSlotContainer parent, final int size) {
        return new DataSlotMovingAverage(name, parent, size);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotMovingAverage x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToInteger(x$0.size()))));
    }
    
    private Object readResolve() {
        return DataSlotMovingAverage$.MODULE$;
    }
    
    private DataSlotMovingAverage$() {
        MODULE$ = this;
    }
}
