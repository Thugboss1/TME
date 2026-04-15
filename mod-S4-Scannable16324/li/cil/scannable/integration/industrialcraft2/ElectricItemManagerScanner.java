// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.integration.industrialcraft2;

import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import li.cil.scannable.common.init.Items;
import net.minecraft.item.ItemStack;
import ic2.api.item.ElectricItem;
import ic2.api.item.IBackupElectricItemManager;

public enum ElectricItemManagerScanner implements IBackupElectricItemManager
{
    INSTANCE;
    
    public static void init() {
        ElectricItem.registerBackupManager((IBackupElectricItemManager)ElectricItemManagerScanner.INSTANCE);
    }
    
    public boolean handles(final ItemStack stack) {
        return Items.isScanner(stack);
    }
    
    public double charge(final ItemStack stack, double amount, final int tier, final boolean ignoreTransferLimit, final boolean simulate) {
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 0.0;
        }
        if (!ignoreTransferLimit) {
            amount = Math.min(amount, 128.0);
        }
        return toIC2(energyStorage.receiveEnergy(fromIC2(amount), simulate));
    }
    
    public double discharge(final ItemStack stack, double amount, final int tier, final boolean ignoreTransferLimit, final boolean externally, final boolean simulate) {
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 0.0;
        }
        if (!ignoreTransferLimit) {
            amount = Math.min(amount, 128.0);
        }
        return toIC2(energyStorage.extractEnergy(fromIC2(amount), simulate));
    }
    
    public double getCharge(final ItemStack stack) {
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 0.0;
        }
        return toIC2(energyStorage.getEnergyStored());
    }
    
    public double getMaxCharge(final ItemStack stack) {
        final IEnergyStorage energyStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (energyStorage == null) {
            return 0.0;
        }
        return toIC2(energyStorage.getMaxEnergyStored());
    }
    
    public boolean canUse(final ItemStack stack, final double amount) {
        return false;
    }
    
    public boolean use(final ItemStack stack, final double amount, final EntityLivingBase entity) {
        return false;
    }
    
    public void chargeFromArmor(final ItemStack stack, final EntityLivingBase entity) {
    }
    
    @Nullable
    public String getToolTip(final ItemStack stack) {
        return null;
    }
    
    public int getTier(final ItemStack stack) {
        return 1;
    }
    
    private static int fromIC2(final double value) {
        return (int)(value * 4.0);
    }
    
    private static double toIC2(final int value) {
        return value * 0.25;
    }
}
