// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction2;

public final class DataSlotGameProfile$ extends AbstractFunction2<String, DataSlotContainer, DataSlotGameProfile> implements Serializable
{
    public static final DataSlotGameProfile$ MODULE$;
    
    static {
        new DataSlotGameProfile$();
    }
    
    public final String toString() {
        return "DataSlotGameProfile";
    }
    
    public DataSlotGameProfile apply(final String name, final DataSlotContainer parent) {
        return new DataSlotGameProfile(name, parent);
    }
    
    public Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotGameProfile x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotGameProfile$.MODULE$;
    }
    
    private DataSlotGameProfile$() {
        MODULE$ = this;
    }
}
