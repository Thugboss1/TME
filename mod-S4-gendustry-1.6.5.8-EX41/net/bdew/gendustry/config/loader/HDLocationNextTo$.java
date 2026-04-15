// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class HDLocationNextTo$ extends AbstractFunction1<BlockFilterDef, HDLocationNextTo> implements Serializable
{
    public static final HDLocationNextTo$ MODULE$;
    
    static {
        new HDLocationNextTo$();
    }
    
    public final String toString() {
        return "HDLocationNextTo";
    }
    
    public HDLocationNextTo apply(final BlockFilterDef blocks) {
        return new HDLocationNextTo(blocks);
    }
    
    public Option<BlockFilterDef> unapply(final HDLocationNextTo x$0) {
        return (Option<BlockFilterDef>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return HDLocationNextTo$.MODULE$;
    }
    
    private HDLocationNextTo$() {
        MODULE$ = this;
    }
}
