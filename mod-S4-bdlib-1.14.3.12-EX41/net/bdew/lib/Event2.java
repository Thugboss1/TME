// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import scala.Function1;
import scala.reflect.ScalaSignature;
import scala.runtime.BoxedUnit;
import scala.Function2;

@ScalaSignature(bytes = "\u0006\u0001E2A!\u0001\u0002\u0001\u0013\t1QI^3oiJR!a\u0001\u0003\u0002\u00071L'M\u0003\u0002\u0006\r\u0005!!\rZ3x\u0015\u00059\u0011a\u00018fi\u000e\u0001Qc\u0001\u0006\u0018CM\u0011\u0001a\u0003\t\u0004\u00195yQ\"\u0001\u0002\n\u00059\u0011!!C#wK:$()Y:f!\u0015\u00012#\u0006\u0011$\u001b\u0005\t\"\"\u0001\n\u0002\u000bM\u001c\u0017\r\\1\n\u0005Q\t\"!\u0003$v]\u000e$\u0018n\u001c83!\t1r\u0003\u0004\u0001\u0005\u000ba\u0001!\u0019A\r\u0003\u0003Q\u000b\"AG\u000f\u0011\u0005AY\u0012B\u0001\u000f\u0012\u0005\u001dqu\u000e\u001e5j]\u001e\u0004\"\u0001\u0005\u0010\n\u0005}\t\"aA!osB\u0011a#\t\u0003\u0006E\u0001\u0011\r!\u0007\u0002\u0002%B\u0011\u0001\u0003J\u0005\u0003KE\u0011A!\u00168ji\")q\u0005\u0001C\u0001Q\u00051A(\u001b8jiz\"\u0012!\u000b\t\u0005\u0019\u0001)\u0002\u0005C\u0003,\u0001\u0011\u0005A&A\u0004ue&<w-\u001a:\u0015\u0007\rjs\u0006C\u0003/U\u0001\u0007Q#\u0001\u0002qc!)\u0001G\u000ba\u0001A\u0005\u0011\u0001O\r")
public class Event2<T, R> extends EventBase<Function2<T, R, BoxedUnit>>
{
    public void trigger(final T p1, final R p2) {
        this.listeners().foreach((Function1)new Event2$$anonfun$trigger.Event2$$anonfun$trigger$3(this, (Object)p1, (Object)p2));
    }
}
