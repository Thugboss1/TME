// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.tile;

import net.minecraft.tileentity.TileEntity;
import appeng.core.localization.WailaText;
import appeng.api.implementations.IPowerChannelState;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import appeng.integration.modules.waila.BaseWailaDataProvider;

public final class PowerStateWailaDataProvider extends BaseWailaDataProvider
{
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        if (te instanceof IPowerChannelState) {
            final IPowerChannelState state = (IPowerChannelState)te;
            final boolean isActive = state.isActive();
            final boolean isPowered = state.isPowered();
            if (isActive && isPowered) {
                currentToolTip.add(WailaText.DeviceOnline.getLocal());
            }
            else if (isPowered) {
                currentToolTip.add(WailaText.DeviceMissingChannel.getLocal());
            }
            else {
                currentToolTip.add(WailaText.DeviceOffline.getLocal());
            }
        }
        return currentToolTip;
    }
}
