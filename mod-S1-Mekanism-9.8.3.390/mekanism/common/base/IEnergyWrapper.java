// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.inventory.IInventory;
import mekanism.api.energy.IStrictEnergyOutputter;
import mekanism.api.energy.IStrictEnergyAcceptor;
import ic2.api.tile.IEnergyStorage;
import ic2.api.energy.tile.IEnergySource;
import ic2.api.energy.tile.IEnergySink;
import cofh.redstoneflux.api.IEnergyProvider;
import cofh.redstoneflux.api.IEnergyReceiver;
import mekanism.api.energy.IStrictEnergyStorage;

@Optional.InterfaceList({ @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyProvider", modid = "redstoneflux"), @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyReceiver", modid = "redstoneflux"), @Optional.Interface(iface = "ic2.api.energy.tile.IEnergySink", modid = "ic2"), @Optional.Interface(iface = "ic2.api.energy.tile.IEnergySource", modid = "ic2"), @Optional.Interface(iface = "ic2.api.energy.tile.IEnergyEmitter", modid = "ic2"), @Optional.Interface(iface = "ic2.api.tile.IEnergyStorage", modid = "ic2") })
public interface IEnergyWrapper extends IStrictEnergyStorage, IEnergyReceiver, IEnergyProvider, IEnergySink, IEnergySource, IEnergyStorage, IStrictEnergyAcceptor, IStrictEnergyOutputter, IInventory
{
    boolean sideIsOutput(final EnumFacing p0);
    
    boolean sideIsConsumer(final EnumFacing p0);
    
    double getMaxOutput();
}
