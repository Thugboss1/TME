// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.ic2;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import mekanism.api.energy.IEnergizedItem;
import ic2.api.item.IElectricItemManager;

public class IC2ItemManager implements IElectricItemManager
{
    public IEnergizedItem energizedItem;
    
    public static IC2ItemManager getManager(final IEnergizedItem item) {
        final IC2ItemManager manager = new IC2ItemManager();
        manager.energizedItem = item;
        return manager;
    }
    
    public double charge(final ItemStack itemStack, final double amount, final int tier, final boolean ignoreTransferLimit, final boolean simulate) {
        if (this.energizedItem.canReceive(itemStack)) {
            final double energyNeeded = this.energizedItem.getMaxEnergy(itemStack) - this.energizedItem.getEnergy(itemStack);
            final double energyToStore = Math.min(Math.min(IC2Integration.fromEU(amount), this.energizedItem.getMaxEnergy(itemStack) * 0.01), energyNeeded);
            if (!simulate) {
                this.energizedItem.setEnergy(itemStack, this.energizedItem.getEnergy(itemStack) + energyToStore);
            }
            return IC2Integration.toEU(energyToStore);
        }
        return 0.0;
    }
    
    public double discharge(final ItemStack itemStack, final double amount, final int tier, final boolean ignoreTransferLimit, final boolean external, final boolean simulate) {
        if (this.energizedItem.canSend(itemStack)) {
            final double energyWanted = IC2Integration.fromEU(amount);
            final double energyToGive = Math.min(Math.min(energyWanted, this.energizedItem.getMaxEnergy(itemStack) * 0.01), this.energizedItem.getEnergy(itemStack));
            if (!simulate) {
                this.energizedItem.setEnergy(itemStack, this.energizedItem.getEnergy(itemStack) - energyToGive);
            }
            return IC2Integration.toEU(energyToGive);
        }
        return 0.0;
    }
    
    public boolean canUse(final ItemStack itemStack, final double amount) {
        return this.energizedItem.getEnergy(itemStack) >= IC2Integration.fromEU(amount);
    }
    
    public double getCharge(final ItemStack itemStack) {
        return IC2Integration.toEU(this.energizedItem.getEnergy(itemStack));
    }
    
    public boolean use(final ItemStack itemStack, final double amount, final EntityLivingBase entity) {
        return false;
    }
    
    public void chargeFromArmor(final ItemStack itemStack, final EntityLivingBase entity) {
    }
    
    public String getToolTip(final ItemStack itemStack) {
        return null;
    }
    
    public double getMaxCharge(final ItemStack stack) {
        return 0.0;
    }
    
    public int getTier(final ItemStack stack) {
        return 4;
    }
}
