// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.tile;

import appeng.api.storage.data.IAEItemStack;
import net.minecraft.tileentity.TileEntity;
import appeng.core.localization.WailaText;
import appeng.tile.crafting.TileCraftingMonitorTile;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import appeng.integration.modules.waila.BaseWailaDataProvider;

public final class CraftingMonitorWailaDataProvider extends BaseWailaDataProvider
{
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        if (te instanceof TileCraftingMonitorTile) {
            final TileCraftingMonitorTile monitor = (TileCraftingMonitorTile)te;
            final IAEItemStack displayStack = monitor.getJobProgress();
            if (displayStack != null) {
                final String currentCrafting = displayStack.asItemStackRepresentation().func_82833_r();
                currentToolTip.add(WailaText.Crafting.getLocal() + ": " + currentCrafting);
            }
        }
        return currentToolTip;
    }
}
