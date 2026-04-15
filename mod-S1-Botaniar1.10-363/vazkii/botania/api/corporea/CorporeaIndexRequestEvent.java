// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.corporea;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class CorporeaIndexRequestEvent extends Event
{
    public final EntityPlayerMP requester;
    public String request;
    public int requestCount;
    public ICorporeaSpark indexSpark;
    
    public CorporeaIndexRequestEvent(final EntityPlayerMP requester, final String request, final int requestCount, final ICorporeaSpark indexSpark) {
        this.requester = requester;
        this.request = request;
        this.requestCount = requestCount;
        this.indexSpark = indexSpark;
    }
}
