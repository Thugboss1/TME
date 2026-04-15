// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import scala.collection.Seq;
import scala.runtime.AbstractFunction3;

public final class RsRecipeShaped$ extends AbstractFunction3<Seq<String>, StackRef, Object, RsRecipeShaped> implements Serializable
{
    public static final RsRecipeShaped$ MODULE$;
    
    static {
        new RsRecipeShaped$();
    }
    
    public final String toString() {
        return "RsRecipeShaped";
    }
    
    public RsRecipeShaped apply(final Seq<String> rec, final StackRef result, final int cnt) {
        return new RsRecipeShaped(rec, result, cnt);
    }
    
    public Option<Tuple3<Seq<String>, StackRef, Object>> unapply(final RsRecipeShaped x$0) {
        return (Option<Tuple3<Seq<String>, StackRef, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.rec(), (Object)x$0.result(), (Object)BoxesRunTime.boxToInteger(x$0.cnt()))));
    }
    
    private Object readResolve() {
        return RsRecipeShaped$.MODULE$;
    }
    
    private RsRecipeShaped$() {
        MODULE$ = this;
    }
}
