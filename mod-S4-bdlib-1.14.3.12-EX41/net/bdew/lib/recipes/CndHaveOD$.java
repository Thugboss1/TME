// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class CndHaveOD$ extends AbstractFunction1<String, CndHaveOD> implements Serializable
{
    public static final CndHaveOD$ MODULE$;
    
    static {
        new CndHaveOD$();
    }
    
    public final String toString() {
        return "CndHaveOD";
    }
    
    public CndHaveOD apply(final String od) {
        return new CndHaveOD(od);
    }
    
    public Option<String> unapply(final CndHaveOD x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.od()));
    }
    
    private Object readResolve() {
        return CndHaveOD$.MODULE$;
    }
    
    private CndHaveOD$() {
        MODULE$ = this;
    }
}
