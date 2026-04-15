// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.part;

import appeng.integration.modules.theoneprobe.TheOneProbeText;
import appeng.api.implementations.IPowerChannelState;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.api.parts.IPart;

public class PowerStateInfoProvider implements IPartProbInfoProvider
{
    @Override
    public void addProbeInfo(final IPart part, final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (part instanceof IPowerChannelState) {
            final IPowerChannelState state = (IPowerChannelState)part;
            final String tooltip = this.getToolTip(state.isActive(), state.isPowered());
            probeInfo.text(tooltip);
        }
    }
    
    private String getToolTip(final boolean isActive, final boolean isPowered) {
        String result;
        if (isActive && isPowered) {
            result = TheOneProbeText.DEVICE_ONLINE.getLocal();
        }
        else if (isPowered) {
            result = TheOneProbeText.DEVICE_MISSING_CHANNEL.getLocal();
        }
        else {
            result = TheOneProbeText.DEVICE_OFFLINE.getLocal();
        }
        return result;
    }
}
