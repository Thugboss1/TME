// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Some;
import scala.None$;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.recipes.StackRef;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

public final class FADAccepts$ extends AbstractFunction1<List<StackRef>, FADAccepts> implements Serializable
{
    public static final FADAccepts$ MODULE$;
    
    static {
        new FADAccepts$();
    }
    
    public final String toString() {
        return "FADAccepts";
    }
    
    public FADAccepts apply(final List<StackRef> accepts) {
        return new FADAccepts(accepts);
    }
    
    public Option<List<StackRef>> unapply(final FADAccepts x$0) {
        return (Option<List<StackRef>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.accepts()));
    }
    
    private Object readResolve() {
        return FADAccepts$.MODULE$;
    }
    
    private FADAccepts$() {
        MODULE$ = this;
    }
}
