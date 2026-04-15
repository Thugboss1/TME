// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class HDLocationAbove$ extends AbstractFunction1<BlockFilterDef, HDLocationAbove> implements Serializable
{
    public static final HDLocationAbove$ MODULE$;
    
    static {
        new HDLocationAbove$();
    }
    
    public final String toString() {
        return "HDLocationAbove";
    }
    
    public HDLocationAbove apply(final BlockFilterDef blocks) {
        return new HDLocationAbove(blocks);
    }
    
    public Option<BlockFilterDef> unapply(final HDLocationAbove x$0) {
        return (Option<BlockFilterDef>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return HDLocationAbove$.MODULE$;
    }
    
    private HDLocationAbove$() {
        MODULE$ = this;
    }
}
