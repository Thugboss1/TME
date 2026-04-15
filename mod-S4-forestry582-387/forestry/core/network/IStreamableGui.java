// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;

public interface IStreamableGui
{
    void writeGuiData(final PacketBufferForestry p0);
    
    @SideOnly(Side.CLIENT)
    void readGuiData(final PacketBufferForestry p0) throws IOException;
}
