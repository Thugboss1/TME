// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

public final class RsRecipes$ extends AbstractFunction1<List<RecipeStatement>, RsRecipes> implements Serializable
{
    public static final RsRecipes$ MODULE$;
    
    static {
        new RsRecipes$();
    }
    
    public final String toString() {
        return "RsRecipes";
    }
    
    public RsRecipes apply(final List<RecipeStatement> list) {
        return new RsRecipes(list);
    }
    
    public Option<List<RecipeStatement>> unapply(final RsRecipes x$0) {
        return (Option<List<RecipeStatement>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.list()));
    }
    
    private Object readResolve() {
        return RsRecipes$.MODULE$;
    }
    
    private RsRecipes$() {
        MODULE$ = this;
    }
}
