// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration;

import mekanism.api.gas.Gas;
import mcjty.theoneprobe.api.IProgressStyle;
import mekanism.api.gas.GasTankInfo;
import net.minecraft.tileentity.TileEntity;
import mcjty.theoneprobe.api.TextStyleClass;
import mekanism.api.gas.IGasHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.capabilities.Capabilities;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.api.IProbeInfoProvider;
import mcjty.theoneprobe.api.ITheOneProbe;
import java.util.function.Function;

public class TOPProvider implements Function<ITheOneProbe, Void>, IProbeInfoProvider
{
    @Override
    public Void apply(final ITheOneProbe iTheOneProbe) {
        iTheOneProbe.registerProvider((IProbeInfoProvider)this);
        return null;
    }
    
    public String getID() {
        return "mekanism";
    }
    
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (mode != ProbeMode.EXTENDED) {
            return;
        }
        final TileEntity tile = world.func_175625_s(data.getPos());
        if (tile != null && tile.hasCapability((Capability)Capabilities.GAS_HANDLER_CAPABILITY, (EnumFacing)null)) {
            final IGasHandler handler = (IGasHandler)tile.getCapability((Capability)Capabilities.GAS_HANDLER_CAPABILITY, (EnumFacing)null);
            if (handler != null) {
                final GasTankInfo[] tankInfo;
                final GasTankInfo[] tanks = tankInfo = handler.getTankInfo();
                for (final GasTankInfo tank : tankInfo) {
                    IProgressStyle style = probeInfo.defaultProgressStyle().suffix("mB");
                    if (tank.getGas() != null) {
                        final Gas gas = tank.getGas().getGas();
                        probeInfo.text(TextStyleClass.NAME + "Gas: " + gas.getLocalizedName());
                        int tint = gas.getTint();
                        if ((tint & 0xFF000000) == 0x0) {
                            tint |= 0xFF000000;
                        }
                        if (tint != -1) {
                            style = style.filledColor(tint).alternateFilledColor(tint);
                        }
                    }
                    probeInfo.progress(tank.getStored(), tank.getMaxGas(), style);
                }
            }
        }
    }
}
