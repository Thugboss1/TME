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

public final class FAPlantTypeAny$ implements FAPlantType, Product, Serializable
{
    public static final FAPlantTypeAny$ MODULE$;
    
    static {
        new FAPlantTypeAny$();
    }
    
    public String productPrefix() {
        return "FAPlantTypeAny";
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
        return x$1 instanceof FAPlantTypeAny$;
    }
    
    @Override
    public int hashCode() {
        return 294374338;
    }
    
    @Override
    public String toString() {
        return "FAPlantTypeAny";
    }
    
    private Object readResolve() {
        return FAPlantTypeAny$.MODULE$;
    }
    
    private FAPlantTypeAny$() {
        Product$class.$init$((Product)(MODULE$ = this));
    }
}
