// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;

public final class SensorPair$ implements Serializable
{
    public static final SensorPair$ MODULE$;
    
    static {
        new SensorPair$();
    }
    
    @Override
    public final String toString() {
        return "SensorPair";
    }
    
    public <T, R> SensorPair<T, R> apply(final GenericSensorType<T, R> sensor, final GenericSensorParameter param) {
        return new SensorPair<T, R>(sensor, param);
    }
    
    public <T, R> Option<Tuple2<GenericSensorType<T, R>, GenericSensorParameter>> unapply(final SensorPair<T, R> x$0) {
        return (Option<Tuple2<GenericSensorType<T, R>, GenericSensorParameter>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.sensor(), (Object)x$0.param())));
    }
    
    private Object readResolve() {
        return SensorPair$.MODULE$;
    }
    
    private SensorPair$() {
        MODULE$ = this;
    }
}
