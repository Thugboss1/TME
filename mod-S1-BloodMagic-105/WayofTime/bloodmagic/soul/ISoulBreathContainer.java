// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

import net.minecraft.item.ItemStack;

public interface ISoulBreathContainer
{
    double getBreath(final ItemStack p0);
    
    void setBreath(final ItemStack p0, final double p1);
    
    int getMaxBreath(final ItemStack p0);
    
    double drainBreath(final ItemStack p0, final double p1, final boolean p2);
    
    double fillBreath(final ItemStack p0, final double p1, final boolean p2);
}
