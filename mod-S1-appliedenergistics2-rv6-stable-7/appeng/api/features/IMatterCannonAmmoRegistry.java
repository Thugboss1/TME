// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import net.minecraft.item.ItemStack;

public interface IMatterCannonAmmoRegistry
{
    void registerAmmo(final ItemStack p0, final double p1);
    
    float getPenetration(final ItemStack p0);
}
