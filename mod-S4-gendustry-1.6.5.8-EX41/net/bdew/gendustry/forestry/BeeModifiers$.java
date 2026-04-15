// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.forestry;

import scala.Some;
import scala.None$;
import scala.Option;
import forestry.api.apiculture.IBeeModifier;
import scala.collection.Traversable;
import scala.collection.JavaConversions$;
import forestry.api.apiculture.IBeeHousing;
import scala.Serializable;

public final class BeeModifiers$ implements Serializable
{
    public static final BeeModifiers$ MODULE$;
    
    static {
        new BeeModifiers$();
    }
    
    public BeeModifiers from(final IBeeHousing beeHousing) {
        return new BeeModifiers((Traversable<IBeeModifier>)JavaConversions$.MODULE$.iterableAsScalaIterable(beeHousing.getBeeModifiers()));
    }
    
    public BeeModifiers apply(final Traversable<IBeeModifier> modifiers) {
        return new BeeModifiers(modifiers);
    }
    
    public Option<Traversable<IBeeModifier>> unapply(final BeeModifiers x$0) {
        return (Option<Traversable<IBeeModifier>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.modifiers()));
    }
    
    private Object readResolve() {
        return BeeModifiers$.MODULE$;
    }
    
    private BeeModifiers$() {
        MODULE$ = this;
    }
}
