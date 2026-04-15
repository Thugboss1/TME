// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.tile;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import mcjty.theoneprobe.api.ElementAlignment;
import appeng.tile.misc.TileCharger;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.tile.AEBaseTile;

public class ChargerInfoProvider implements ITileProbInfoProvider
{
    @Override
    public void addProbeInfo(final AEBaseTile tile, final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (tile instanceof TileCharger) {
            final TileCharger charger = (TileCharger)tile;
            final IItemHandler chargerInventory = charger.getInternalInventory();
            final ItemStack chargingItem = chargerInventory.getStackInSlot(0);
            if (!chargingItem.func_190926_b()) {
                final String currentInventory = chargingItem.func_82833_r();
                final IProbeInfo centerAlignedHorizontalLayout = probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER));
                centerAlignedHorizontalLayout.item(chargingItem);
                centerAlignedHorizontalLayout.text(currentInventory);
            }
        }
    }
}
