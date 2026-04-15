// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

import net.minecraft.item.ItemStack;

public interface IDemonWill
{
    double getWill(final EnumDemonWillType p0, final ItemStack p1);
    
    @Deprecated
    double getWill(final ItemStack p0);
    
    void setWill(final EnumDemonWillType p0, final ItemStack p1, final double p2);
    
    @Deprecated
    void setWill(final ItemStack p0, final double p1);
    
    double drainWill(final EnumDemonWillType p0, final ItemStack p1, final double p2);
    
    @Deprecated
    double drainWill(final ItemStack p0, final double p1);
    
    ItemStack createWill(final int p0, final double p1);
    
    EnumDemonWillType getType(final ItemStack p0);
}
