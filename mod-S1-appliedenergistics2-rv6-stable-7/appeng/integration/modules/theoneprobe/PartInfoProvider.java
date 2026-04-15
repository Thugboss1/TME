// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe;

import java.util.Iterator;
import java.util.Optional;
import net.minecraft.tileentity.TileEntity;
import appeng.api.parts.IPart;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import com.google.common.collect.Lists;
import appeng.integration.modules.theoneprobe.part.P2PStateInfoProvider;
import appeng.integration.modules.theoneprobe.part.StorageMonitorInfoProvider;
import appeng.integration.modules.theoneprobe.part.PowerStateInfoProvider;
import appeng.integration.modules.theoneprobe.part.ChannelInfoProvider;
import appeng.integration.modules.theoneprobe.part.PartAccessor;
import appeng.integration.modules.theoneprobe.part.IPartProbInfoProvider;
import java.util.List;
import mcjty.theoneprobe.api.IProbeInfoProvider;

public final class PartInfoProvider implements IProbeInfoProvider
{
    private final List<IPartProbInfoProvider> providers;
    private final PartAccessor accessor;
    
    public PartInfoProvider() {
        this.accessor = new PartAccessor();
        final IPartProbInfoProvider channel = new ChannelInfoProvider();
        final IPartProbInfoProvider power = new PowerStateInfoProvider();
        final IPartProbInfoProvider storageMonitor = new StorageMonitorInfoProvider();
        final IPartProbInfoProvider p2p = new P2PStateInfoProvider();
        this.providers = Lists.newArrayList((Object[])new IPartProbInfoProvider[] { channel, power, p2p, storageMonitor });
    }
    
    public String getID() {
        return "appliedenergistics2:PartInfoProvider";
    }
    
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        final TileEntity te = world.func_175625_s(data.getPos());
        final Optional<IPart> maybePart = this.accessor.getMaybePart(te, data);
        if (maybePart.isPresent()) {
            final IPart part = maybePart.get();
            for (final IPartProbInfoProvider provider : this.providers) {
                provider.addProbeInfo(part, mode, probeInfo, player, world, blockState, data);
            }
        }
    }
}
