// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.waila;

import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockGarlicBeacon;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.tileentity.TileGarlicBeacon;
import net.minecraft.client.util.ITooltipFlag;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class GarlicBeaconProvider implements IWailaDataProvider
{
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        itemStack.func_77973_b().func_77624_a(itemStack, accessor.getWorld(), (List)currenttip, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
        final TileEntity t = accessor.getTileEntity();
        if (t != null && t instanceof TileGarlicBeacon) {
            final int fueled = ((TileGarlicBeacon)t).getFuelTime();
            if (fueled > 0) {
                currenttip.add(UtilLib.translateFormatted("Fueled for %s min.", new Object[] { fueled / 20 / 20 }));
            }
        }
        return currenttip;
    }
    
    @Nonnull
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        return new ItemStack(WailaModCompat.garlicBeacon, 1, ((BlockGarlicBeacon.Type)accessor.getBlockState().func_177229_b((IProperty)BlockGarlicBeacon.TYPE)).getId());
    }
}
