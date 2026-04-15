// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.transmitters;

import net.minecraft.util.EnumFacing;

public interface IBlockableConnection
{
    boolean canConnectMutual(final EnumFacing p0);
    
    boolean canConnect(final EnumFacing p0);
}
