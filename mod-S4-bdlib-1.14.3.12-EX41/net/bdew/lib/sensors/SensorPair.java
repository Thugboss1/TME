// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Tuple2;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015e\u0001B\u0001\u0003\u0001.\u0011!bU3og>\u0014\b+Y5s\u0015\t\u0019A!A\u0004tK:\u001cxN]:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001+\ra!\u0005L\n\u0005\u00015\u0019b\u0003\u0005\u0002\u000f#5\tqBC\u0001\u0011\u0003\u0015\u00198-\u00197b\u0013\t\u0011rB\u0001\u0004B]f\u0014VM\u001a\t\u0003\u001dQI!!F\b\u0003\u000fA\u0013x\u000eZ;diB\u0011abF\u0005\u00031=\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001B\u0007\u0001\u0003\u0016\u0004%\taG\u0001\u0007g\u0016t7o\u001c:\u0016\u0003q\u0001B!\b\u0010!W5\t!!\u0003\u0002 \u0005\t\tr)\u001a8fe&\u001c7+\u001a8t_J$\u0016\u0010]3\u0011\u0005\u0005\u0012C\u0002\u0001\u0003\u0007G\u0001A)\u0019\u0001\u0013\u0003\u0003Q\u000b\"!\n\u0015\u0011\u000591\u0013BA\u0014\u0010\u0005\u001dqu\u000e\u001e5j]\u001e\u0004\"AD\u0015\n\u0005)z!aA!osB\u0011\u0011\u0005\f\u0003\u0007[\u0001!)\u0019\u0001\u0013\u0003\u0003IC\u0001b\f\u0001\u0003\u0012\u0003\u0006I\u0001H\u0001\bg\u0016t7o\u001c:!\u0011!\t\u0004A!f\u0001\n\u0003\u0011\u0014!\u00029be\u0006lW#A\u001a\u0011\u0005u!\u0014BA\u001b\u0003\u0005Y9UM\\3sS\u000e\u001cVM\\:peB\u000b'/Y7fi\u0016\u0014\b\u0002C\u001c\u0001\u0005#\u0005\u000b\u0011B\u001a\u0002\rA\f'/Y7!\u0011\u0015I\u0004\u0001\"\u0001;\u0003\u0019a\u0014N\\5u}Q\u00191\bP\u001f\u0011\tu\u0001\u0001e\u000b\u0005\u00065a\u0002\r\u0001\b\u0005\u0006ca\u0002\ra\r\u0005\u0006\u007f\u0001!\t\u0001Q\u0001\nO\u0016$(+Z:vYR$\"aK!\t\u000b\ts\u0004\u0019\u0001\u0011\u0002\u0007=\u0014'\u000eC\u0004E\u0001\u0005\u0005I\u0011A#\u0002\t\r|\u0007/_\u000b\u0004\r&[EcA$M\u001dB!Q\u0004\u0001%K!\t\t\u0013\nB\u0003$\u0007\n\u0007A\u0005\u0005\u0002\"\u0017\u0012)Qf\u0011b\u0001I!9!d\u0011I\u0001\u0002\u0004i\u0005\u0003B\u000f\u001f\u0011*Cq!M\"\u0011\u0002\u0003\u00071\u0007C\u0004Q\u0001E\u0005I\u0011A)\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\u0019!+\u00180\u0016\u0003MS#\u0001\b+,\u0003U\u0003\"AV.\u000e\u0003]S!\u0001W-\u0002\u0013Ut7\r[3dW\u0016$'B\u0001.\u0010\u0003)\tgN\\8uCRLwN\\\u0005\u00039^\u0013\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\t\u0015\u0019sJ1\u0001%\t\u0015isJ1\u0001%\u0011\u001d\u0001\u0007!%A\u0005\u0002\u0005\fabY8qs\u0012\"WMZ1vYR$#'F\u0002cI\u0016,\u0012a\u0019\u0016\u0003gQ#QaI0C\u0002\u0011\"Q!L0C\u0002\u0011Bqa\u001a\u0001\u0002\u0002\u0013\u0005\u0003.A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002SB\u0011!n\\\u0007\u0002W*\u0011A.\\\u0001\u0005Y\u0006twMC\u0001o\u0003\u0011Q\u0017M^1\n\u0005A\\'AB*ue&tw\rC\u0004s\u0001\u0005\u0005I\u0011A:\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003Q\u0004\"AD;\n\u0005Y|!aA%oi\"9\u0001\u0010AA\u0001\n\u0003I\u0018A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003QiDqa_<\u0002\u0002\u0003\u0007A/A\u0002yIEBq! \u0001\u0002\u0002\u0013\u0005c0A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u0005y\b#BA\u0001\u0003\u000fASBAA\u0002\u0015\r\t)aD\u0001\u000bG>dG.Z2uS>t\u0017\u0002BA\u0005\u0003\u0007\u0011\u0001\"\u0013;fe\u0006$xN\u001d\u0005\n\u0003\u001b\u0001\u0011\u0011!C\u0001\u0003\u001f\t\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0005\u0003#\t9\u0002E\u0002\u000f\u0003'I1!!\u0006\u0010\u0005\u001d\u0011un\u001c7fC:D\u0001b_A\u0006\u0003\u0003\u0005\r\u0001\u000b\u0005\n\u00037\u0001\u0011\u0011!C!\u0003;\t\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002i\"I\u0011\u0011\u0005\u0001\u0002\u0002\u0013\u0005\u00131E\u0001\ti>\u001cFO]5oOR\t\u0011\u000eC\u0005\u0002(\u0001\t\t\u0011\"\u0011\u0002*\u00051Q-];bYN$B!!\u0005\u0002,!A10!\n\u0002\u0002\u0003\u0007\u0001fB\u0005\u00020\t\t\t\u0011#\u0001\u00022\u0005Q1+\u001a8t_J\u0004\u0016-\u001b:\u0011\u0007u\t\u0019D\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA\u001b'\u0011\t\u0019$\u0004\f\t\u000fe\n\u0019\u0004\"\u0001\u0002:Q\u0011\u0011\u0011\u0007\u0005\u000b\u0003C\t\u0019$!A\u0005F\u0005\r\u0002BCA \u0003g\t\t\u0011\"!\u0002B\u0005)\u0011\r\u001d9msV1\u00111IA%\u0003\u001b\"b!!\u0012\u0002P\u0005M\u0003CB\u000f\u0001\u0003\u000f\nY\u0005E\u0002\"\u0003\u0013\"aaIA\u001f\u0005\u0004!\u0003cA\u0011\u0002N\u00111Q&!\u0010C\u0002\u0011BqAGA\u001f\u0001\u0004\t\t\u0006\u0005\u0004\u001e=\u0005\u001d\u00131\n\u0005\u0007c\u0005u\u0002\u0019A\u001a\t\u0015\u0005]\u00131GA\u0001\n\u0003\u000bI&A\u0004v]\u0006\u0004\b\u000f\\=\u0016\r\u0005m\u0013QNA9)\u0011\ti&a\u001d\u0011\u000b9\ty&a\u0019\n\u0007\u0005\u0005tB\u0001\u0004PaRLwN\u001c\t\u0007\u001d\u0005\u0015\u0014\u0011N\u001a\n\u0007\u0005\u001dtB\u0001\u0004UkBdWM\r\t\u0007;y\tY'a\u001c\u0011\u0007\u0005\ni\u0007\u0002\u0004$\u0003+\u0012\r\u0001\n\t\u0004C\u0005EDAB\u0017\u0002V\t\u0007A\u0005\u0003\u0006\u0002v\u0005U\u0013\u0011!a\u0001\u0003o\n1\u0001\u001f\u00131!\u0019i\u0002!a\u001b\u0002p!Q\u00111PA\u001a\u0003\u0003%I!! \u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003\u007f\u00022A[AA\u0013\r\t\u0019i\u001b\u0002\u0007\u001f\nTWm\u0019;")
public class SensorPair<T, R> implements Product, Serializable
{
    private final GenericSensorType<T, R> sensor;
    private final GenericSensorParameter param;
    
    public static <T, R> Option<Tuple2<GenericSensorType<T, R>, GenericSensorParameter>> unapply(final SensorPair<T, R> x$0) {
        return SensorPair$.MODULE$.unapply(x$0);
    }
    
    public static <T, R> SensorPair<T, R> apply(final GenericSensorType<T, R> sensor, final GenericSensorParameter param) {
        return SensorPair$.MODULE$.apply(sensor, param);
    }
    
    public GenericSensorType<T, R> sensor() {
        return this.sensor;
    }
    
    public GenericSensorParameter param() {
        return this.param;
    }
    
    public R getResult(final T obj) {
        return this.sensor().getResult(this.param(), obj);
    }
    
    public <T, R> SensorPair<T, R> copy(final GenericSensorType<T, R> sensor, final GenericSensorParameter param) {
        return new SensorPair<T, R>(sensor, param);
    }
    
    public <T, R> GenericSensorType<T, R> copy$default$1() {
        return this.sensor();
    }
    
    public <T, R> GenericSensorParameter copy$default$2() {
        return this.param();
    }
    
    public String productPrefix() {
        return "SensorPair";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.param();
            case 0 -> this.sensor();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof SensorPair;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof SensorPair) {
                final SensorPair sensorPair = (SensorPair)x$1;
                final GenericSensorType<T, R> sensor = this.sensor();
                final GenericSensorType sensor2 = sensorPair.sensor();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (sensor == null) {
                            if (sensor2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!sensor.equals(sensor2)) {
                            break Label_0108;
                        }
                        final GenericSensorParameter param = this.param();
                        final GenericSensorParameter param2 = sensorPair.param();
                        if (param == null) {
                            if (param2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!param.equals(param2)) {
                            break Label_0108;
                        }
                        if (sensorPair.canEqual(this)) {
                            b = true;
                            break Label_0109;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public SensorPair(final GenericSensorType<T, R> sensor, final GenericSensorParameter param) {
        this.sensor = sensor;
        this.param = param;
        Product$class.$init$((Product)this);
    }
}
