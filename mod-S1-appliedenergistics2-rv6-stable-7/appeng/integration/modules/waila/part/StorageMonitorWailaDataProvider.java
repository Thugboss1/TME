// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.part;

import appeng.api.storage.data.IAEStack;
import appeng.api.storage.data.IAEFluidStack;
import appeng.core.localization.WailaText;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.implementations.parts.IPartStorageMonitor;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import appeng.api.parts.IPart;

public final class StorageMonitorWailaDataProvider extends BasePartWailaDataProvider
{
    @Override
    public List<String> getWailaBody(final IPart part, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (part instanceof IPartStorageMonitor) {
            final IPartStorageMonitor monitor = (IPartStorageMonitor)part;
            final IAEStack<?> displayed = monitor.getDisplayed();
            final boolean isLocked = monitor.isLocked();
            if (displayed instanceof IAEItemStack) {
                final IAEItemStack ais = (IAEItemStack)displayed;
                currentToolTip.add(WailaText.Showing.getLocal() + ": " + ais.asItemStackRepresentation().func_82833_r());
            }
            else if (displayed instanceof IAEFluidStack) {
                final IAEFluidStack ais2 = (IAEFluidStack)displayed;
                currentToolTip.add(WailaText.Showing.getLocal() + ": " + ais2.getFluid().getLocalizedName(ais2.getFluidStack()));
            }
            currentToolTip.add(isLocked ? WailaText.Locked.getLocal() : WailaText.Unlocked.getLocal());
        }
        return currentToolTip;
    }
}
