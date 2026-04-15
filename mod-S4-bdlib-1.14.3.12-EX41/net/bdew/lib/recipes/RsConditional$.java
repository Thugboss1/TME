// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction3;

public final class RsConditional$ extends AbstractFunction3<Condition, List<RecipeStatement>, List<RecipeStatement>, RsConditional> implements Serializable
{
    public static final RsConditional$ MODULE$;
    
    static {
        new RsConditional$();
    }
    
    public final String toString() {
        return "RsConditional";
    }
    
    public RsConditional apply(final Condition cond, final List<RecipeStatement> thn, final List<RecipeStatement> els) {
        return new RsConditional(cond, thn, els);
    }
    
    public Option<Tuple3<Condition, List<RecipeStatement>, List<RecipeStatement>>> unapply(final RsConditional x$0) {
        return (Option<Tuple3<Condition, List<RecipeStatement>, List<RecipeStatement>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.cond(), (Object)x$0.thn(), (Object)x$0.els())));
    }
    
    private Object readResolve() {
        return RsConditional$.MODULE$;
    }
    
    private RsConditional$() {
        MODULE$ = this;
    }
}
