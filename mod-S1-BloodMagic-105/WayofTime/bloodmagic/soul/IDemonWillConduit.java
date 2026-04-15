// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

public interface IDemonWillConduit
{
    int getWeight();
    
    double fillDemonWill(final EnumDemonWillType p0, final double p1, final boolean p2);
    
    double drainDemonWill(final EnumDemonWillType p0, final double p1, final boolean p2);
    
    boolean canFill(final EnumDemonWillType p0);
    
    boolean canDrain(final EnumDemonWillType p0);
    
    double getCurrentWill(final EnumDemonWillType p0);
}
