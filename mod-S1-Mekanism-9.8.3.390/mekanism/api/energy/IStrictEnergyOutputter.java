// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.energy;

import net.minecraft.util.EnumFacing;

public interface IStrictEnergyOutputter
{
    double pullEnergy(final EnumFacing p0, final double p1, final boolean p2);
    
    boolean canOutputEnergy(final EnumFacing p0);
}
