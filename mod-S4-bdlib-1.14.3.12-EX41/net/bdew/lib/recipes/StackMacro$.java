// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class StackMacro$ extends AbstractFunction1<Object, StackMacro> implements Serializable
{
    public static final StackMacro$ MODULE$;
    
    static {
        new StackMacro$();
    }
    
    public final String toString() {
        return "StackMacro";
    }
    
    public StackMacro apply(final char id) {
        return new StackMacro(id);
    }
    
    public Option<Object> unapply(final StackMacro x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToCharacter(x$0.id())));
    }
    
    private Object readResolve() {
        return StackMacro$.MODULE$;
    }
    
    private StackMacro$() {
        MODULE$ = this;
    }
}
