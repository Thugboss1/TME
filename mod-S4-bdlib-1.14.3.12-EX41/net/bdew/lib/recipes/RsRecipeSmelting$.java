// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction4;

public final class RsRecipeSmelting$ extends AbstractFunction4<StackRef, StackRef, Object, Object, RsRecipeSmelting> implements Serializable
{
    public static final RsRecipeSmelting$ MODULE$;
    
    static {
        new RsRecipeSmelting$();
    }
    
    public final String toString() {
        return "RsRecipeSmelting";
    }
    
    public RsRecipeSmelting apply(final StackRef in, final StackRef result, final int cnt, final float xp) {
        return new RsRecipeSmelting(in, result, cnt, xp);
    }
    
    public Option<Tuple4<StackRef, StackRef, Object, Object>> unapply(final RsRecipeSmelting x$0) {
        return (Option<Tuple4<StackRef, StackRef, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)x$0.in(), (Object)x$0.result(), (Object)BoxesRunTime.boxToInteger(x$0.cnt()), (Object)BoxesRunTime.boxToFloat(x$0.xp()))));
    }
    
    private Object readResolve() {
        return RsRecipeSmelting$.MODULE$;
    }
    
    private RsRecipeSmelting$() {
        MODULE$ = this;
    }
}
