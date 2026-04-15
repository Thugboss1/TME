// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.energy;

import net.minecraft.item.ItemStack;

public class EnergizedItemManager
{
    public static double discharge(final ItemStack itemStack, final double amount) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IEnergizedItem) {
            final IEnergizedItem energizedItem = (IEnergizedItem)itemStack.func_77973_b();
            if (energizedItem.canSend(itemStack)) {
                final double energyToUse = Math.min(energizedItem.getMaxTransfer(itemStack), Math.min(energizedItem.getEnergy(itemStack), amount));
                energizedItem.setEnergy(itemStack, energizedItem.getEnergy(itemStack) - energyToUse);
                return energyToUse;
            }
        }
        return 0.0;
    }
    
    public static double charge(final ItemStack itemStack, final double amount) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof IEnergizedItem) {
            final IEnergizedItem energizedItem = (IEnergizedItem)itemStack.func_77973_b();
            if (energizedItem.canReceive(itemStack)) {
                final double energyToSend = Math.min(energizedItem.getMaxTransfer(itemStack), Math.min(energizedItem.getMaxEnergy(itemStack) - energizedItem.getEnergy(itemStack), amount));
                energizedItem.setEnergy(itemStack, energizedItem.getEnergy(itemStack) + energyToSend);
                return energyToSend;
            }
        }
        return 0.0;
    }
}
