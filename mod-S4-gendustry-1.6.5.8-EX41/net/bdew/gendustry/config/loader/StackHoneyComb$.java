// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class StackHoneyComb$ extends AbstractFunction1<String, StackHoneyComb> implements Serializable
{
    public static final StackHoneyComb$ MODULE$;
    
    static {
        new StackHoneyComb$();
    }
    
    public final String toString() {
        return "StackHoneyComb";
    }
    
    public StackHoneyComb apply(final String name) {
        return new StackHoneyComb(name);
    }
    
    public Option<String> unapply(final StackHoneyComb x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.name()));
    }
    
    private Object readResolve() {
        return StackHoneyComb$.MODULE$;
    }
    
    private StackHoneyComb$() {
        MODULE$ = this;
    }
}
