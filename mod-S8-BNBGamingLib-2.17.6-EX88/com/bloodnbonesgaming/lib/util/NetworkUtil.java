// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;

public class NetworkUtil
{
    public static void writeNBT(final NBTTagCompound comp, final ByteBuf buf) {
        new PacketBuffer(buf).func_150786_a(comp);
    }
}
