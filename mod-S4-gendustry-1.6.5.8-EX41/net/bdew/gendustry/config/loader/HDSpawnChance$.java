// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class HDSpawnChance$ extends AbstractFunction1<Object, HDSpawnChance> implements Serializable
{
    public static final HDSpawnChance$ MODULE$;
    
    static {
        new HDSpawnChance$();
    }
    
    public final String toString() {
        return "HDSpawnChance";
    }
    
    public HDSpawnChance apply(final float chance) {
        return new HDSpawnChance(chance);
    }
    
    public Option<Object> unapply(final HDSpawnChance x$0) {
        return (Option<Object>)((x$0 == null) ? None$.MODULE$ : new Some((Object)BoxesRunTime.boxToFloat(x$0.chance())));
    }
    
    private Object readResolve() {
        return HDSpawnChance$.MODULE$;
    }
    
    private HDSpawnChance$() {
        MODULE$ = this;
    }
}
