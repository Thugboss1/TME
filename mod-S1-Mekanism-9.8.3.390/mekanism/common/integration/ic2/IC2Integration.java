// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.ic2;

import ic2.api.energy.tile.IEnergyEmitter;
import ic2.api.energy.tile.IEnergySink;
import net.minecraftforge.fml.common.Optional;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.tile.IEnergyAcceptor;
import ic2.api.energy.tile.IEnergySource;
import ic2.api.energy.EnergyNet;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.config.MekanismConfig;

public class IC2Integration
{
    public static double toEU(final double joules) {
        return joules * MekanismConfig.current().general.TO_IC2.val();
    }
    
    public static int toEUAsInt(final double joules) {
        return MekanismUtils.clampToInt(toEU(joules));
    }
    
    public static double fromEU(final double eu) {
        return eu * MekanismConfig.current().general.FROM_IC2.val();
    }
    
    @Optional.Method(modid = "ic2")
    public static boolean isOutputter(final TileEntity tileEntity, final EnumFacing side) {
        final IEnergyTile tile = EnergyNet.instance.getSubTile(tileEntity.func_145831_w(), tileEntity.func_174877_v());
        return tile instanceof IEnergySource && ((IEnergySource)tile).emitsEnergyTo((IEnergyAcceptor)null, side.func_176734_d());
    }
    
    @Optional.Method(modid = "ic2")
    public static boolean isAcceptor(final TileEntity tileEntity, final EnumFacing side) {
        final IEnergyTile tile = EnergyNet.instance.getSubTile(tileEntity.func_145831_w(), tileEntity.func_174877_v());
        return tile instanceof IEnergySink && ((IEnergySink)tile).acceptsEnergyFrom((IEnergyEmitter)null, side.func_176734_d());
    }
}
