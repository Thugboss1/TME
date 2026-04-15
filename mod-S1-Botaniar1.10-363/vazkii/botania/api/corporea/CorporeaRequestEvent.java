// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.corporea;

import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class CorporeaRequestEvent extends Event
{
    public final Object request;
    public final int count;
    public final ICorporeaSpark spark;
    public final boolean checkNBT;
    public final boolean realRequest;
    
    public CorporeaRequestEvent(final Object request, final int count, final ICorporeaSpark spark, final boolean nbt, final boolean real) {
        this.request = request;
        this.count = count;
        this.spark = spark;
        this.checkNBT = nbt;
        this.realRequest = real;
    }
}
