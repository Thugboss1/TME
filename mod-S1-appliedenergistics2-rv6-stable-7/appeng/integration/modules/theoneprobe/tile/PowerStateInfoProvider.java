// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.tile;

import appeng.integration.modules.theoneprobe.TheOneProbeText;
import appeng.api.implementations.IPowerChannelState;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.tile.AEBaseTile;

public class PowerStateInfoProvider implements ITileProbInfoProvider
{
    @Override
    public void addProbeInfo(final AEBaseTile tile, final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (tile instanceof IPowerChannelState) {
            final IPowerChannelState state = (IPowerChannelState)tile;
            final boolean isActive = state.isActive();
            final boolean isPowered = state.isPowered();
            if (isActive && isPowered) {
                probeInfo.text(TheOneProbeText.DEVICE_ONLINE.getLocal());
            }
            else if (isPowered) {
                probeInfo.text(TheOneProbeText.DEVICE_MISSING_CHANNEL.getLocal());
            }
            else {
                probeInfo.text(TheOneProbeText.DEVICE_OFFLINE.getLocal());
            }
        }
    }
}
