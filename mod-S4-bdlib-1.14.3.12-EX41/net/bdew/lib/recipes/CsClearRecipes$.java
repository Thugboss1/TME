// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class CsClearRecipes$ extends AbstractFunction1<StackRef, CsClearRecipes> implements Serializable
{
    public static final CsClearRecipes$ MODULE$;
    
    static {
        new CsClearRecipes$();
    }
    
    public final String toString() {
        return "CsClearRecipes";
    }
    
    public CsClearRecipes apply(final StackRef res) {
        return new CsClearRecipes(res);
    }
    
    public Option<StackRef> unapply(final CsClearRecipes x$0) {
        return (Option<StackRef>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.res()));
    }
    
    private Object readResolve() {
        return CsClearRecipes$.MODULE$;
    }
    
    private CsClearRecipes$() {
        MODULE$ = this;
    }
}
