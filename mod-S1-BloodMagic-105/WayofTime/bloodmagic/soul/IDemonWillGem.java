// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

import net.minecraft.item.ItemStack;

public interface IDemonWillGem
{
    ItemStack fillDemonWillGem(final ItemStack p0, final ItemStack p1);
    
    double getWill(final EnumDemonWillType p0, final ItemStack p1);
    
    void setWill(final EnumDemonWillType p0, final ItemStack p1, final double p2);
    
    int getMaxWill(final EnumDemonWillType p0, final ItemStack p1);
    
    double drainWill(final EnumDemonWillType p0, final ItemStack p1, final double p2, final boolean p3);
    
    double fillWill(final EnumDemonWillType p0, final ItemStack p1, final double p2, final boolean p3);
}
