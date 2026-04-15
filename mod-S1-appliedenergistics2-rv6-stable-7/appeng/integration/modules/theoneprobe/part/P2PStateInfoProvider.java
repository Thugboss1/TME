// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.part;

import appeng.me.GridAccessException;
import java.util.Iterator;
import com.google.common.collect.Iterators;
import appeng.util.Platform;
import appeng.integration.modules.theoneprobe.TheOneProbeText;
import appeng.parts.p2p.PartP2PTunnel;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.api.parts.IPart;

public class P2PStateInfoProvider implements IPartProbInfoProvider
{
    private static final int STATE_UNLINKED = 0;
    private static final int STATE_OUTPUT = 1;
    private static final int STATE_INPUT = 2;
    
    @Override
    public void addProbeInfo(final IPart part, final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (part instanceof PartP2PTunnel) {
            final PartP2PTunnel tunnel = (PartP2PTunnel)part;
            if (!tunnel.isPowered()) {
                return;
            }
            int state = 0;
            int outputCount = 0;
            if (!tunnel.isOutput()) {
                outputCount = getOutputCount(tunnel);
                if (outputCount > 0) {
                    state = 2;
                }
            }
            else {
                final PartP2PTunnel input = tunnel.getInput();
                if (input != null) {
                    state = 1;
                }
            }
            switch (state) {
                case 0: {
                    probeInfo.text(TheOneProbeText.P2P_UNLINKED.getLocal());
                    break;
                }
                case 1: {
                    probeInfo.text(TheOneProbeText.P2P_OUTPUT.getLocal());
                    break;
                }
                case 2: {
                    probeInfo.text(getOutputText(outputCount));
                    break;
                }
            }
            final short freq = tunnel.getFrequency();
            final String freqTooltip = Platform.p2p().toHexString(freq);
            probeInfo.text(freqTooltip);
        }
    }
    
    private static int getOutputCount(final PartP2PTunnel tunnel) {
        try {
            return Iterators.size((Iterator)tunnel.getOutputs().iterator());
        }
        catch (final GridAccessException e) {
            return 0;
        }
    }
    
    private static String getOutputText(final int outputs) {
        if (outputs <= 1) {
            return TheOneProbeText.P2P_INPUT_ONE_OUTPUT.getLocal();
        }
        return String.format(TheOneProbeText.P2P_INPUT_MANY_OUTPUTS.getLocal(), outputs);
    }
}
