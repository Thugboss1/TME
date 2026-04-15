// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class CndHaveAPI$ extends AbstractFunction1<String, CndHaveAPI> implements Serializable
{
    public static final CndHaveAPI$ MODULE$;
    
    static {
        new CndHaveAPI$();
    }
    
    public final String toString() {
        return "CndHaveAPI";
    }
    
    public CndHaveAPI apply(final String api) {
        return new CndHaveAPI(api);
    }
    
    public Option<String> unapply(final CndHaveAPI x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.api()));
    }
    
    private Object readResolve() {
        return CndHaveAPI$.MODULE$;
    }
    
    private CndHaveAPI$() {
        MODULE$ = this;
    }
}
