// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.theoneprobe;

import net.minecraft.tileentity.TileEntity;
import slimeknights.tconstruct.library.tileentity.IProgress;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import slimeknights.tconstruct.library.Util;
import mcjty.theoneprobe.api.IProbeInfoProvider;

public class ProgressInfoProvider implements IProbeInfoProvider
{
    public String getID() {
        return Util.getResource("progress").toString();
    }
    
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        final TileEntity te = world.func_175625_s(data.getPos());
        if (te instanceof IProgress) {
            final IProgress progressTe = (IProgress)te;
            final float progress = progressTe.getProgress();
            if (progress > 0.0f) {
                probeInfo.horizontal().progress((int)(progress * 100.0f), 100, probeInfo.defaultProgressStyle().suffix("%"));
            }
        }
    }
}
