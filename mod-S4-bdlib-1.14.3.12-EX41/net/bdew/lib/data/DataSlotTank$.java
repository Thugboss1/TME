// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple5;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainerTicking;
import scala.runtime.AbstractFunction5;

public final class DataSlotTank$ extends AbstractFunction5<String, DataSlotContainerTicking, Object, Object, Object, DataSlotTank> implements Serializable
{
    public static final DataSlotTank$ MODULE$;
    
    static {
        new DataSlotTank$();
    }
    
    public final String toString() {
        return "DataSlotTank";
    }
    
    public DataSlotTank apply(final String name, final DataSlotContainerTicking parent, final int size, final boolean canFillExternal, final boolean canDrainExternal) {
        return new DataSlotTank(name, parent, size, canFillExternal, canDrainExternal);
    }
    
    public Option<Tuple5<String, DataSlotContainerTicking, Object, Object, Object>> unapply(final DataSlotTank x$0) {
        return (Option<Tuple5<String, DataSlotContainerTicking, Object, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple5((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToInteger(x$0.size()), (Object)BoxesRunTime.boxToBoolean(x$0.canFillExternal()), (Object)BoxesRunTime.boxToBoolean(x$0.canDrainExternal()))));
    }
    
    public boolean $lessinit$greater$default$4() {
        return true;
    }
    
    public boolean $lessinit$greater$default$5() {
        return true;
    }
    
    public boolean apply$default$4() {
        return true;
    }
    
    public boolean apply$default$5() {
        return true;
    }
    
    private Object readResolve() {
        return DataSlotTank$.MODULE$;
    }
    
    private DataSlotTank$() {
        MODULE$ = this;
    }
}
