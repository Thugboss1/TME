// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.part;

import appeng.core.localization.WailaText;
import appeng.api.implementations.IPowerChannelState;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import appeng.api.parts.IPart;

public final class PowerStateWailaDataProvider extends BasePartWailaDataProvider
{
    @Override
    public List<String> getWailaBody(final IPart part, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (part instanceof IPowerChannelState) {
            final IPowerChannelState state = (IPowerChannelState)part;
            currentToolTip.add(this.getToolTip(state.isActive(), state.isPowered()));
        }
        return currentToolTip;
    }
    
    private String getToolTip(final boolean isActive, final boolean isPowered) {
        String result;
        if (isActive && isPowered) {
            result = WailaText.DeviceOnline.getLocal();
        }
        else if (isPowered) {
            result = WailaText.DeviceMissingChannel.getLocal();
        }
        else {
            result = WailaText.DeviceOffline.getLocal();
        }
        return result;
    }
}
