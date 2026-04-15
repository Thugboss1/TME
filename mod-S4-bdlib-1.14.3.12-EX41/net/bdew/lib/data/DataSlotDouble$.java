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

public final class DataSlotDouble$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotDouble> implements Serializable
{
    public static final DataSlotDouble$ MODULE$;
    
    static {
        new DataSlotDouble$();
    }
    
    public final String toString() {
        return "DataSlotDouble";
    }
    
    public DataSlotDouble apply(final String name, final DataSlotContainer parent, final double default) {
        return new DataSlotDouble(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotDouble x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToDouble(x$0.default()))));
    }
    
    public double $lessinit$greater$default$3() {
        return 0.0;
    }
    
    public double apply$default$3() {
        return 0.0;
    }
    
    private Object readResolve() {
        return DataSlotDouble$.MODULE$;
    }
    
    private DataSlotDouble$() {
        MODULE$ = this;
    }
}
