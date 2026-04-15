// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy;

import forestry.energy.compat.mj.MjHelper;
import forestry.energy.compat.tesla.TeslaHelper;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import forestry.core.config.Config;
import forestry.core.tiles.TileEngine;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import forestry.api.core.ForestryAPI;

public class EnergyHelper
{
    public static int scaleForDifficulty(final int energyValue) {
        final float energyModifier = ForestryAPI.activeMode.getFloatSetting("energy.demand.modifier");
        return Math.round(energyValue * energyModifier);
    }
    
    public static boolean consumeEnergyToDoWork(final EnergyManager energyManager, final int ticksPerWorkCycle, final int energyPerWorkCycle) {
        if (energyPerWorkCycle == 0) {
            return true;
        }
        final int energyPerCycle = (int)Math.ceil(energyPerWorkCycle / (float)ticksPerWorkCycle);
        if (energyManager.getEnergyStored() < energyPerCycle) {
            return false;
        }
        energyManager.drainEnergy(energyPerCycle);
        return true;
    }
    
    public static int sendEnergy(final EnergyManager energyManager, final EnumFacing orientation, @Nullable final TileEntity tile) {
        return sendEnergy(energyManager, orientation, tile, Integer.MAX_VALUE, false);
    }
    
    public static int sendEnergy(final EnergyManager energyManager, final EnumFacing orientation, @Nullable final TileEntity tile, final int amount, final boolean simulate) {
        final int extractable = energyManager.extractEnergy(amount, true);
        if (extractable > 0) {
            final EnumFacing side = orientation.func_176734_d();
            final int sent = sendEnergyToTile(tile, side, extractable, simulate);
            energyManager.extractEnergy(sent, simulate);
            return sent;
        }
        return 0;
    }
    
    private static int sendEnergyToTile(@Nullable final TileEntity tile, final EnumFacing side, final int extractable, final boolean simulate) {
        if (tile == null) {
            return 0;
        }
        if (tile instanceof TileEngine) {
            final TileEngine receptor = (TileEngine)tile;
            return receptor.getEnergyManager().receiveEnergy(extractable, simulate);
        }
        if (Config.enableRF && tile.hasCapability(CapabilityEnergy.ENERGY, side)) {
            final IEnergyStorage energyStorage = (IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, side);
            if (energyStorage != null) {
                return energyStorage.receiveEnergy(extractable, simulate);
            }
        }
        if (Config.enableTesla && TeslaHelper.isEnergyReceiver(tile, side)) {
            return TeslaHelper.sendEnergy(tile, side, extractable, simulate);
        }
        if (Config.enableMJ && MjHelper.isEnergyReceiver(tile, side)) {
            return MjHelper.sendEnergy(tile, side, extractable, simulate);
        }
        return 0;
    }
    
    public static boolean canSendEnergy(final EnergyManager energyManager, final EnumFacing orientation, final TileEntity tile) {
        return sendEnergy(energyManager, orientation, tile, Integer.MAX_VALUE, true) > 0;
    }
    
    public static boolean isEnergyReceiverOrEngine(final EnumFacing side, @Nullable final TileEntity tile) {
        if (tile == null) {
            return false;
        }
        if (tile instanceof TileEngine) {
            return true;
        }
        if (tile.hasCapability(CapabilityEnergy.ENERGY, side)) {
            final IEnergyStorage energyStorage = (IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, side);
            return energyStorage != null && energyStorage.canReceive();
        }
        return TeslaHelper.isEnergyReceiver(tile, side) || MjHelper.isEnergyReceiver(tile, side);
    }
}
