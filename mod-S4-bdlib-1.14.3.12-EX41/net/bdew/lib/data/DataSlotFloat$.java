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

public final class DataSlotFloat$ extends AbstractFunction3<String, DataSlotContainer, Object, DataSlotFloat> implements Serializable
{
    public static final DataSlotFloat$ MODULE$;
    
    static {
        new DataSlotFloat$();
    }
    
    public final String toString() {
        return "DataSlotFloat";
    }
    
    public DataSlotFloat apply(final String name, final DataSlotContainer parent, final float default) {
        return new DataSlotFloat(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotFloat x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToFloat(x$0.default()))));
    }
    
    public float $lessinit$greater$default$3() {
        return 0.0f;
    }
    
    public float apply$default$3() {
        return 0.0f;
    }
    
    private Object readResolve() {
        return DataSlotFloat$.MODULE$;
    }
    
    private DataSlotFloat$() {
        MODULE$ = this;
    }
}
