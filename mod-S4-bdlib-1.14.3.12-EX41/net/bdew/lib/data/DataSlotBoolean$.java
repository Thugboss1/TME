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

public final class DataSlotBoolean$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotBoolean> implements Serializable
{
    public static final DataSlotBoolean$ MODULE$;
    
    static {
        new DataSlotBoolean$();
    }
    
    public final String toString() {
        return "DataSlotBoolean";
    }
    
    public DataSlotBoolean apply(final String name, final DataSlotContainer parent, final boolean default) {
        return new DataSlotBoolean(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotBoolean x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToBoolean(x$0.default()))));
    }
    
    public boolean $lessinit$greater$default$3() {
        return false;
    }
    
    public boolean apply$default$3() {
        return false;
    }
    
    private Object readResolve() {
        return DataSlotBoolean$.MODULE$;
    }
    
    private DataSlotBoolean$() {
        MODULE$ = this;
    }
}
