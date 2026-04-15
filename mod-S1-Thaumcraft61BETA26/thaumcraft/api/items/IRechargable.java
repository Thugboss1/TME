// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.items;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public interface IRechargable
{
    int getMaxCharge(final ItemStack p0, final EntityLivingBase p1);
    
    EnumChargeDisplay showInHud(final ItemStack p0, final EntityLivingBase p1);
    
    public enum EnumChargeDisplay
    {
        NEVER, 
        NORMAL, 
        PERIODIC;
    }
}
