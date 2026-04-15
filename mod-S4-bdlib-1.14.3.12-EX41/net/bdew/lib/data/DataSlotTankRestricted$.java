// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple6;
import scala.Option;
import scala.Serializable;
import net.minecraftforge.fluids.Fluid;
import net.bdew.lib.data.base.DataSlotContainerTicking;
import scala.runtime.AbstractFunction6;

public final class DataSlotTankRestricted$ extends AbstractFunction6<String, DataSlotContainerTicking, Object, Fluid, Object, Object, DataSlotTankRestricted> implements Serializable
{
    public static final DataSlotTankRestricted$ MODULE$;
    
    static {
        new DataSlotTankRestricted$();
    }
    
    public final String toString() {
        return "DataSlotTankRestricted";
    }
    
    public DataSlotTankRestricted apply(final String name, final DataSlotContainerTicking parent, final int size, final Fluid filterFluid, final boolean canFillExternal, final boolean canDrainExternal) {
        return new DataSlotTankRestricted(name, parent, size, filterFluid, canFillExternal, canDrainExternal);
    }
    
    public Option<Tuple6<String, DataSlotContainerTicking, Object, Fluid, Object, Object>> unapply(final DataSlotTankRestricted x$0) {
        return (Option<Tuple6<String, DataSlotContainerTicking, Object, Fluid, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple6((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToInteger(x$0.size()), (Object)x$0.filterFluid(), (Object)BoxesRunTime.boxToBoolean(x$0.canFillExternal()), (Object)BoxesRunTime.boxToBoolean(x$0.canDrainExternal()))));
    }
    
    public boolean $lessinit$greater$default$5() {
        return true;
    }
    
    public boolean $lessinit$greater$default$6() {
        return true;
    }
    
    public boolean apply$default$5() {
        return true;
    }
    
    public boolean apply$default$6() {
        return true;
    }
    
    private Object readResolve() {
        return DataSlotTankRestricted$.MODULE$;
    }
    
    private DataSlotTankRestricted$() {
        MODULE$ = this;
    }
}
