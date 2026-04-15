// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.reflect.ClassTag$;
import scala.Array$;
import scala.MatchError;
import scala.Predef$;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import scala.collection.TraversableOnce;
import scala.collection.Map;
import scala.Function1;
import scala.collection.JavaConverters$;
import scala.runtime.BoxesRunTime;
import scala.concurrent.Future;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001U2Q!\u0001\u0002\u0002\u0002-\u0011QcU5na2,'+Z:vYR\u001cuN\u001c<feR,'O\u0003\u0002\u0004\t\u0005I1m\\7qkR,'o\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001a!\u0003\u0005\u0002\u000e!5\taBC\u0001\u0010\u0003\u0015\u00198-\u00197b\u0013\t\tbB\u0001\u0004B]f\u0014VM\u001a\t\u0003'Qi\u0011AA\u0005\u0003+\t\u0011qBU3tk2$8i\u001c8wKJ$XM\u001d\u0005\u0006/\u0001!\t\u0001G\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003e\u0001\"a\u0005\u0001\t\u000bm\u0001a\u0011\u0001\u000f\u0002\u0019!\fg\u000e\u001a7f\rV$XO]3\u0015\u00051i\u0002\"\u0002\u0010\u001b\u0001\u0004y\u0012A\u00024viV\u0014X\rE\u0002!G\u0015j\u0011!\t\u0006\u0003E9\t!bY8oGV\u0014(/\u001a8u\u0013\t!\u0013E\u0001\u0004GkR,(/\u001a\t\u0003'\u0019J!a\n\u0002\u0003\rI+7/\u001e7u\u0011\u0015I\u0003\u0001\"\u0011+\u0003\u0019)gnY8eKR\u0011Ab\u000b\u0005\u0006Y!\u0002\r!J\u0001\u0002e\")a\u0006\u0001C!_\u0005!qO]1q)\t\u00014\u0007E\u0002\u000ec1I!A\r\b\u0003\u000b\u0005\u0013(/Y=\t\u000bQj\u0003\u0019A\u0013\u0002\u0003Y\u0004")
public abstract class SimpleResultConverter implements ResultConverter
{
    public abstract Object handleFuture(final Future<Result> p0);
    
    @Override
    public Object encode(final Result r) {
        Object o;
        if (r instanceof Result.ResInt) {
            final int v = ((Result.ResInt)r).v();
            o = BoxesRunTime.boxToInteger(v);
        }
        else if (r instanceof Result.ResFloat) {
            final float v2 = ((Result.ResFloat)r).v();
            o = BoxesRunTime.boxToFloat(v2);
        }
        else if (r instanceof Result.ResDouble) {
            final double v3 = ((Result.ResDouble)r).v();
            o = BoxesRunTime.boxToDouble(v3);
        }
        else if (r instanceof Result.ResBoolean) {
            final boolean v4 = ((Result.ResBoolean)r).v();
            o = BoxesRunTime.boxToBoolean(v4);
        }
        else if (r instanceof Result.ResString) {
            final String v5 = (String)(o = ((Result.ResString)r).v());
        }
        else if (r instanceof Result.ResMap) {
            final scala.collection.immutable.Map v6 = ((Result.ResMap)r).v();
            o = JavaConverters$.MODULE$.mapAsJavaMapConverter((Map)v6.mapValues((Function1)new SimpleResultConverter$$anonfun$encode.SimpleResultConverter$$anonfun$encode$1(this))).asJava();
        }
        else if (r instanceof Result.ResList) {
            final List v7 = ((Result.ResList)r).v();
            o = JavaConverters$.MODULE$.mapAsJavaMapConverter((Map)((TraversableOnce)((List)v7.zipWithIndex(List$.MODULE$.canBuildFrom())).map((Function1)new SimpleResultConverter$$anonfun$encode.SimpleResultConverter$$anonfun$encode$2(this), List$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms())).asJava();
        }
        else if (r instanceof Result.ResFuture) {
            final Future v8 = ((Result.ResFuture)r).f();
            o = this.handleFuture((Future<Result>)v8);
        }
        else if (Result.Result$Null$.MODULE$.equals(r)) {
            o = null;
        }
        else {
            if (!(r instanceof Result.ResArray)) {
                throw new MatchError((Object)r);
            }
            o = this.wrap(r);
        }
        return o;
    }
    
    @Override
    public Object[] wrap(final Result v) {
        Object[] array;
        if (v instanceof Result.ResArray) {
            final Result[] a = ((Result.ResArray)v).v();
            array = (Object[])Predef$.MODULE$.refArrayOps((Object[])a).map((Function1)new SimpleResultConverter$$anonfun$wrap.SimpleResultConverter$$anonfun$wrap$1(this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.AnyRef()));
        }
        else if (Result.Result$Null$.MODULE$.equals(v)) {
            array = new Object[] { null };
        }
        else {
            array = new Object[] { this.encode(v) };
        }
        return array;
    }
}
