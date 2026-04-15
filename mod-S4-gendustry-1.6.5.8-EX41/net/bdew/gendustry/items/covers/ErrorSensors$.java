// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import scala.Predef;
import scala.Tuple2;
import scala.collection.TraversableOnce;
import scala.Function1;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import scala.Predef$;
import scala.collection.immutable.List$;
import forestry.api.core.ForestryAPI;
import scala.collection.immutable.Map;
import scala.collection.immutable.List;
import forestry.api.core.IErrorStateRegistry;

public final class ErrorSensors$
{
    public static final ErrorSensors$ MODULE$;
    private final IErrorStateRegistry errorStateRegistry;
    private final List<ErrorSensor> sensors;
    private final Map<String, ErrorSensor> idMap;
    
    static {
        new ErrorSensors$();
    }
    
    public IErrorStateRegistry errorStateRegistry() {
        return this.errorStateRegistry;
    }
    
    public List<ErrorSensor> sensors() {
        return this.sensors;
    }
    
    public Map<String, ErrorSensor> idMap() {
        return this.idMap;
    }
    
    private ErrorSensors$() {
        MODULE$ = this;
        this.errorStateRegistry = ForestryAPI.errorStateRegistry;
        this.sensors = (List<ErrorSensor>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new ErrorSensor[] { ErrorSensorAnyError$.MODULE$, ErrorSensorNoError$.MODULE$ })).$plus$plus((GenTraversableOnce)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { "forestry:too_hot", "forestry:too_cold", "forestry:too_arid", "forestry:too_humid", "forestry:is_raining", "forestry:not_gloomy", "forestry:not_lucid", "forestry:not_day", "forestry:not_night", "forestry:no_flower", "forestry:no_queen", "forestry:no_drone", "forestry:no_sky", "forestry:no_space", "forestry:no_power" })).map((Function1)new Serializable() {
            public final ErrorSensorForestry apply(final String name) {
                return new ErrorSensorForestry(ErrorSensors$.MODULE$.errorStateRegistry().getErrorState(name));
            }
        }, List$.MODULE$.canBuildFrom()), List$.MODULE$.canBuildFrom());
        this.idMap = (Map<String, ErrorSensor>)((TraversableOnce)this.sensors().map((Function1)new Serializable() {
            public final Tuple2<String, ErrorSensor> apply(final ErrorSensor x) {
                return (Tuple2<String, ErrorSensor>)Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)x.id()), (Object)x);
            }
        }, List$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
    }
}
