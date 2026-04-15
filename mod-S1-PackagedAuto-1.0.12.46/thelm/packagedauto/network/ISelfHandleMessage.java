// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.network;

import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public interface ISelfHandleMessage<REPLY extends IMessage> extends IMessage
{
    REPLY onMessage(final MessageContext p0);
}
