// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class StackHoneyDrop$ extends AbstractFunction1<String, StackHoneyDrop> implements Serializable
{
    public static final StackHoneyDrop$ MODULE$;
    
    static {
        new StackHoneyDrop$();
    }
    
    public final String toString() {
        return "StackHoneyDrop";
    }
    
    public StackHoneyDrop apply(final String name) {
        return new StackHoneyDrop(name);
    }
    
    public Option<String> unapply(final StackHoneyDrop x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.name()));
    }
    
    private Object readResolve() {
        return StackHoneyDrop$.MODULE$;
    }
    
    private StackHoneyDrop$() {
        MODULE$ = this;
    }
}
