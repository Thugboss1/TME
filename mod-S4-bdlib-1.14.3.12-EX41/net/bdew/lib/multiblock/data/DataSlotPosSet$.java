// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.data.base.DataSlotContainer;
import net.minecraft.util.math.BlockPos;
import scala.collection.mutable.Set;
import scala.Serializable;

public final class DataSlotPosSet$ implements Serializable
{
    public static final DataSlotPosSet$ MODULE$;
    
    static {
        new DataSlotPosSet$();
    }
    
    public Set<BlockPos> dataSlotPosSet2set(final DataSlotPosSet v) {
        return v.set();
    }
    
    public DataSlotPosSet apply(final String name, final DataSlotContainer parent) {
        return new DataSlotPosSet(name, parent);
    }
    
    public Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotPosSet x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotPosSet$.MODULE$;
    }
    
    private DataSlotPosSet$() {
        MODULE$ = this;
    }
}
