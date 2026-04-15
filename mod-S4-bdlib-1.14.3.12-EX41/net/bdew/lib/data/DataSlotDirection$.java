// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Some;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Serializable;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.AbstractFunction3;

public final class DataSlotDirection$ extends AbstractFunction3<String, DataSlotContainer, EnumFacing, DataSlotDirection> implements Serializable
{
    public static final DataSlotDirection$ MODULE$;
    
    static {
        new DataSlotDirection$();
    }
    
    public final String toString() {
        return "DataSlotDirection";
    }
    
    public DataSlotDirection apply(final String name, final DataSlotContainer parent, final EnumFacing default) {
        return new DataSlotDirection(name, parent, default);
    }
    
    public Option<Tuple3<String, DataSlotContainer, EnumFacing>> unapply(final DataSlotDirection x$0) {
        return (Option<Tuple3<String, DataSlotContainer, EnumFacing>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.name(), (Object)x$0.parent(), (Object)x$0.default())));
    }
    
    public EnumFacing $lessinit$greater$default$3() {
        return EnumFacing.UP;
    }
    
    public EnumFacing apply$default$3() {
        return EnumFacing.UP;
    }
    
    private Object readResolve() {
        return DataSlotDirection$.MODULE$;
    }
    
    private DataSlotDirection$() {
        MODULE$ = this;
    }
}
