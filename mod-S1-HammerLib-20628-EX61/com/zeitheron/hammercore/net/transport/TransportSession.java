// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport;

import java.util.UUID;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Map;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.PacketContext;
import java.util.Iterator;
import net.minecraft.server.MinecraftServer;
import java.util.function.Predicate;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.thread.SidedThreadGroup;
import java.io.InputStream;
import net.minecraftforge.fml.common.thread.SidedThreadGroups;
import java.io.IOException;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.List;

public class TransportSession
{
    final Class<? extends ITransportAcceptor> acceptor;
    final List<byte[]> pending;
    final ITransportAcceptor acceptori;
    final PipedOutputStream pos;
    final PipedInputStream pis;
    public final String id;
    final int length;
    final Side createSide;
    private Thread readThread;
    
    public TransportSession(final String id, final Class<? extends ITransportAcceptor> acceptor, final List<byte[]> data, final ITransportAcceptor ai, final int length) {
        this.id = id;
        this.acceptor = acceptor;
        this.pending = data;
        this.acceptori = ai;
        this.length = length;
        this.createSide = FMLCommonHandler.instance().getEffectiveSide();
        PipedInputStream pis = null;
        PipedOutputStream pos = null;
        if (ai != null) {
            pis = new PipedInputStream(length);
            try {
                pos = new PipedOutputStream(pis);
            }
            catch (final IOException ex) {}
        }
        this.pis = pis;
        this.pos = pos;
        if (ai != null) {
            final SidedThreadGroup stg = (this.createSide == Side.SERVER) ? SidedThreadGroups.SERVER : SidedThreadGroups.CLIENT;
            (this.readThread = stg.newThread(() -> ai.read(this.pis, length))).start();
            NetTransport.indexSession(this);
        }
    }
    
    PacketTransportInfo genPacket() {
        NetTransport.indexSession(this);
        return new PacketTransportInfo(this.id, this.acceptor.getName(), this.length);
    }
    
    public PacketTransportInfo createPacket() {
        return genCopy(this).genPacket();
    }
    
    public void sendTo(final EntityPlayerMP player) {
        HCNet.INSTANCE.sendTo(this.createPacket(), player);
    }
    
    public void sendToServer() {
        HCNet.INSTANCE.sendToServer(this.createPacket());
    }
    
    @Deprecated
    public void sendToAll(final EntityPlayerMP player) {
        this.sendToAll();
    }
    
    public void sendToAll() {
        this.sendToPlayersIf(player -> true);
    }
    
    public void sendToDimension(final int dim) {
        this.sendToPlayersIf(mp -> mp.field_70170_p.field_73011_w.getDimension() == dim);
    }
    
    public void sendToNearby(final NetworkRegistry.TargetPoint tp) {
        this.sendToPlayersIf(mp -> mp.field_70170_p.field_73011_w.getDimension() == tp.dimension && Math.sqrt(mp.func_174791_d().func_186679_c(tp.x, tp.y, tp.z)) <= tp.range);
    }
    
    public void sendToPlayersIf(final Predicate<EntityPlayerMP> predicate) {
        final MinecraftServer mcs = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (mcs != null) {
            for (final EntityPlayerMP mp : mcs.func_184103_al().func_181057_v()) {
                if (predicate.test(mp)) {
                    this.sendTo(mp);
                }
            }
        }
    }
    
    public void sendToMultiplePlayers(final EntityPlayerMP... players) {
        for (int i = 0; i < players.length; ++i) {
            this.sendTo(players[i]);
        }
    }
    
    void accept(final byte[] data) {
        if (this.pos != null) {
            try {
                this.pos.write(data);
                this.pos.flush();
            }
            catch (final IOException ex) {}
        }
    }
    
    void end(final Side side, final PacketContext ctx) {
        ITransportAcceptor acp = this.acceptori;
        if (this.readThread != null) {
            try {
                this.readThread.join(1000L);
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
                this.readThread.interrupt();
                HammerCore.LOG.error("------- Transport acceptor " + this.acceptor + " failed to read passed data in time it was given, aborting the transmit completion.");
                acp = null;
            }
            this.readThread = null;
        }
        if (acp != null) {
            acp.onTransmissionComplete(side, ctx);
        }
        final Map<String, TransportSession> m = NetTransport.SESSIONS.get(this.createSide);
        if (m != null) {
            m.remove(this.id);
        }
    }
    
    public static TransportSession genCopy(final TransportSession session) {
        final List<byte[]> matrix = new ArrayList<byte[]>(session.pending);
        for (int i = 0; i < matrix.size(); ++i) {
            matrix.set(i, matrix.get(i).clone());
        }
        return new TransportSession(UUID.randomUUID().toString(), session.acceptor, matrix, null, session.length);
    }
}
