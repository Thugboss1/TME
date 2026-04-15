// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.Optional;
import mekanism.common.capabilities.IOffsetCapability;
import mekanism.common.security.ISecurityTile;
import mekanism.api.IConfigCardAccess;
import mekanism.common.integration.computer.IComputerIntegration;
import cofh.redstoneflux.api.IEnergyProvider;
import cofh.redstoneflux.api.IEnergyReceiver;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.api.energy.IStrictEnergyAcceptor;
import ic2.api.energy.tile.IEnergySink;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

@Optional.InterfaceList({ @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyProvider", modid = "redstoneflux"), @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyReceiver", modid = "redstoneflux"), @Optional.Interface(iface = "ic2.api.energy.tile.IEnergySink", modid = "ic2") })
public interface IAdvancedBoundingBlock extends ICapabilityProvider, IBoundingBlock, ISidedInventory, IEnergySink, IStrictEnergyAcceptor, IStrictEnergyStorage, IEnergyReceiver, IEnergyProvider, IComputerIntegration, IConfigCardAccess.ISpecialConfigData, ISecurityTile, IOffsetCapability
{
    boolean canBoundReceiveEnergy(final BlockPos p0, final EnumFacing p1);
    
    void onPower();
    
    void onNoPower();
}
