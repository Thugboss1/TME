// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.top;

import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.api.IProbeInfoProvider;
import net.minecraft.tileentity.TileEntity;
import cofh.api.core.ISecurable;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import mcjty.theoneprobe.api.IProbeHitEntityData;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeConfig;
import mcjty.theoneprobe.api.IProbeConfigProvider;
import javax.annotation.Nullable;
import mcjty.theoneprobe.api.ITheOneProbe;
import java.util.function.Function;

public class CompatibilityTOP implements Function<ITheOneProbe, Void>
{
    @Override
    public Void apply(@Nullable final ITheOneProbe probe) {
        if (probe != null) {
            probe.registerProbeConfigProvider((IProbeConfigProvider)new IProbeConfigProvider() {
                public void getProbeConfig(final IProbeConfig config, final EntityPlayer player, final World world, final Entity entity, final IProbeHitEntityData data) {
                }
                
                public void getProbeConfig(final IProbeConfig config, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
                    final TileEntity tile = world.func_175625_s(data.getPos());
                    if (tile instanceof ISecurable && !((ISecurable)tile).canPlayerAccess(player)) {
                        config.showChestContents(IProbeConfig.ConfigMode.NOT);
                        config.showRedstone(IProbeConfig.ConfigMode.NOT);
                        config.showTankSetting(IProbeConfig.ConfigMode.NOT);
                        config.setRFMode(0);
                        config.setTankMode(0);
                    }
                }
            });
            probe.registerProvider((IProbeInfoProvider)new IProbeInfoProvider() {
                public String getID() {
                    return "thermalexpansion.topplugin";
                }
                
                public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
                }
            });
        }
        return null;
    }
}
