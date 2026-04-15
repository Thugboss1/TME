// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.nbt.Type;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.Serializable;

public final class DataSlotOption$ implements Serializable
{
    public static final DataSlotOption$ MODULE$;
    
    static {
        new DataSlotOption$();
    }
    
    @Override
    public final String toString() {
        return "DataSlotOption";
    }
    
    public <T> DataSlotOption<T> apply(final String name, final DataSlotContainer parent, final Type<T> evidence$4) {
        return new DataSlotOption<T>(name, parent, evidence$4);
    }
    
    public <T> Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotOption<T> x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotOption$.MODULE$;
    }
    
    private DataSlotOption$() {
        MODULE$ = this;
    }
}
