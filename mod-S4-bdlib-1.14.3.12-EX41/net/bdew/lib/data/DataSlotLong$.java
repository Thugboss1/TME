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

public final class DataSlotLong$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotLong> implements Serializable
{
    public static final DataSlotLong$ MODULE$;
    
    static {
        new DataSlotLong$();
    }
    
    public final String toString() {
        return "DataSlotLong";
    }
    
    public DataSlotLong apply(final String name, final DataSlotContainer parent, final long default) {
        return new DataSlotLong(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotLong x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToLong(x$0.default()))));
    }
    
    public long $lessinit$greater$default$3() {
        return 0L;
    }
    
    public long apply$default$3() {
        return 0L;
    }
    
    private Object readResolve() {
        return DataSlotLong$.MODULE$;
    }
    
    private DataSlotLong$() {
        MODULE$ = this;
    }
}
