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

public final class CsRecipeBlock$ extends AbstractFunction1<List<RecipeStatement>, CsRecipeBlock> implements Serializable
{
    public static final CsRecipeBlock$ MODULE$;
    
    static {
        new CsRecipeBlock$();
    }
    
    public final String toString() {
        return "CsRecipeBlock";
    }
    
    public CsRecipeBlock apply(final List<RecipeStatement> list) {
        return new CsRecipeBlock(list);
    }
    
    public Option<List<RecipeStatement>> unapply(final CsRecipeBlock x$0) {
        return (Option<List<RecipeStatement>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.list()));
    }
    
    private Object readResolve() {
        return CsRecipeBlock$.MODULE$;
    }
    
    private CsRecipeBlock$() {
        MODULE$ = this;
    }
}
