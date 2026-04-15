// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.network;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public interface MessageConsumer
{
    IMessage consume(final ConsumableMessage p0, final byte p1, final BNBMessageContext p2);
}
