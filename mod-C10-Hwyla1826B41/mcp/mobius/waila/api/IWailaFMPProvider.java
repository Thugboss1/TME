// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import java.util.List;
import net.minecraft.item.ItemStack;

@Deprecated
public interface IWailaFMPProvider
{
    List<String> getWailaHead(final ItemStack p0, final List<String> p1, final IWailaFMPAccessor p2, final IWailaConfigHandler p3);
    
    List<String> getWailaBody(final ItemStack p0, final List<String> p1, final IWailaFMPAccessor p2, final IWailaConfigHandler p3);
    
    List<String> getWailaTail(final ItemStack p0, final List<String> p1, final IWailaFMPAccessor p2, final IWailaConfigHandler p3);
}
