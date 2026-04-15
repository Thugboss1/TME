// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.part;

import appeng.api.storage.data.IAEStack;
import appeng.api.storage.data.IAEFluidStack;
import appeng.integration.modules.theoneprobe.TheOneProbeText;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.implementations.parts.IPartStorageMonitor;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import appeng.api.parts.IPart;

public class StorageMonitorInfoProvider implements IPartProbInfoProvider
{
    @Override
    public void addProbeInfo(final IPart part, final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (part instanceof IPartStorageMonitor) {
            final IPartStorageMonitor monitor = (IPartStorageMonitor)part;
            final IAEStack<?> displayed = monitor.getDisplayed();
            final boolean isLocked = monitor.isLocked();
            if (displayed instanceof IAEItemStack) {
                final IAEItemStack ais = (IAEItemStack)displayed;
                probeInfo.text(TheOneProbeText.SHOWING.getLocal() + ": " + ais.asItemStackRepresentation().func_82833_r());
            }
            else if (displayed instanceof IAEFluidStack) {
                final IAEFluidStack ais2 = (IAEFluidStack)displayed;
                probeInfo.text(TheOneProbeText.SHOWING.getLocal() + ": " + ais2.getFluid().getLocalizedName(ais2.getFluidStack()));
            }
            probeInfo.text(isLocked ? TheOneProbeText.LOCKED.getLocal() : TheOneProbeText.UNLOCKED.getLocal());
        }
    }
}
