// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io.pipelib;

import java.util.Collection;
import java.io.DataOutputStream;
import java.io.DataInputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.SocketException;
import com.zeitheron.hammercore.lib.zlib.weupnp.EnumProtocol;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import java.io.IOException;
import java.util.ArrayList;
import com.zeitheron.hammercore.lib.zlib.weupnp.AttuneResult;
import java.net.ServerSocket;
import java.util.List;
import com.zeitheron.hammercore.lib.zlib.weupnp.WeUPnP;
import java.io.Closeable;

public class PipeServer implements AutoCloseable, Closeable
{
    private static WeUPnP upnp;
    public List<IFlowListener> listeners;
    private boolean prepared;
    private boolean started;
    private boolean closed;
    private ServerSocket server;
    private AttuneResult res;
    private int port;
    private String channel;
    
    public PipeServer() {
        if (PipeFlow.ACCEPTOR.get() != null) {
            throw new RuntimeException("This thread already flows to " + PipeFlow.ACCEPTOR.get().name().toLowerCase() + "!");
        }
        PipeFlow.ACCEPTOR.set(FlowSide.SERVER);
        this.listeners = new ArrayList<IFlowListener>();
        this.prepared = false;
        this.started = true;
        this.closed = false;
        PipeServer.upnp.setup();
        try {
            PipeServer.upnp.discover();
        }
        catch (final IOException | SAXException | ParserConfigurationException e) {
            e.printStackTrace();
        }
    }
    
    public List<IFlowListener> getListeners() {
        return this.listeners;
    }
    
    public void addListener(final IFlowListener l) {
        this.listeners.add(l);
    }
    
    public String getChannel() {
        return this.channel;
    }
    
    public int getPort() {
        return this.port;
    }
    
    public boolean isClosed() {
        return this.closed;
    }
    
    public boolean isPrepared() {
        return this.prepared;
    }
    
    public boolean isStarted() {
        return this.started;
    }
    
    public PipeServer prepare() {
        if (this.prepared) {
            throw new IllegalStateException("Cannot prepare prepared pipe server!");
        }
        try {
            this.res = PipeServer.upnp.attune(EnumProtocol.TCP, this.port, this.port, "Endie's PipeLib Server");
        }
        catch (final IOException | SAXException e1) {
            e1.printStackTrace();
        }
        try {
            this.server = new ServerSocket(this.port, 150);
        }
        catch (final IOException e2) {
            throw new RuntimeException("Unable to prepare pipe server!", e2);
        }
        this.prepared = true;
        return this;
    }
    
    public void start() {
        if (!this.prepared) {
            throw new IllegalStateException("Cannot start unprepared pipe server!");
        }
        this.started = true;
        try {
            this.server.setSoTimeout(1000);
        }
        catch (final SocketException e) {
            e.printStackTrace();
        }
        while (!this.closed) {
            try {
                this.process(this.server.accept());
            }
            catch (final SocketTimeoutException ex) {}
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
        System.out.println("Pipe server closed.");
    }
    
    private void process(final Socket s) throws IOException {
        final DataInputStream i = new DataInputStream(s.getInputStream());
        final DataOutputStream o = new DataOutputStream(s.getOutputStream());
        final int heap = i.readInt();
        if (heap > 1000000) {
            return;
        }
        byte[] data = new byte[heap];
        i.read(data);
        final PipeFlow flow = new PipeFlow().deserialize(data);
        if (flow == null || (flow.event != null && flow.event.equals("Channel"))) {
            final String rem = new String(flow.data);
            if (flow == null || !rem.equals(this.getChannel())) {
                o.writeBoolean(false);
                o.flush();
                i.close();
                o.close();
                s.close();
                return;
            }
            o.writeBoolean(true);
            o.flush();
            final List<PipeFlow> ps = new ArrayList<PipeFlow>();
            for (short packets = i.readShort(), f = 0; f < packets; ++f) {
                data = new byte[i.readInt()];
                i.read(data);
                ps.addAll(new PipeFlow().deserialize(data).perform(this.getListeners()));
            }
            o.writeShort(ps.size());
            for (short f = 0; f < ps.size(); ++f) {
                final PipeFlow p = ps.get(f);
                data = p.serialize();
                o.writeInt(data.length);
                o.write(data);
            }
            o.flush();
            i.close();
            o.close();
            s.close();
        }
    }
    
    public PipeServer link(final String channel, final int port) {
        return this.link(channel).link(port);
    }
    
    public PipeServer link(final int port) {
        if (this.prepared) {
            throw new IllegalStateException("Cannot set endpoint port to prepared pipe server!");
        }
        this.port = port;
        return this;
    }
    
    public PipeServer link(final String channel) {
        if (this.prepared) {
            throw new IllegalStateException("Cannot set channel to prepared pipe server!");
        }
        this.channel = channel;
        return this;
    }
    
    @Override
    public void close() {
        if (!this.prepared) {
            throw new IllegalStateException("Cannot close unprepared pipe server!");
        }
        PipeFlow.ACCEPTOR.set(null);
        if (this.server != null) {
            try {
                this.server.close();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        if (this.res != null) {
            try {
                this.res.undo();
            }
            catch (final IOException | SAXException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    static {
        PipeServer.upnp = new WeUPnP();
    }
}
