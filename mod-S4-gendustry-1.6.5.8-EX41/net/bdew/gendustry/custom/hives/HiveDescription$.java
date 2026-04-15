// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple10;
import scala.Option;
import scala.Serializable;
import forestry.api.apiculture.IHiveDrop;
import scala.collection.immutable.List;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.biome.Biome;
import scala.collection.immutable.Set;
import scala.runtime.AbstractFunction10;

public final class HiveDescription$ extends AbstractFunction10<String, Object, Object, Object, Set<Biome>, Set<EnumTemperature>, Set<EnumHumidity>, List<HiveSpawnCondition>, List<IHiveDrop>, Object, HiveDescription> implements Serializable
{
    public static final HiveDescription$ MODULE$;
    
    static {
        new HiveDescription$();
    }
    
    public final String toString() {
        return "HiveDescription";
    }
    
    public HiveDescription apply(final String id, final float chance, final int yMin, final int yMax, final Set<Biome> validBiome, final Set<EnumTemperature> validTemperature, final Set<EnumHumidity> validHumidity, final List<HiveSpawnCondition> conditions, final List<IHiveDrop> drops, final boolean spawnDebug) {
        return new HiveDescription(id, chance, yMin, yMax, validBiome, validTemperature, validHumidity, conditions, drops, spawnDebug);
    }
    
    public Option<Tuple10<String, Object, Object, Object, Set<Biome>, Set<EnumTemperature>, Set<EnumHumidity>, List<HiveSpawnCondition>, List<IHiveDrop>, Object>> unapply(final HiveDescription x$0) {
        return (Option<Tuple10<String, Object, Object, Object, Set<Biome>, Set<EnumTemperature>, Set<EnumHumidity>, List<HiveSpawnCondition>, List<IHiveDrop>, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple10((Object)x$0.id(), (Object)BoxesRunTime.boxToFloat(x$0.chance()), (Object)BoxesRunTime.boxToInteger(x$0.yMin()), (Object)BoxesRunTime.boxToInteger(x$0.yMax()), (Object)x$0.validBiome(), (Object)x$0.validTemperature(), (Object)x$0.validHumidity(), (Object)x$0.conditions(), (Object)x$0.drops(), (Object)BoxesRunTime.boxToBoolean(x$0.spawnDebug()))));
    }
    
    private Object readResolve() {
        return HiveDescription$.MODULE$;
    }
    
    private HiveDescription$() {
        MODULE$ = this;
    }
}
