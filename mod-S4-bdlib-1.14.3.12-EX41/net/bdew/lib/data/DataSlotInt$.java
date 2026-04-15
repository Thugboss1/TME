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

public final class DataSlotInt$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotInt> implements Serializable
{
    public static final DataSlotInt$ MODULE$;
    
    static {
        new DataSlotInt$();
    }
    
    public final String toString() {
        return "DataSlotInt";
    }
    
    public DataSlotInt apply(final String name, final DataSlotContainer parent, final int default) {
        return new DataSlotInt(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotInt x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToInteger(x$0.default()))));
    }
    
    public int $lessinit$greater$default$3() {
        return 0;
    }
    
    public int apply$default$3() {
        return 0;
    }
    
    private Object readResolve() {
        return DataSlotInt$.MODULE$;
    }
    
    private DataSlotInt$() {
        MODULE$ = this;
    }
}
