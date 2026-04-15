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

public final class StackItem$ extends AbstractFunction3<String, String, Object, StackItem> implements Serializable
{
    public static final StackItem$ MODULE$;
    
    static {
        new StackItem$();
    }
    
    public final String toString() {
        return "StackItem";
    }
    
    public StackItem apply(final String mod, final String name, final int meta) {
        return new StackItem(mod, name, meta);
    }
    
    public Option<Tuple3<String, String, Object>> unapply(final StackItem x$0) {
        return (Option<Tuple3<String, String, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.mod(), (Object)x$0.name(), (Object)BoxesRunTime.boxToInteger(x$0.meta()))));
    }
    
    private Object readResolve() {
        return StackItem$.MODULE$;
    }
    
    private StackItem$() {
        MODULE$ = this;
    }
}
