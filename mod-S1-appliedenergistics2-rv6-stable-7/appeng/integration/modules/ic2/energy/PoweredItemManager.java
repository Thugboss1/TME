// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.ic2.energy;

import net.minecraft.entity.EntityLivingBase;
import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import appeng.api.implementations.items.IAEItemPowerStorage;
import net.minecraft.item.ItemStack;
import ic2.api.item.IBackupElectricItemManager;

public class PoweredItemManager implements IBackupElectricItemManager
{
    public double charge(final ItemStack stack, final double amount, final int tier, final boolean ignoreTransferLimit, final boolean simulate) {
        final double limit = this.getTransferLimit(stack);
        final IAEItemPowerStorage poweredItem = (IAEItemPowerStorage)stack.func_77973_b();
        double toAdd;
        final double convertedPower = toAdd = PowerUnits.EU.convertTo(PowerUnits.AE, amount);
        if (!ignoreTransferLimit && amount > limit) {
            toAdd = limit;
        }
        final double overflow = poweredItem.injectAEPower(stack, toAdd, simulate ? Actionable.SIMULATE : Actionable.MODULATE);
        final double addedAmount = toAdd - (int)overflow;
        return PowerUnits.AE.convertTo(PowerUnits.EU, addedAmount);
    }
    
    public double discharge(final ItemStack stack, final double amount, final int tier, final boolean ignoreTransferLimit, final boolean externally, final boolean simulate) {
        return 0.0;
    }
    
    public double getCharge(final ItemStack stack) {
        final IAEItemPowerStorage poweredItem = (IAEItemPowerStorage)stack.func_77973_b();
        return (int)PowerUnits.AE.convertTo(PowerUnits.EU, poweredItem.getAECurrentPower(stack));
    }
    
    public double getMaxCharge(final ItemStack stack) {
        final IAEItemPowerStorage poweredItem = (IAEItemPowerStorage)stack.func_77973_b();
        return PowerUnits.AE.convertTo(PowerUnits.EU, poweredItem.getAEMaxPower(stack));
    }
    
    public boolean canUse(final ItemStack stack, final double amount) {
        return this.getCharge(stack) > amount;
    }
    
    public boolean use(final ItemStack stack, final double amount, final EntityLivingBase entity) {
        final IAEItemPowerStorage poweredItem = (IAEItemPowerStorage)stack.func_77973_b();
        if (this.canUse(stack, amount)) {
            final double toUse = PowerUnits.EU.convertTo(PowerUnits.AE, amount);
            poweredItem.extractAEPower(stack, toUse, Actionable.MODULATE);
            return true;
        }
        return false;
    }
    
    public void chargeFromArmor(final ItemStack stack, final EntityLivingBase entity) {
    }
    
    public String getToolTip(final ItemStack stack) {
        return null;
    }
    
    public int getTier(final ItemStack stack) {
        return 1;
    }
    
    public boolean handles(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof IAEItemPowerStorage;
    }
    
    private double getTransferLimit(final ItemStack itemStack) {
        return Math.max(32.0, this.getMaxCharge(itemStack) / 200.0);
    }
}
