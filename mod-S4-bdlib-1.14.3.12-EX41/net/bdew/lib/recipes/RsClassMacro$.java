// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction2;

public final class RsClassMacro$ extends AbstractFunction2<String, String, RsClassMacro> implements Serializable
{
    public static final RsClassMacro$ MODULE$;
    
    static {
        new RsClassMacro$();
    }
    
    public final String toString() {
        return "RsClassMacro";
    }
    
    public RsClassMacro apply(final String id, final String cls) {
        return new RsClassMacro(id, cls);
    }
    
    public Option<Tuple2<String, String>> unapply(final RsClassMacro x$0) {
        return (Option<Tuple2<String, String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.id(), (Object)x$0.cls())));
    }
    
    private Object readResolve() {
        return RsClassMacro$.MODULE$;
    }
    
    private RsClassMacro$() {
        MODULE$ = this;
    }
}
