// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import net.minecraftforge.fml.relauncher.Side;

public abstract class XUPacketServerToClient extends XUPacketBase
{
    @Override
    public final Runnable doStuffServer() {
        throw new RuntimeException("Wrong Side");
    }
    
    @Override
    public final boolean isValidSenderSide(final Side properSenderSide) {
        return properSenderSide.isServer();
    }
}
