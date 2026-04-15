// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import scala.Serializable;
import net.minecraft.item.ItemStack;
import scala.collection.immutable.List;
import forestry.api.apiculture.IAlleleBeeSpecies;
import scala.runtime.AbstractFunction4;

public final class HiveDrop$ extends AbstractFunction4<Object, IAlleleBeeSpecies, Object, List<ItemStack>, HiveDrop> implements Serializable
{
    public static final HiveDrop$ MODULE$;
    
    static {
        new HiveDrop$();
    }
    
    public final String toString() {
        return "HiveDrop";
    }
    
    public HiveDrop apply(final double chance, final IAlleleBeeSpecies species, final double ignobleShare, final List<ItemStack> additional) {
        return new HiveDrop(chance, species, ignobleShare, additional);
    }
    
    public Option<Tuple4<Object, IAlleleBeeSpecies, Object, List<ItemStack>>> unapply(final HiveDrop x$0) {
        return (Option<Tuple4<Object, IAlleleBeeSpecies, Object, List<ItemStack>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)BoxesRunTime.boxToDouble(x$0.chance()), (Object)x$0.species(), (Object)BoxesRunTime.boxToDouble(x$0.ignobleShare()), (Object)x$0.additional())));
    }
    
    private Object readResolve() {
        return HiveDrop$.MODULE$;
    }
    
    private HiveDrop$() {
        MODULE$ = this;
    }
}
