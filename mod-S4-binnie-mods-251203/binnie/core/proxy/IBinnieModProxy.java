// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import binnie.core.network.packet.MessageBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.IBinnieGUID;

public interface IBinnieModProxy extends IProxyCore
{
    void openGui(final IBinnieGUID p0, final EntityPlayer p1, final BlockPos p2);
    
    void sendToAll(final MessageBase p0);
    
    void sendToPlayer(final MessageBase p0, final EntityPlayer p1);
    
    void sendToServer(final MessageBase p0);
}
