// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import scala.collection.Seq$;
import scala.collection.Seq;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001}2A!\u0001\u0002\u0001\u0013\tIQI^3oi\n\u000b7/\u001a\u0006\u0003\u0007\u0011\t1\u0001\\5c\u0015\t)a!\u0001\u0003cI\u0016<(\"A\u0004\u0002\u00079,Go\u0001\u0001\u0016\u0005)A2C\u0001\u0001\f!\taq\"D\u0001\u000e\u0015\u0005q\u0011!B:dC2\f\u0017B\u0001\t\u000e\u0005\u0019\te.\u001f*fM\")!\u0003\u0001C\u0001'\u00051A(\u001b8jiz\"\u0012\u0001\u0006\t\u0004+\u00011R\"\u0001\u0002\u0011\u0005]AB\u0002\u0001\u0003\u00063\u0001\u0011\rA\u0007\u0002\u0002)F\u00111D\b\t\u0003\u0019qI!!H\u0007\u0003\u000f9{G\u000f[5oOB\u0011AbH\u0005\u0003A5\u00111!\u00118z\u0011\u001d\u0011\u0003\u00011A\u0005\u0002\r\n\u0011\u0002\\5ti\u0016tWM]:\u0016\u0003\u0011\u00022!\n\u0015\u0017\u001b\u00051#BA\u0014\u000e\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003S\u0019\u00121aU3r\u0011\u001dY\u0003\u00011A\u0005\u00021\nQ\u0002\\5ti\u0016tWM]:`I\u0015\fHCA\u00171!\taa&\u0003\u00020\u001b\t!QK\\5u\u0011\u001d\t$&!AA\u0002\u0011\n1\u0001\u001f\u00132\u0011\u0019\u0019\u0004\u0001)Q\u0005I\u0005QA.[:uK:,'o\u001d\u0011\t\u000bU\u0002A\u0011\u0001\u001c\u0002\r1L7\u000f^3o)\tis\u0007C\u00039i\u0001\u0007a#A\u0001y\u0011\u0015Q\u0004\u0001\"\u0001<\u00031A\u0017m\u001d'jgR,g.\u001a:t+\u0005a\u0004C\u0001\u0007>\u0013\tqTBA\u0004C_>dW-\u00198")
public class EventBase<T>
{
    private Seq<T> listeners;
    
    public Seq<T> listeners() {
        return this.listeners;
    }
    
    public void listeners_$eq(final Seq<T> x$1) {
        this.listeners = x$1;
    }
    
    public void listen(final T x) {
        this.listeners_$eq((Seq<T>)this.listeners().$colon$plus((Object)x, Seq$.MODULE$.canBuildFrom()));
    }
    
    public boolean hasListeners() {
        return this.listeners().nonEmpty();
    }
    
    public EventBase() {
        this.listeners = (Seq<T>)Seq$.MODULE$.empty();
    }
}
