// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport.impl;

import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.relauncher.Side;
import java.io.IOException;
import io.netty.handler.codec.EncoderException;
import com.zeitheron.hammercore.net.HCNet;
import java.io.DataInput;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTSizeTracker;
import java.io.DataInputStream;
import java.io.InputStream;
import com.zeitheron.hammercore.net.IPacket;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.transport.ITransportAcceptor;

public class PacketWrapperAcceptor implements ITransportAcceptor
{
    NBTTagCompound data;
    IPacket decoded;
    
    @Override
    public void read(final InputStream readable, final int length) {
        try {
            final NBTTagCompound func_152456_a = CompressedStreamTools.func_152456_a((DataInput)new DataInputStream(readable), new NBTSizeTracker(2097152L));
            this.data = func_152456_a;
            this.decoded = HCNet.readPacket(func_152456_a);
        }
        catch (final IOException ioexception) {
            throw new EncoderException((Throwable)ioexception);
        }
    }
    
    @Override
    public void onTransmissionComplete(final Side side, final PacketContext ctx) {
        if (this.decoded == null) {
            HammerCore.LOG.error("Received bad packet on packet transport (WHAT IS THIS?!): " + this.data);
        }
        else {
            switch (side) {
                case CLIENT: {
                    this.decoded.executeOnClient2(ctx);
                    break;
                }
                case SERVER: {
                    this.decoded.executeOnServer2(ctx);
                    break;
                }
                default: {
                    HammerCore.LOG.error("WTF is this side " + side + " ?!");
                    break;
                }
            }
        }
    }
    
    @Override
    public boolean executeOnMainThread() {
        return super.executeOnMainThread() || (this.decoded != null && this.decoded.executeOnMainThread());
    }
}
