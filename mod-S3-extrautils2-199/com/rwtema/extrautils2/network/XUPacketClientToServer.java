// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class XUPacketClientToServer extends XUPacketBase
{
    @SideOnly(Side.CLIENT)
    @Override
    public final Runnable doStuffClient() {
        throw new RuntimeException("Wrong Side");
    }
    
    @Override
    public final boolean isValidSenderSide(final Side properSenderSide) {
        return properSenderSide.isClient();
    }
}
