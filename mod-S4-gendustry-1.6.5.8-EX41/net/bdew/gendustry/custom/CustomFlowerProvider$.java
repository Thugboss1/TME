// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import scala.Some;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import net.bdew.gendustry.config.loader.FAPlantType;
import scala.runtime.AbstractFunction3;

public final class CustomFlowerProvider$ extends AbstractFunction3<String, String, FAPlantType, CustomFlowerProvider> implements Serializable
{
    public static final CustomFlowerProvider$ MODULE$;
    
    static {
        new CustomFlowerProvider$();
    }
    
    public final String toString() {
        return "CustomFlowerProvider";
    }
    
    public CustomFlowerProvider apply(final String flowerType, final String name, final FAPlantType plantTypeFilter) {
        return new CustomFlowerProvider(flowerType, name, plantTypeFilter);
    }
    
    public Option<Tuple3<String, String, FAPlantType>> unapply(final CustomFlowerProvider x$0) {
        return (Option<Tuple3<String, String, FAPlantType>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.flowerType(), (Object)x$0.name(), (Object)x$0.plantTypeFilter())));
    }
    
    private Object readResolve() {
        return CustomFlowerProvider$.MODULE$;
    }
    
    private CustomFlowerProvider$() {
        MODULE$ = this;
    }
}
