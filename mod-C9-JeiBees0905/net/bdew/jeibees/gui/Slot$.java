// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.gui;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import scala.runtime.AbstractFunction3;

public final class Slot$ extends AbstractFunction3<Object, Object, Object, Slot> implements Serializable
{
    public static final Slot$ MODULE$;
    
    static {
        new Slot$();
    }
    
    public final String toString() {
        return "Slot";
    }
    
    public Slot apply(final int x, final int y, final boolean isInput) {
        return new Slot(x, y, isInput);
    }
    
    public Option<Tuple3<Object, Object, Object>> unapply(final Slot x$0) {
        return (Option<Tuple3<Object, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)BoxesRunTime.boxToInteger(x$0.x()), (Object)BoxesRunTime.boxToInteger(x$0.y()), (Object)BoxesRunTime.boxToBoolean(x$0.isInput()))));
    }
    
    private Object readResolve() {
        return Slot$.MODULE$;
    }
    
    private Slot$() {
        MODULE$ = this;
    }
}
