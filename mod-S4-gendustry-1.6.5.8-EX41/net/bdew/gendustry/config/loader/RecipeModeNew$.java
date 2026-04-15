// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Serializable;
import scala.Product;

public final class RecipeModeNew$ implements RecipeMode, Product, Serializable
{
    public static final RecipeModeNew$ MODULE$;
    
    static {
        new RecipeModeNew$();
    }
    
    public String productPrefix() {
        return "RecipeModeNew";
    }
    
    public int productArity() {
        return 0;
    }
    
    public Object productElement(final int x$1) {
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof RecipeModeNew$;
    }
    
    @Override
    public int hashCode() {
        return -1145034897;
    }
    
    @Override
    public String toString() {
        return "RecipeModeNew";
    }
    
    private Object readResolve() {
        return RecipeModeNew$.MODULE$;
    }
    
    private RecipeModeNew$() {
        Product$class.$init$((Product)(MODULE$ = this));
    }
}
