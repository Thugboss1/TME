// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class StackApiaryUpgrade$ extends AbstractFunction1<String, StackApiaryUpgrade> implements Serializable
{
    public static final StackApiaryUpgrade$ MODULE$;
    
    static {
        new StackApiaryUpgrade$();
    }
    
    public final String toString() {
        return "StackApiaryUpgrade";
    }
    
    public StackApiaryUpgrade apply(final String name) {
        return new StackApiaryUpgrade(name);
    }
    
    public Option<String> unapply(final StackApiaryUpgrade x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.name()));
    }
    
    private Object readResolve() {
        return StackApiaryUpgrade$.MODULE$;
    }
    
    private StackApiaryUpgrade$() {
        MODULE$ = this;
    }
}
