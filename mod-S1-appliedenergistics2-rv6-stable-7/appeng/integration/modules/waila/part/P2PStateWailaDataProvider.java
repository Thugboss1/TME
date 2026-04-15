// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.part;

import appeng.me.GridAccessException;
import java.util.Iterator;
import com.google.common.collect.Iterators;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.translation.I18n;
import appeng.util.Platform;
import appeng.core.localization.WailaText;
import appeng.parts.p2p.PartP2PTunnel;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import appeng.api.parts.IPart;

public final class P2PStateWailaDataProvider extends BasePartWailaDataProvider
{
    private static final int STATE_UNLINKED = 0;
    private static final int STATE_OUTPUT = 1;
    private static final int STATE_INPUT = 2;
    public static final String TAG_P2P_STATE = "p2p_state";
    public static final String TAG_P2P_FREQUENCY = "p2p_frequency";
    
    @Override
    public List<String> getWailaBody(final IPart part, final List<String> currentToolTip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (part instanceof PartP2PTunnel) {
            final NBTTagCompound nbtData = accessor.getNBTData();
            if (nbtData.func_74764_b("p2p_state")) {
                final int[] stateArr = nbtData.func_74759_k("p2p_state");
                if (stateArr.length == 2) {
                    final int state = stateArr[0];
                    final int outputs = stateArr[1];
                    switch (state) {
                        case 0: {
                            currentToolTip.add(WailaText.P2PUnlinked.getLocal());
                            break;
                        }
                        case 1: {
                            currentToolTip.add(WailaText.P2POutput.getLocal());
                            break;
                        }
                        case 2: {
                            currentToolTip.add(getOutputText(outputs));
                            break;
                        }
                    }
                }
                final short freq = nbtData.func_74765_d("p2p_frequency");
                final String freqTooltip = Platform.p2p().toHexString(freq);
                currentToolTip.add(I18n.func_74837_a("gui.tooltips.appliedenergistics2.P2PFrequency", new Object[] { freqTooltip }));
            }
        }
        return currentToolTip;
    }
    
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final IPart part, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        if (part instanceof PartP2PTunnel) {
            final PartP2PTunnel tunnel = (PartP2PTunnel)part;
            if (!tunnel.isPowered()) {
                return tag;
            }
            final short frequency = tunnel.getFrequency();
            tag.func_74777_a("p2p_frequency", frequency);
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
            tag.func_74783_a("p2p_state", new int[] { state, outputCount });
        }
        return tag;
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
            return WailaText.P2PInputOneOutput.getLocal();
        }
        return String.format(WailaText.P2PInputManyOutputs.getLocal(), outputs);
    }
}
