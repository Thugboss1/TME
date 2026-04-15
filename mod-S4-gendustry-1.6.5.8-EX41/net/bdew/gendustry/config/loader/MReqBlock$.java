// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.StackBlock;
import scala.runtime.AbstractFunction1;

public final class MReqBlock$ extends AbstractFunction1<StackBlock, MReqBlock> implements Serializable
{
    public static final MReqBlock$ MODULE$;
    
    static {
        new MReqBlock$();
    }
    
    public final String toString() {
        return "MReqBlock";
    }
    
    public MReqBlock apply(final StackBlock block) {
        return new MReqBlock(block);
    }
    
    public Option<StackBlock> unapply(final MReqBlock x$0) {
        return (Option<StackBlock>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.block()));
    }
    
    private Object readResolve() {
        return MReqBlock$.MODULE$;
    }
    
    private MReqBlock$() {
        MODULE$ = this;
    }
}
