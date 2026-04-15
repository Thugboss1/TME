// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import java.util.LinkedHashMap;
import net.minecraft.item.ItemStack;

@Deprecated
public interface IWailaSummaryProvider
{
    LinkedHashMap<String, String> getSummary(final ItemStack p0, final LinkedHashMap<String, String> p1, final IWailaConfigHandler p2);
}
