// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import scala.Some;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import net.bdew.lib.sensors.multiblock.TileRedstoneSensorModule;
import scala.Serializable;

public final class DataSlotSensor$ implements Serializable
{
    public static final DataSlotSensor$ MODULE$;
    
    static {
        new DataSlotSensor$();
    }
    
    @Override
    public final String toString() {
        return "DataSlotSensor";
    }
    
    public <T, R> DataSlotSensor<T, R> apply(final SensorSystem<T, R> registry, final String name, final TileRedstoneSensorModule parent, final GenericSensorType<T, R> sensorType) {
        return new DataSlotSensor<T, R>(registry, name, parent, sensorType);
    }
    
    public <T, R> Option<Tuple4<SensorSystem<T, R>, String, TileRedstoneSensorModule, GenericSensorType<T, R>>> unapply(final DataSlotSensor<T, R> x$0) {
        return (Option<Tuple4<SensorSystem<T, R>, String, TileRedstoneSensorModule, GenericSensorType<T, R>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)x$0.registry(), (Object)x$0.name(), (Object)x$0.parent(), (Object)x$0.sensorType())));
    }
    
    private Object readResolve() {
        return DataSlotSensor$.MODULE$;
    }
    
    private DataSlotSensor$() {
        MODULE$ = this;
    }
}
