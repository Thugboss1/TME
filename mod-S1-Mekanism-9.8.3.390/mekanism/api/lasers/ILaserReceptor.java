// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.lasers;

import net.minecraft.util.EnumFacing;

public interface ILaserReceptor
{
    void receiveLaserEnergy(final double p0, final EnumFacing p1);
    
    boolean canLasersDig();
}
