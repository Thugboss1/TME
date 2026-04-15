// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.event;

import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class AddToNetworkEvent extends Event
{
    public final String ownerNetwork;
    public int addedAmount;
    public int maximum;
    
    public AddToNetworkEvent(final String ownerNetwork, final int addedAmount, final int maximum) {
        this.ownerNetwork = ownerNetwork;
        this.addedAmount = addedAmount;
        this.maximum = maximum;
    }
}
