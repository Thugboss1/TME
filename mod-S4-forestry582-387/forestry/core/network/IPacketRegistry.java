// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IPacketRegistry
{
    void registerPacketsServer();
    
    @SideOnly(Side.CLIENT)
    void registerPacketsClient();
}
