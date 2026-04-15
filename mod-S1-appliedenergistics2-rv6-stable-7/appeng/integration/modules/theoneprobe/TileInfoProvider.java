// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe;

import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import appeng.tile.AEBaseTile;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import com.google.common.collect.Lists;
import appeng.integration.modules.theoneprobe.tile.PowerStorageInfoProvider;
import appeng.integration.modules.theoneprobe.tile.PowerStateInfoProvider;
import appeng.integration.modules.theoneprobe.tile.CraftingMonitorInfoProvider;
import appeng.integration.modules.theoneprobe.tile.ChargerInfoProvider;
import appeng.integration.modules.theoneprobe.tile.ITileProbInfoProvider;
import java.util.List;
import mcjty.theoneprobe.api.IProbeInfoProvider;

public final class TileInfoProvider implements IProbeInfoProvider
{
    private final List<ITileProbInfoProvider> providers;
    
    public TileInfoProvider() {
        final ITileProbInfoProvider charger = new ChargerInfoProvider();
        final ITileProbInfoProvider energyCell = new CraftingMonitorInfoProvider();
        final ITileProbInfoProvider craftingBlock = new PowerStateInfoProvider();
        final ITileProbInfoProvider craftingMonitor = new PowerStorageInfoProvider();
        this.providers = Lists.newArrayList((Object[])new ITileProbInfoProvider[] { charger, energyCell, craftingBlock, craftingMonitor });
    }
    
    public String getID() {
        return "appliedenergistics2:TileInfoProvider";
    }
    
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        final TileEntity tile = world.func_175625_s(data.getPos());
        if (tile instanceof AEBaseTile) {
            final AEBaseTile aeBaseTile = (AEBaseTile)tile;
            for (final ITileProbInfoProvider provider : this.providers) {
                provider.addProbeInfo(aeBaseTile, mode, probeInfo, player, world, blockState, data);
            }
        }
    }
}
