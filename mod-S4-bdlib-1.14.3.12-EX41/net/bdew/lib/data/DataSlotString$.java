// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Some;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction3;

public final class DataSlotString$ extends AbstractFunction3<String, DataSlotContainer, String, DataSlotString> implements Serializable
{
    public static final DataSlotString$ MODULE$;
    
    static {
        new DataSlotString$();
    }
    
    public final String toString() {
        return "DataSlotString";
    }
    
    public DataSlotString apply(final String name, final DataSlotContainer parent, final String default) {
        return new DataSlotString(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, String>> unapply(final DataSlotString x$0) {
        return (Option<Tuple3<String, DataSlotContainer, String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)x$0.default())));
    }
    
    public String $lessinit$greater$default$3() {
        return "";
    }
    
    public String apply$default$3() {
        return "";
    }
    
    private Object readResolve() {
        return DataSlotString$.MODULE$;
    }
    
    private DataSlotString$() {
        MODULE$ = this;
    }
}
