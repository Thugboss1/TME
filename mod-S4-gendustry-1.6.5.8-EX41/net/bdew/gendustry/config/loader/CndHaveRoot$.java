// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class CndHaveRoot$ extends AbstractFunction1<String, CndHaveRoot> implements Serializable
{
    public static final CndHaveRoot$ MODULE$;
    
    static {
        new CndHaveRoot$();
    }
    
    public final String toString() {
        return "CndHaveRoot";
    }
    
    public CndHaveRoot apply(final String name) {
        return new CndHaveRoot(name);
    }
    
    public Option<String> unapply(final CndHaveRoot x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.name()));
    }
    
    private Object readResolve() {
        return CndHaveRoot$.MODULE$;
    }
    
    private CndHaveRoot$() {
        MODULE$ = this;
    }
}
