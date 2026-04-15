// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import cofh.redstoneflux.api.IEnergyProvider;
import net.minecraftforge.energy.IEnergyStorage;
import cofh.redstoneflux.api.IEnergyHandler;
import net.minecraftforge.energy.CapabilityEnergy;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;

public class EnergyHelper
{
    @Deprecated
    public static boolean isEnergyTile(final TileEntity tile) {
        return isEnergyTile(tile, null);
    }
    
    public static boolean isEnergyTile(final TileEntity tile, final EnumFacing side) {
        return tile instanceof IEnergyReceiver || tile.hasCapability(CapabilityEnergy.ENERGY, side);
    }
    
    @Deprecated
    public static int getEnergyStored(final TileEntity tile) {
        return getEnergyStored(tile, null);
    }
    
    public static int getEnergyStored(final TileEntity tile, final EnumFacing side) {
        if (tile instanceof IEnergyHandler) {
            return ((IEnergyHandler)tile).getEnergyStored(side);
        }
        if (!tile.hasCapability(CapabilityEnergy.ENERGY, side)) {
            return 0;
        }
        final IEnergyStorage cap = (IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, side);
        if (cap != null && cap.canReceive()) {
            return cap.getEnergyStored();
        }
        return 0;
    }
    
    @Deprecated
    public static int getMaxEnergyStored(final TileEntity tile) {
        return getEnergyStored(tile, null);
    }
    
    public static int getMaxEnergyStored(final TileEntity tile, final EnumFacing side) {
        if (tile instanceof IEnergyHandler) {
            return ((IEnergyHandler)tile).getMaxEnergyStored(side);
        }
        if (!tile.hasCapability(CapabilityEnergy.ENERGY, side)) {
            return 0;
        }
        final IEnergyStorage cap = (IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, side);
        if (cap != null && cap.canReceive()) {
            return cap.getMaxEnergyStored();
        }
        return 0;
    }
    
    @Deprecated
    public static boolean canReceiveEnergy(final TileEntity tile) {
        return canReceiveEnergy(tile, null);
    }
    
    public static boolean canReceiveEnergy(final TileEntity tile, final EnumFacing side) {
        if (tile instanceof IEnergyProvider) {
            return true;
        }
        if (tile.hasCapability(CapabilityEnergy.ENERGY, side)) {
            final IEnergyStorage cap = (IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, side);
            return cap != null && cap.canReceive();
        }
        return false;
    }
    
    @Deprecated
    public static int insertEnergy(final TileEntity tile, final int energy, final boolean simulate) {
        return insertEnergy(tile, energy, null, simulate);
    }
    
    public static int insertEnergy(final TileEntity tile, final int energy, final EnumFacing side, final boolean simulate) {
        if (tile.func_145831_w().field_72995_K) {
            LogHelperBC.bigDev("Attempt to do energy operation client side!", new Object[0]);
            return 0;
        }
        if (energy < 0) {
            return 0;
        }
        if (tile instanceof IEnergyReceiver) {
            return ((IEnergyReceiver)tile).receiveEnergy(side, energy, simulate);
        }
        if (tile.hasCapability(CapabilityEnergy.ENERGY, side)) {
            final IEnergyStorage cap = (IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, side);
            if (cap != null && cap.canReceive()) {
                return cap.receiveEnergy(energy, simulate);
            }
        }
        return 0;
    }
    
    @Deprecated
    public static boolean canExtractEnergy(final TileEntity tile) {
        return canReceiveEnergy(tile, null);
    }
    
    public static boolean canExtractEnergy(final TileEntity tile, final EnumFacing side) {
        if (tile instanceof IEnergyProvider) {
            return true;
        }
        if (tile.hasCapability(CapabilityEnergy.ENERGY, side)) {
            final IEnergyStorage cap = (IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, side);
            return cap != null && cap.canExtract();
        }
        return false;
    }
    
    @Deprecated
    public static int extractEnergy(final TileEntity tile, final int energy, final boolean simulate) {
        return extractEnergy(tile, energy, null, simulate);
    }
    
    public static int extractEnergy(final TileEntity tile, final int energy, final EnumFacing side, final boolean simulate) {
        if (tile.func_145831_w().field_72995_K) {
            LogHelperBC.bigDev("Attempt to do energy operation client side!", new Object[0]);
            return 0;
        }
        if (energy < 0) {
            return 0;
        }
        if (tile instanceof IEnergyProvider) {
            return ((IEnergyProvider)tile).extractEnergy(side, energy, simulate);
        }
        if (tile.hasCapability(CapabilityEnergy.ENERGY, side)) {
            final IEnergyStorage cap = (IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, side);
            if (cap != null && cap.canExtract()) {
                return cap.extractEnergy(energy, simulate);
            }
        }
        return 0;
    }
    
    public static boolean isEnergyStack(final ItemStack stack) {
        return !stack.func_190926_b() && (stack.func_77973_b() instanceof IEnergyContainerItem || stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null));
    }
    
    public static int getEnergyStored(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IEnergyContainerItem) {
            return ((IEnergyContainerItem)stack.func_77973_b()).getEnergyStored(stack);
        }
        if (!stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            return 0;
        }
        final IEnergyStorage cap = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (cap != null) {
            return cap.getEnergyStored();
        }
        return 0;
    }
    
    public static int getMaxEnergyStored(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IEnergyContainerItem) {
            return ((IEnergyContainerItem)stack.func_77973_b()).getMaxEnergyStored(stack);
        }
        if (!stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            return 0;
        }
        final IEnergyStorage cap = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (cap != null) {
            return cap.getMaxEnergyStored();
        }
        return 0;
    }
    
    public static boolean canReceiveEnergy(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77973_b() instanceof IEnergyContainerItem) {
            return true;
        }
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage cap = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            return cap != null && cap.canReceive();
        }
        return false;
    }
    
    public static int insertEnergy(final ItemStack stack, final int energy, final boolean simulate) {
        if (stack.func_190926_b() || energy < 0) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IEnergyContainerItem) {
            return ((IEnergyContainerItem)stack.func_77973_b()).receiveEnergy(stack, energy, simulate);
        }
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage cap = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (cap != null && cap.canReceive()) {
                return cap.receiveEnergy(energy, simulate);
            }
        }
        return 0;
    }
    
    public static boolean canExtractEnergy(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77973_b() instanceof IEnergyContainerItem) {
            return true;
        }
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage cap = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            return cap != null && cap.canExtract();
        }
        return false;
    }
    
    public static int extractEnergy(final ItemStack stack, final int energy, final boolean simulate) {
        if (stack.func_190926_b() || energy < 0) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IEnergyContainerItem) {
            return ((IEnergyContainerItem)stack.func_77973_b()).extractEnergy(stack, energy, simulate);
        }
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage cap = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (cap != null && cap.canExtract()) {
                return cap.extractEnergy(energy, simulate);
            }
        }
        return 0;
    }
}
