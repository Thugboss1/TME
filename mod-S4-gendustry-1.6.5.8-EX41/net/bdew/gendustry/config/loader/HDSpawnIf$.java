// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.Condition;
import scala.runtime.AbstractFunction1;

public final class HDSpawnIf$ extends AbstractFunction1<Condition, HDSpawnIf> implements Serializable
{
    public static final HDSpawnIf$ MODULE$;
    
    static {
        new HDSpawnIf$();
    }
    
    public final String toString() {
        return "HDSpawnIf";
    }
    
    public HDSpawnIf apply(final Condition condition) {
        return new HDSpawnIf(condition);
    }
    
    public Option<Condition> unapply(final HDSpawnIf x$0) {
        return (Option<Condition>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.condition()));
    }
    
    private Object readResolve() {
        return HDSpawnIf$.MODULE$;
    }
    
    private HDSpawnIf$() {
        MODULE$ = this;
    }
}
