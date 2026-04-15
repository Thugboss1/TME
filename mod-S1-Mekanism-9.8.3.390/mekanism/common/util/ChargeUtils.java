// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import ic2.api.item.IElectricItemManager;
import net.darkhax.tesla.api.ITeslaConsumer;
import net.minecraft.inventory.IInventory;
import mekanism.common.config.MekanismConfig;
import net.minecraft.init.Items;
import mekanism.common.integration.ic2.IC2Integration;
import mekanism.common.integration.redstoneflux.RFIntegration;
import cofh.redstoneflux.api.IEnergyContainerItem;
import mekanism.common.integration.forgeenergy.ForgeEnergyIntegration;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import mekanism.common.integration.tesla.TeslaIntegration;
import net.darkhax.tesla.api.ITeslaProducer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.capabilities.Capabilities;
import mekanism.api.energy.EnergizedItemManager;
import mekanism.api.energy.IEnergizedItem;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.api.energy.IStrictEnergyStorage;
import ic2.api.item.ElectricItem;
import net.minecraft.item.ItemStack;

public final class ChargeUtils
{
    public static boolean isIC2Chargeable(final ItemStack itemStack) {
        return ElectricItem.manager.charge(itemStack, 2.147483647E9, 4, true, true) > 0.0;
    }
    
    public static boolean isIC2Dischargeable(final ItemStack itemStack) {
        return ElectricItem.manager.discharge(itemStack, 2.147483647E9, 4, true, true, true) > 0.0;
    }
    
    public static void discharge(final int slotID, final IStrictEnergyStorage storer) {
        final IInventory inv = (IInventory)storer;
        final ItemStack stack = inv.func_70301_a(slotID);
        if (!stack.func_190926_b() && storer.getEnergy() < storer.getMaxEnergy()) {
            if (stack.func_77973_b() instanceof IEnergizedItem) {
                storer.setEnergy(storer.getEnergy() + EnergizedItemManager.discharge(stack, storer.getMaxEnergy() - storer.getEnergy()));
            }
            else if (MekanismUtils.useTesla() && stack.hasCapability((Capability)Capabilities.TESLA_PRODUCER_CAPABILITY, (EnumFacing)null)) {
                final ITeslaProducer producer = (ITeslaProducer)stack.getCapability((Capability)Capabilities.TESLA_PRODUCER_CAPABILITY, (EnumFacing)null);
                final long needed = TeslaIntegration.toTesla(storer.getMaxEnergy() - storer.getEnergy());
                storer.setEnergy(storer.getEnergy() + TeslaIntegration.fromTesla(producer.takePower(needed, false)));
            }
            else if (MekanismUtils.useForge() && stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
                final IEnergyStorage storage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                if (storage.canExtract()) {
                    final int needed2 = ForgeEnergyIntegration.toForge(storer.getMaxEnergy() - storer.getEnergy());
                    storer.setEnergy(storer.getEnergy() + ForgeEnergyIntegration.fromForge(storage.extractEnergy(needed2, false)));
                }
            }
            else if (MekanismUtils.useRF() && stack.func_77973_b() instanceof IEnergyContainerItem) {
                final IEnergyContainerItem item = (IEnergyContainerItem)stack.func_77973_b();
                final int needed2 = RFIntegration.toRF(storer.getMaxEnergy() - storer.getEnergy());
                storer.setEnergy(storer.getEnergy() + RFIntegration.fromRF(item.extractEnergy(stack, needed2, false)));
            }
            else if (MekanismUtils.useIC2() && isIC2Dischargeable(stack)) {
                final double gain = IC2Integration.fromEU(ElectricItem.manager.discharge(stack, IC2Integration.toEU(storer.getMaxEnergy() - storer.getEnergy()), 4, true, true, false));
                storer.setEnergy(storer.getEnergy() + gain);
            }
            else if (stack.func_77973_b() == Items.field_151137_ax && storer.getEnergy() + MekanismConfig.current().general.ENERGY_PER_REDSTONE.val() <= storer.getMaxEnergy()) {
                storer.setEnergy(storer.getEnergy() + MekanismConfig.current().general.ENERGY_PER_REDSTONE.val());
                stack.func_190918_g(1);
            }
        }
    }
    
    public static void charge(final int slotID, final IStrictEnergyStorage storer) {
        final IInventory inv = (IInventory)storer;
        charge(inv.func_70301_a(slotID), storer);
    }
    
    public static void charge(final ItemStack stack, final IStrictEnergyStorage storer) {
        if (!stack.func_190926_b() && storer.getEnergy() > 0.0) {
            if (stack.func_77973_b() instanceof IEnergizedItem) {
                storer.setEnergy(storer.getEnergy() - EnergizedItemManager.charge(stack, storer.getEnergy()));
            }
            else if (MekanismUtils.useTesla() && stack.hasCapability((Capability)Capabilities.TESLA_CONSUMER_CAPABILITY, (EnumFacing)null)) {
                final ITeslaConsumer consumer = (ITeslaConsumer)stack.getCapability((Capability)Capabilities.TESLA_CONSUMER_CAPABILITY, (EnumFacing)null);
                final long stored = TeslaIntegration.toTesla(storer.getEnergy());
                storer.setEnergy(storer.getEnergy() - TeslaIntegration.fromTesla(consumer.givePower(stored, false)));
            }
            else if (MekanismUtils.useForge() && stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
                final IEnergyStorage storage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                if (storage.canReceive()) {
                    final int stored2 = ForgeEnergyIntegration.toForge(storer.getEnergy());
                    storer.setEnergy(storer.getEnergy() - ForgeEnergyIntegration.fromForge(storage.receiveEnergy(stored2, false)));
                }
            }
            else if (MekanismUtils.useRF() && stack.func_77973_b() instanceof IEnergyContainerItem) {
                final IEnergyContainerItem item = (IEnergyContainerItem)stack.func_77973_b();
                final int toTransfer = RFIntegration.toRF(storer.getEnergy());
                storer.setEnergy(storer.getEnergy() - RFIntegration.fromRF(item.receiveEnergy(stack, toTransfer, false)));
            }
            else if (MekanismUtils.useIC2() && isIC2Chargeable(stack)) {
                final double sent = IC2Integration.fromEU(ElectricItem.manager.charge(stack, IC2Integration.toEU(storer.getEnergy()), 4, true, false));
                storer.setEnergy(storer.getEnergy() - sent);
            }
        }
    }
    
    public static boolean canBeDischarged(final ItemStack itemstack) {
        return (itemstack.func_77973_b() instanceof IEnergizedItem && ((IEnergizedItem)itemstack.func_77973_b()).canSend(itemstack) && ((IEnergizedItem)itemstack.func_77973_b()).getEnergy(itemstack) > 0.0) || (MekanismUtils.useTesla() && itemstack.hasCapability((Capability)Capabilities.TESLA_PRODUCER_CAPABILITY, (EnumFacing)null) && ((ITeslaProducer)itemstack.getCapability((Capability)Capabilities.TESLA_PRODUCER_CAPABILITY, (EnumFacing)null)).takePower(1L, true) > 0L) || (MekanismUtils.useForge() && itemstack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null) && ((IEnergyStorage)itemstack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).extractEnergy(1, true) > 0) || (MekanismUtils.useRF() && itemstack.func_77973_b() instanceof IEnergyContainerItem && ((IEnergyContainerItem)itemstack.func_77973_b()).extractEnergy(itemstack, 1, true) != 0) || (MekanismUtils.useIC2() && ElectricItem.manager.discharge(itemstack, 1.0, 0, true, true, true) > 0.0) || itemstack.func_77973_b() == Items.field_151137_ax;
    }
    
    public static boolean canBeCharged(final ItemStack itemstack) {
        if (itemstack.func_77973_b() instanceof IEnergizedItem) {
            final IEnergizedItem energizedItem = (IEnergizedItem)itemstack.func_77973_b();
            if (energizedItem.canReceive(itemstack) && energizedItem.getMaxEnergy(itemstack) < energizedItem.getEnergy(itemstack)) {
                return true;
            }
        }
        return (MekanismUtils.useTesla() && itemstack.hasCapability((Capability)Capabilities.TESLA_CONSUMER_CAPABILITY, (EnumFacing)null) && ((ITeslaConsumer)itemstack.getCapability((Capability)Capabilities.TESLA_CONSUMER_CAPABILITY, (EnumFacing)null)).givePower(1L, true) > 0L) || (MekanismUtils.useForge() && itemstack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null) && ((IEnergyStorage)itemstack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).receiveEnergy(1, true) > 0) || (MekanismUtils.useRF() && itemstack.func_77973_b() instanceof IEnergyContainerItem && ((IEnergyContainerItem)itemstack.func_77973_b()).receiveEnergy(itemstack, 1, true) > 0) || (MekanismUtils.useIC2() && isIC2Chargeable(itemstack));
    }
    
    public static boolean canBeOutputted(final ItemStack itemstack, final boolean chargeSlot) {
        if (itemstack.func_77973_b() instanceof IEnergizedItem) {
            final IEnergizedItem energized = (IEnergizedItem)itemstack.func_77973_b();
            if (chargeSlot) {
                return energized.getEnergy(itemstack) == energized.getMaxEnergy(itemstack);
            }
            return energized.getEnergy(itemstack) == 0.0;
        }
        else {
            if (MekanismUtils.useTesla()) {
                if (chargeSlot && itemstack.hasCapability((Capability)Capabilities.TESLA_CONSUMER_CAPABILITY, (EnumFacing)null)) {
                    final ITeslaConsumer consumer = (ITeslaConsumer)itemstack.getCapability((Capability)Capabilities.TESLA_CONSUMER_CAPABILITY, (EnumFacing)null);
                    return consumer.givePower(1L, true) == 0L;
                }
                if (!chargeSlot && itemstack.hasCapability((Capability)Capabilities.TESLA_PRODUCER_CAPABILITY, (EnumFacing)null)) {
                    final ITeslaProducer producer = (ITeslaProducer)itemstack.getCapability((Capability)Capabilities.TESLA_PRODUCER_CAPABILITY, (EnumFacing)null);
                    return producer.takePower(1L, true) == 0L;
                }
            }
            if (MekanismUtils.useForge() && itemstack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
                final IEnergyStorage storage = (IEnergyStorage)itemstack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                if (chargeSlot) {
                    return !storage.canReceive() || storage.receiveEnergy(1, true) == 0;
                }
                return !storage.canExtract() || storage.extractEnergy(1, true) == 0;
            }
            else {
                if (!MekanismUtils.useRF() || !(itemstack.func_77973_b() instanceof IEnergyContainerItem)) {
                    if (MekanismUtils.useIC2() && (isIC2Chargeable(itemstack) || isIC2Dischargeable(itemstack))) {
                        final IElectricItemManager manager = ElectricItem.manager;
                        if (manager != null) {
                            if (chargeSlot) {
                                return manager.charge(itemstack, 1.0, 3, true, true) == 0.0;
                            }
                            return manager.discharge(itemstack, 1.0, 3, true, true, true) == 0.0;
                        }
                    }
                    return true;
                }
                final IEnergyContainerItem energyContainer = (IEnergyContainerItem)itemstack.func_77973_b();
                if (chargeSlot) {
                    return energyContainer.receiveEnergy(itemstack, 1, true) == 0;
                }
                return energyContainer.extractEnergy(itemstack, 1, true) == 0;
            }
        }
    }
}
