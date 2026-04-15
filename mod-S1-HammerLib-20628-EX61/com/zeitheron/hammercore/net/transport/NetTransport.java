// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport;

import com.zeitheron.hammercore.net.transport.impl.PacketWrapperAcceptor;
import java.io.IOException;
import io.netty.handler.codec.EncoderException;
import java.io.DataOutput;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.IPacket;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;

public class NetTransport
{
    public static final EnumMap<Side, Map<String, TransportSession>> SESSIONS;
    
    public static void indexSession(final TransportSession session) {
        Map<String, TransportSession> m = NetTransport.SESSIONS.get(session.createSide);
        if (m == null) {
            NetTransport.SESSIONS.put(session.createSide, m = new HashMap<String, TransportSession>());
        }
        m.put(session.id, session);
    }
    
    public static TransportSession getSession(final Side side, final String id) {
        Map<String, TransportSession> m = NetTransport.SESSIONS.get(side);
        if (m == null) {
            NetTransport.SESSIONS.put(side, m = new HashMap<String, TransportSession>());
        }
        return m.get(id);
    }
    
    public static TransportSessionBuilder builder() {
        return new TransportSessionBuilder();
    }
    
    public static TransportSession wrap(final IPacket packet) {
        final NBTTagCompound nbt = HCNet.writePacket(packet, new NBTTagCompound());
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            CompressedStreamTools.func_74800_a(nbt, (DataOutput)new DataOutputStream(baos));
        }
        catch (final IOException ioexception) {
            throw new EncoderException((Throwable)ioexception);
        }
        return builder().addData(baos.toByteArray()).setAcceptor(PacketWrapperAcceptor.class).build();
    }
    
    static {
        SESSIONS = new EnumMap<Side, Map<String, TransportSession>>(Side.class);
    }
}
