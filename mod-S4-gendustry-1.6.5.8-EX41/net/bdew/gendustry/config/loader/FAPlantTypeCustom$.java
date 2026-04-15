// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import scala.collection.immutable.Set;
import scala.runtime.AbstractFunction1;

public final class FAPlantTypeCustom$ extends AbstractFunction1<Set<String>, FAPlantTypeCustom> implements Serializable
{
    public static final FAPlantTypeCustom$ MODULE$;
    
    static {
        new FAPlantTypeCustom$();
    }
    
    public final String toString() {
        return "FAPlantTypeCustom";
    }
    
    public FAPlantTypeCustom apply(final Set<String> kinds) {
        return new FAPlantTypeCustom(kinds);
    }
    
    public Option<Set<String>> unapply(final FAPlantTypeCustom x$0) {
        return (Option<Set<String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.kinds()));
    }
    
    private Object readResolve() {
        return FAPlantTypeCustom$.MODULE$;
    }
    
    private FAPlantTypeCustom$() {
        MODULE$ = this;
    }
}
