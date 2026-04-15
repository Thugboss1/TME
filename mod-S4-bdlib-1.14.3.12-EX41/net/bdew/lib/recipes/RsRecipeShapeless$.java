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
import scala.runtime.AbstractFunction3;

public final class RsRecipeShapeless$ extends AbstractFunction3<String, StackRef, Object, RsRecipeShapeless> implements Serializable
{
    public static final RsRecipeShapeless$ MODULE$;
    
    static {
        new RsRecipeShapeless$();
    }
    
    public final String toString() {
        return "RsRecipeShapeless";
    }
    
    public RsRecipeShapeless apply(final String rec, final StackRef result, final int cnt) {
        return new RsRecipeShapeless(rec, result, cnt);
    }
    
    public Option<Tuple3<String, StackRef, Object>> unapply(final RsRecipeShapeless x$0) {
        return (Option<Tuple3<String, StackRef, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.rec(), (Object)x$0.result(), (Object)BoxesRunTime.boxToInteger(x$0.cnt()))));
    }
    
    private Object readResolve() {
        return RsRecipeShapeless$.MODULE$;
    }
    
    private RsRecipeShapeless$() {
        MODULE$ = this;
    }
}
