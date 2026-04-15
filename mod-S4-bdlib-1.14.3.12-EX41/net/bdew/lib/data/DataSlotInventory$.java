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

public final class DataSlotInventory$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotInventory> implements Serializable
{
    public static final DataSlotInventory$ MODULE$;
    
    static {
        new DataSlotInventory$();
    }
    
    public final String toString() {
        return "DataSlotInventory";
    }
    
    public DataSlotInventory apply(final String name, final DataSlotContainer parent, final int size) {
        return new DataSlotInventory(name, parent, size);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotInventory x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToInteger(x$0.size()))));
    }
    
    private Object readResolve() {
        return DataSlotInventory$.MODULE$;
    }
    
    private DataSlotInventory$() {
        MODULE$ = this;
    }
}
