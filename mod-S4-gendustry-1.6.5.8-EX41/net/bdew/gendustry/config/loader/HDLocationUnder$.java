// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class HDLocationUnder$ extends AbstractFunction1<BlockFilterDef, HDLocationUnder> implements Serializable
{
    public static final HDLocationUnder$ MODULE$;
    
    static {
        new HDLocationUnder$();
    }
    
    public final String toString() {
        return "HDLocationUnder";
    }
    
    public HDLocationUnder apply(final BlockFilterDef blocks) {
        return new HDLocationUnder(blocks);
    }
    
    public Option<BlockFilterDef> unapply(final HDLocationUnder x$0) {
        return (Option<BlockFilterDef>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return HDLocationUnder$.MODULE$;
    }
    
    private HDLocationUnder$() {
        MODULE$ = this;
    }
}
