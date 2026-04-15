// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.tile;

import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEItemStack;
import mcjty.theoneprobe.api.ElementAlignment;
import appeng.integration.modules.theoneprobe.TheOneProbeText;
import appeng.tile.crafting.TileCraftingMonitorTile;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.tile.AEBaseTile;

public class CraftingMonitorInfoProvider implements ITileProbInfoProvider
{
    @Override
    public void addProbeInfo(final AEBaseTile tile, final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (tile instanceof TileCraftingMonitorTile) {
            final TileCraftingMonitorTile monitor = (TileCraftingMonitorTile)tile;
            final IAEItemStack displayStack = monitor.getJobProgress();
            if (displayStack != null) {
                final ItemStack itemStack = displayStack.asItemStackRepresentation();
                final String itemName = itemStack.func_82833_r();
                final String formattedCrafting = String.format(TheOneProbeText.CRAFTING.getLocal(), itemName);
                final IProbeInfo centerAlignedHorizontalLayout = probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER));
                centerAlignedHorizontalLayout.item(itemStack);
                centerAlignedHorizontalLayout.text(formattedCrafting);
            }
        }
    }
}
