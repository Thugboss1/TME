// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.tile;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.Minecraft;
import appeng.core.localization.WailaText;
import appeng.tile.misc.TileCharger;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import appeng.integration.modules.waila.BaseWailaDataProvider;

public final class ChargerWailaDataProvider extends BaseWailaDataProvider
{
    @Override
    public List<String> getWailaBody(@Nonnull final ItemStack itemStack, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        if (te instanceof TileCharger) {
            final TileCharger charger = (TileCharger)te;
            final IItemHandler chargerInventory = charger.getInternalInventory();
            final ItemStack chargingItem = chargerInventory.getStackInSlot(0);
            if (!chargingItem.func_190926_b()) {
                final String currentInventory = chargingItem.func_82833_r();
                final EntityPlayer player = accessor.getPlayer();
                currentToolTip.add(WailaText.Contains + ": " + currentInventory);
                final ITooltipFlag.TooltipFlags tooltipFlag = Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL;
                chargingItem.func_77973_b().func_77624_a(chargingItem, player.field_70170_p, (List)currentToolTip, (ITooltipFlag)tooltipFlag);
            }
        }
        return currentToolTip;
    }
}
