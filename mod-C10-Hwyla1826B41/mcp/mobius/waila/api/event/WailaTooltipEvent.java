// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api.event;

import mcp.mobius.waila.api.IWailaCommonAccessor;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.Event;

public class WailaTooltipEvent extends Event
{
    private final List<String> currentTip;
    private final IWailaCommonAccessor accessor;
    
    public WailaTooltipEvent(final List<String> currentTip, final IWailaCommonAccessor accessor) {
        this.currentTip = currentTip;
        this.accessor = accessor;
    }
    
    public List<String> getCurrentTip() {
        return this.currentTip;
    }
    
    public IWailaCommonAccessor getAccessor() {
        return this.accessor;
    }
}
