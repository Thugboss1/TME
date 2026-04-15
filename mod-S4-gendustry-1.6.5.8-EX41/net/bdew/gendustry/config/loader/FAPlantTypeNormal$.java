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

public final class FAPlantTypeNormal$ implements FAPlantType, Product, Serializable
{
    public static final FAPlantTypeNormal$ MODULE$;
    
    static {
        new FAPlantTypeNormal$();
    }
    
    public String productPrefix() {
        return "FAPlantTypeNormal";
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
        return x$1 instanceof FAPlantTypeNormal$;
    }
    
    @Override
    public int hashCode() {
        return -244313263;
    }
    
    @Override
    public String toString() {
        return "FAPlantTypeNormal";
    }
    
    private Object readResolve() {
        return FAPlantTypeNormal$.MODULE$;
    }
    
    private FAPlantTypeNormal$() {
        Product$class.$init$((Product)(MODULE$ = this));
    }
}
