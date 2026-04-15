// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.part;

import appeng.integration.modules.theoneprobe.TheOneProbeText;
import net.minecraft.nbt.NBTTagCompound;
import appeng.parts.networking.PartCableSmart;
import appeng.parts.networking.PartDenseCableSmart;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.api.parts.IPart;

public class ChannelInfoProvider implements IPartProbInfoProvider
{
    @Override
    public void addProbeInfo(final IPart part, final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (part instanceof PartDenseCableSmart || part instanceof PartCableSmart) {
            final int maxChannels = (part instanceof PartDenseCableSmart) ? 32 : 8;
            int usedChannels;
            if (part.getGridNode().isActive()) {
                final NBTTagCompound tmp = new NBTTagCompound();
                part.writeToNBT(tmp);
                usedChannels = tmp.func_74771_c("usedChannels");
            }
            else {
                usedChannels = 0;
            }
            final String formattedChannelString = String.format(TheOneProbeText.CHANNELS.getLocal(), usedChannels, maxChannels);
            probeInfo.text(formattedChannelString);
        }
    }
}
