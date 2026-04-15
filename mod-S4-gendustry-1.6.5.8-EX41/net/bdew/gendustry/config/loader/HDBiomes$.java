// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

public final class HDBiomes$ extends AbstractFunction1<List<String>, HDBiomes> implements Serializable
{
    public static final HDBiomes$ MODULE$;
    
    static {
        new HDBiomes$();
    }
    
    public final String toString() {
        return "HDBiomes";
    }
    
    public HDBiomes apply(final List<String> biomes) {
        return new HDBiomes(biomes);
    }
    
    public Option<List<String>> unapply(final HDBiomes x$0) {
        return (Option<List<String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.biomes()));
    }
    
    private Object readResolve() {
        return HDBiomes$.MODULE$;
    }
    
    private HDBiomes$() {
        MODULE$ = this;
    }
}
