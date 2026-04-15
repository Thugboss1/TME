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

public final class RecipeModeExtend$ implements RecipeMode, Product, Serializable
{
    public static final RecipeModeExtend$ MODULE$;
    
    static {
        new RecipeModeExtend$();
    }
    
    public String productPrefix() {
        return "RecipeModeExtend";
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
        return x$1 instanceof RecipeModeExtend$;
    }
    
    @Override
    public int hashCode() {
        return -1344455957;
    }
    
    @Override
    public String toString() {
        return "RecipeModeExtend";
    }
    
    private Object readResolve() {
        return RecipeModeExtend$.MODULE$;
    }
    
    private RecipeModeExtend$() {
        Product$class.$init$((Product)(MODULE$ = this));
    }
}
