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

public final class DataSlotShort$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotShort> implements Serializable
{
    public static final DataSlotShort$ MODULE$;
    
    static {
        new DataSlotShort$();
    }
    
    public final String toString() {
        return "DataSlotShort";
    }
    
    public DataSlotShort apply(final String name, final DataSlotContainer parent, final short default) {
        return new DataSlotShort(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotShort x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToShort(x$0.default()))));
    }
    
    public short $lessinit$greater$default$3() {
        return 0;
    }
    
    public short apply$default$3() {
        return 0;
    }
    
    private Object readResolve() {
        return DataSlotShort$.MODULE$;
    }
    
    private DataSlotShort$() {
        MODULE$ = this;
    }
}
