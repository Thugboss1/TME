// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class HDLocationNear$ extends AbstractFunction1<BlockFilterDef, HDLocationNear> implements Serializable
{
    public static final HDLocationNear$ MODULE$;
    
    static {
        new HDLocationNear$();
    }
    
    public final String toString() {
        return "HDLocationNear";
    }
    
    public HDLocationNear apply(final BlockFilterDef blocks) {
        return new HDLocationNear(blocks);
    }
    
    public Option<BlockFilterDef> unapply(final HDLocationNear x$0) {
        return (Option<BlockFilterDef>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return HDLocationNear$.MODULE$;
    }
    
    private HDLocationNear$() {
        MODULE$ = this;
    }
}
