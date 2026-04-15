// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class HDReplace$ extends AbstractFunction1<BlockFilterDef, HDReplace> implements Serializable
{
    public static final HDReplace$ MODULE$;
    
    static {
        new HDReplace$();
    }
    
    public final String toString() {
        return "HDReplace";
    }
    
    public HDReplace apply(final BlockFilterDef blocks) {
        return new HDReplace(blocks);
    }
    
    public Option<BlockFilterDef> unapply(final HDReplace x$0) {
        return (Option<BlockFilterDef>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.blocks()));
    }
    
    private Object readResolve() {
        return HDReplace$.MODULE$;
    }
    
    private HDReplace$() {
        MODULE$ = this;
    }
}
