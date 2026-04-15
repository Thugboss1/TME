// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import net.minecraft.util.ResourceLocation;
import scala.runtime.AbstractFunction1;

public final class HDModelLocation$ extends AbstractFunction1<ResourceLocation, HDModelLocation> implements Serializable
{
    public static final HDModelLocation$ MODULE$;
    
    static {
        new HDModelLocation$();
    }
    
    public final String toString() {
        return "HDModelLocation";
    }
    
    public HDModelLocation apply(final ResourceLocation loc) {
        return new HDModelLocation(loc);
    }
    
    public Option<ResourceLocation> unapply(final HDModelLocation x$0) {
        return (Option<ResourceLocation>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.loc()));
    }
    
    private Object readResolve() {
        return HDModelLocation$.MODULE$;
    }
    
    private HDModelLocation$() {
        MODULE$ = this;
    }
}
