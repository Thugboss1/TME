// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction4;

public final class StackGetter$ extends AbstractFunction4<String, String, String, Object, StackGetter> implements Serializable
{
    public static final StackGetter$ MODULE$;
    
    static {
        new StackGetter$();
    }
    
    public final String toString() {
        return "StackGetter";
    }
    
    public StackGetter apply(final String cls, final String method, final String name, final int meta) {
        return new StackGetter(cls, method, name, meta);
    }
    
    public Option<Tuple4<String, String, String, Object>> unapply(final StackGetter x$0) {
        return (Option<Tuple4<String, String, String, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)x$0.cls(), (Object)x$0.method(), (Object)x$0.name(), (Object)BoxesRunTime.boxToInteger(x$0.meta()))));
    }
    
    private Object readResolve() {
        return StackGetter$.MODULE$;
    }
    
    private StackGetter$() {
        MODULE$ = this;
    }
}
