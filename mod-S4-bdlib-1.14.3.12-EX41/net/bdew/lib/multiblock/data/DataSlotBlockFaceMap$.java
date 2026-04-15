// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.block.BlockFace;
import scala.collection.mutable.Map;
import scala.Serializable;

public final class DataSlotBlockFaceMap$ implements Serializable
{
    public static final DataSlotBlockFaceMap$ MODULE$;
    
    static {
        new DataSlotBlockFaceMap$();
    }
    
    public Map<BlockFace, Object> dataSlotBlockFaceMap2map(final DataSlotBlockFaceMap v) {
        return v.map();
    }
    
    public DataSlotBlockFaceMap apply(final String name, final DataSlotContainer parent) {
        return new DataSlotBlockFaceMap(name, parent);
    }
    
    public Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotBlockFaceMap x$0) {
        return (Option<Tuple2<String, DataSlotContainer>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.name(), (Object)x$0.parent())));
    }
    
    private Object readResolve() {
        return DataSlotBlockFaceMap$.MODULE$;
    }
    
    private DataSlotBlockFaceMap$() {
        MODULE$ = this;
    }
}
