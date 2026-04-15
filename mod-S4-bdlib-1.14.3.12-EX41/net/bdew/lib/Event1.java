// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import scala.reflect.ScalaSignature;
import scala.runtime.BoxedUnit;
import scala.Function1;

@ScalaSignature(bytes = "\u0006\u000112A!\u0001\u0002\u0001\u0013\t1QI^3oiFR!a\u0001\u0003\u0002\u00071L'M\u0003\u0002\u0006\r\u0005!!\rZ3x\u0015\u00059\u0011a\u00018fi\u000e\u0001QC\u0001\u0006\u0018'\t\u00011\u0002E\u0002\r\u001b=i\u0011AA\u0005\u0003\u001d\t\u0011\u0011\"\u0012<f]R\u0014\u0015m]3\u0011\tA\u0019R\u0003I\u0007\u0002#)\t!#A\u0003tG\u0006d\u0017-\u0003\u0002\u0015#\tIa)\u001e8di&|g.\r\t\u0003-]a\u0001\u0001B\u0003\u0019\u0001\t\u0007\u0011DA\u0001U#\tQR\u0004\u0005\u0002\u00117%\u0011A$\u0005\u0002\b\u001d>$\b.\u001b8h!\t\u0001b$\u0003\u0002 #\t\u0019\u0011I\\=\u0011\u0005A\t\u0013B\u0001\u0012\u0012\u0005\u0011)f.\u001b;\t\u000b\u0011\u0002A\u0011A\u0013\u0002\rqJg.\u001b;?)\u00051\u0003c\u0001\u0007\u0001+!)\u0001\u0006\u0001C\u0001S\u00059AO]5hO\u0016\u0014HC\u0001\u0011+\u0011\u0015Ys\u00051\u0001\u0016\u0003\t\u0001\u0018\u0007")
public class Event1<T> extends EventBase<Function1<T, BoxedUnit>>
{
    public void trigger(final T p1) {
        this.listeners().foreach((Function1)new Event1$$anonfun$trigger.Event1$$anonfun$trigger$2(this, (Object)p1));
    }
}
