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

public final class DataSlotByte$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotByte> implements Serializable
{
    public static final DataSlotByte$ MODULE$;
    
    static {
        new DataSlotByte$();
    }
    
    public final String toString() {
        return "DataSlotByte";
    }
    
    public DataSlotByte apply(final String name, final DataSlotContainer parent, final byte default) {
        return new DataSlotByte(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotByte x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToByte(x$0.default()))));
    }
    
    public byte $lessinit$greater$default$3() {
        return 0;
    }
    
    public byte apply$default$3() {
        return 0;
    }
    
    private Object readResolve() {
        return DataSlotByte$.MODULE$;
    }
    
    private DataSlotByte$() {
        MODULE$ = this;
    }
}
