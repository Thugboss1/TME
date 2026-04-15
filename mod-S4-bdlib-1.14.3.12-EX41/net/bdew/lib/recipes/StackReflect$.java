// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction3;

public final class StackReflect$ extends AbstractFunction3<String, String, Object, StackReflect> implements Serializable
{
    public static final StackReflect$ MODULE$;
    
    static {
        new StackReflect$();
    }
    
    public final String toString() {
        return "StackReflect";
    }
    
    public StackReflect apply(final String cls, final String field, final int meta) {
        return new StackReflect(cls, field, meta);
    }
    
    public Option<Tuple3<String, String, Object>> unapply(final StackReflect x$0) {
        return (Option<Tuple3<String, String, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.cls(), (Object)x$0.field(), (Object)BoxesRunTime.boxToInteger(x$0.meta()))));
    }
    
    private Object readResolve() {
        return StackReflect$.MODULE$;
    }
    
    private StackReflect$() {
        MODULE$ = this;
    }
}
