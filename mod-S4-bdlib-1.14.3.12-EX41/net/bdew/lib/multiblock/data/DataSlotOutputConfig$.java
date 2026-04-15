// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.collection.mutable.Map;
import scala.Serializable;

public final class DataSlotOutputConfig$ implements Serializable
{
    public static final DataSlotOutputConfig$ MODULE$;
    
    static {
        new DataSlotOutputConfig$();
    }
    
    public Map<Object, OutputConfig> dataSlotOutputConfig2map(final DataSlotOutputConfig v) {
        return v.map();
    }
    
    public DataSlotOutputConfig apply(final String name, final DataSlotContainer parent, final int slots) {
        return new DataSlotOutputConfig(name, parent, slots);
    }
    
    public Option<Tuple3<String, DataSlotContainer, Object>> unapply(final DataSlotOutputConfig x$0) {
        return (Option<Tuple3<String, DataSlotContainer, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)BoxesRunTime.boxToInteger(x$0.slots()))));
    }
    
    private Object readResolve() {
        return DataSlotOutputConfig$.MODULE$;
    }
    
    private DataSlotOutputConfig$() {
        MODULE$ = this;
    }
}
