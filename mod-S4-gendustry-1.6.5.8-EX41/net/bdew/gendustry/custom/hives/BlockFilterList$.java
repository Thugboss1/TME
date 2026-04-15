// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import net.minecraft.block.Block;
import scala.Tuple2;
import scala.collection.immutable.Set;
import scala.runtime.AbstractFunction1;

public final class BlockFilterList$ extends AbstractFunction1<Set<Tuple2<Block, Object>>, BlockFilterList> implements Serializable
{
    public static final BlockFilterList$ MODULE$;
    
    static {
        new BlockFilterList$();
    }
    
    public final String toString() {
        return "BlockFilterList";
    }
    
    public BlockFilterList apply(final Set<Tuple2<Block, Object>> valid) {
        return new BlockFilterList(valid);
    }
    
    public Option<Set<Tuple2<Block, Object>>> unapply(final BlockFilterList x$0) {
        return (Option<Set<Tuple2<Block, Object>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.valid()));
    }
    
    private Object readResolve() {
        return BlockFilterList$.MODULE$;
    }
    
    private BlockFilterList$() {
        MODULE$ = this;
    }
}
