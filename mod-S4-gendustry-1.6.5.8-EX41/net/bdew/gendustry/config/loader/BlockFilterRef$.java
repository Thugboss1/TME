// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.StackRef;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

public final class BlockFilterRef$ extends AbstractFunction1<List<StackRef>, BlockFilterRef> implements Serializable
{
    public static final BlockFilterRef$ MODULE$;
    
    static {
        new BlockFilterRef$();
    }
    
    public final String toString() {
        return "BlockFilterRef";
    }
    
    public BlockFilterRef apply(final List<StackRef> blocks) {
        return new BlockFilterRef(blocks);
    }
    
    public Option<List<StackRef>> unapply(final BlockFilterRef x$0) {
        return (Option<List<StackRef>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return BlockFilterRef$.MODULE$;
    }
    
    private BlockFilterRef$() {
        MODULE$ = this;
    }
}
