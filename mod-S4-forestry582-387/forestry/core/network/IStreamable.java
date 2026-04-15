// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;

public interface IStreamable
{
    void writeData(final PacketBufferForestry p0);
    
    @SideOnly(Side.CLIENT)
    void readData(final PacketBufferForestry p0) throws IOException;
}
