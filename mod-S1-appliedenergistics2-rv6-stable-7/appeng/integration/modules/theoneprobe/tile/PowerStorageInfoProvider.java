// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.tile;

import appeng.integration.modules.theoneprobe.TheOneProbeText;
import appeng.util.Platform;
import appeng.api.networking.energy.IAEPowerStorage;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.tile.AEBaseTile;

public class PowerStorageInfoProvider implements ITileProbInfoProvider
{
    @Override
    public void addProbeInfo(final AEBaseTile tile, final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (tile instanceof IAEPowerStorage) {
            final IAEPowerStorage storage = (IAEPowerStorage)tile;
            final double maxPower = storage.getAEMaxPower();
            if (maxPower > 0.0) {
                final long internalCurrentPower = (long)(storage.getAECurrentPower() * 100.0);
                if (internalCurrentPower >= 0L) {
                    final long internalMaxPower = (long)(100.0 * maxPower);
                    final String formatCurrentPower = Platform.formatPowerLong(internalCurrentPower, false);
                    final String formatMaxPower = Platform.formatPowerLong(internalMaxPower, false);
                    final String formattedString = String.format(TheOneProbeText.STORED_ENERGY.getLocal(), formatCurrentPower, formatMaxPower);
                    probeInfo.text(formattedString);
                }
            }
        }
    }
}
