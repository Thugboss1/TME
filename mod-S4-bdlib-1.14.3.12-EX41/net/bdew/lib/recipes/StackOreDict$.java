// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class StackOreDict$ extends AbstractFunction1<String, StackOreDict> implements Serializable
{
    public static final StackOreDict$ MODULE$;
    
    static {
        new StackOreDict$();
    }
    
    public final String toString() {
        return "StackOreDict";
    }
    
    public StackOreDict apply(final String id) {
        return new StackOreDict(id);
    }
    
    public Option<String> unapply(final StackOreDict x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.id()));
    }
    
    private Object readResolve() {
        return StackOreDict$.MODULE$;
    }
    
    private StackOreDict$() {
        MODULE$ = this;
    }
}
