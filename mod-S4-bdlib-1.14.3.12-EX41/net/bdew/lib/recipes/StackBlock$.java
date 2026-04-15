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

public final class StackBlock$ extends AbstractFunction3<String, String, Object, StackBlock> implements Serializable
{
    public static final StackBlock$ MODULE$;
    
    static {
        new StackBlock$();
    }
    
    public final String toString() {
        return "StackBlock";
    }
    
    public StackBlock apply(final String mod, final String name, final int meta) {
        return new StackBlock(mod, name, meta);
    }
    
    public Option<Tuple3<String, String, Object>> unapply(final StackBlock x$0) {
        return (Option<Tuple3<String, String, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.mod(), (Object)x$0.name(), (Object)BoxesRunTime.boxToInteger(x$0.meta()))));
    }
    
    private Object readResolve() {
        return StackBlock$.MODULE$;
    }
    
    private StackBlock$() {
        MODULE$ = this;
    }
}
