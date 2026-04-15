// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.blocks;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple5;
import scala.Option;
import scala.Serializable;
import net.bdew.gendustry.custom.hives.HiveDescription;
import net.minecraft.util.ResourceLocation;
import scala.runtime.AbstractFunction5;

public final class BeeHive$ extends AbstractFunction5<String, ResourceLocation, Object, Object, HiveDescription, BeeHive> implements Serializable
{
    public static final BeeHive$ MODULE$;
    
    static {
        new BeeHive$();
    }
    
    public final String toString() {
        return "BeeHive";
    }
    
    public BeeHive apply(final String hiveId, final ResourceLocation modelLocation, final int color, final int lightLevel, final HiveDescription hive) {
        return new BeeHive(hiveId, modelLocation, color, lightLevel, hive);
    }
    
    public Option<Tuple5<String, ResourceLocation, Object, Object, HiveDescription>> unapply(final BeeHive x$0) {
        return (Option<Tuple5<String, ResourceLocation, Object, Object, HiveDescription>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple5((Object)x$0.hiveId(), (Object)x$0.modelLocation(), (Object)BoxesRunTime.boxToInteger(x$0.color()), (Object)BoxesRunTime.boxToInteger(x$0.lightLevel()), (Object)x$0.hive())));
    }
    
    private Object readResolve() {
        return BeeHive$.MODULE$;
    }
    
    private BeeHive$() {
        MODULE$ = this;
    }
}
