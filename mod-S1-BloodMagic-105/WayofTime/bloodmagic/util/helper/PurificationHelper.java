// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.passive.EntityAnimal;

public class PurificationHelper
{
    public static double getCurrentPurity(final EntityAnimal animal) {
        final NBTTagCompound data = animal.getEntityData();
        if (data.func_74764_b("BM:CurrentPurity")) {
            return data.func_74769_h("BM:CurrentPurity");
        }
        return 0.0;
    }
    
    public static void setCurrentPurity(final EntityAnimal animal, final double amount) {
        final NBTTagCompound data = animal.getEntityData();
        data.func_74780_a("BM:CurrentPurity", amount);
    }
    
    public static double addPurity(final EntityAnimal animal, final double added, final double max) {
        final double currentPurity = getCurrentPurity(animal);
        final double newAmount = Math.min(max, currentPurity + added);
        if (newAmount < max) {
            setCurrentPurity(animal, newAmount);
            return newAmount - currentPurity;
        }
        return 0.0;
    }
}
