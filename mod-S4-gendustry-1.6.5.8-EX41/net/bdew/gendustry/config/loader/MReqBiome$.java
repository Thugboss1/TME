// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction1;

public final class MReqBiome$ extends AbstractFunction1<String, MReqBiome> implements Serializable
{
    public static final MReqBiome$ MODULE$;
    
    static {
        new MReqBiome$();
    }
    
    public final String toString() {
        return "MReqBiome";
    }
    
    public MReqBiome apply(final String biome) {
        return new MReqBiome(biome);
    }
    
    public Option<String> unapply(final MReqBiome x$0) {
        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.biome()));
    }
    
    private Object readResolve() {
        return MReqBiome$.MODULE$;
    }
    
    private MReqBiome$() {
        MODULE$ = this;
    }
}
