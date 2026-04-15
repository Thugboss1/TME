// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class CndHaveMod$ extends AbstractFunction1<String, CndHaveMod> implements Serializable
{
    public static final CndHaveMod$ MODULE$;
    
    static {
        new CndHaveMod$();
    }
    
    public final String toString() {
        return "CndHaveMod";
    }
    
    public CndHaveMod apply(final String mod) {
        return new CndHaveMod(mod);
    }
    
    public Option<String> unapply(final CndHaveMod x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.mod()));
    }
    
    private Object readResolve() {
        return CndHaveMod$.MODULE$;
    }
    
    private CndHaveMod$() {
        MODULE$ = this;
    }
}
