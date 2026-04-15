// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import scala.Function1;
import scala.reflect.ScalaSignature;
import scala.runtime.BoxedUnit;
import scala.Function0;

@ScalaSignature(bytes = "\u0006\u0001y1A!\u0001\u0002\u0001\u0013\t1QI^3oiBR!a\u0001\u0003\u0002\u00071L'M\u0003\u0002\u0006\r\u0005!!\rZ3x\u0015\u00059\u0011a\u00018fi\u000e\u00011C\u0001\u0001\u000b!\rYABD\u0007\u0002\u0005%\u0011QB\u0001\u0002\n\u000bZ,g\u000e\u001e\"bg\u0016\u00042a\u0004\n\u0015\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"!\u0003$v]\u000e$\u0018n\u001c81!\tyQ#\u0003\u0002\u0017!\t!QK\\5u\u0011\u0015A\u0002\u0001\"\u0001\u001a\u0003\u0019a\u0014N\\5u}Q\t!\u0004\u0005\u0002\f\u0001!)A\u0004\u0001C\u0001;\u00059AO]5hO\u0016\u0014H#\u0001\u000b")
public class Event0 extends EventBase<Function0<BoxedUnit>>
{
    public void trigger() {
        this.listeners().foreach((Function1)new Event0$$anonfun$trigger.Event0$$anonfun$trigger$1(this));
    }
}
