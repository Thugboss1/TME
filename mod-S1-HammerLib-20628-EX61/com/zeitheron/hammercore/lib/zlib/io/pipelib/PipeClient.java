// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io.pipelib;

import java.util.Collection;
import java.io.DataOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import com.zeitheron.hammercore.lib.zlib.json.JSONTokener;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.NetworkInterface;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import java.io.Closeable;

public class PipeClient implements AutoCloseable, Closeable
{
    public final String MAC_ADDR;
    private JSONObject server;
    public List<IFlowListener> listeners;
    private String ip;
    private int port;
    public String channel;
    
    public PipeClient(final String server, final String channel) {
        this.listeners = new ArrayList<IFlowListener>();
        if (PipeFlow.ACCEPTOR.get() != null) {
            throw new RuntimeException("This thread already flows to " + PipeFlow.ACCEPTOR.get().name().toLowerCase() + "!");
        }
        PipeFlow.ACCEPTOR.set(FlowSide.CLIENT);
        String mac = "";
        try {
            final InetAddress ip = InetAddress.getLocalHost();
            final NetworkInterface network = NetworkInterface.getByInetAddress(ip);
            final byte[] ha = network.getHardwareAddress();
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < ha.length; ++i) {
                sb.append(String.format("%02X%s", ha[i], (i < ha.length - 1) ? "-" : ""));
            }
            mac = sb.toString();
        }
        catch (final UnknownHostException e) {
            e.printStackTrace();
        }
        catch (final SocketException e2) {
            e2.printStackTrace();
        }
        this.MAC_ADDR = mac;
        this.channel = channel;
        try {
            this.server = (JSONObject)(server.startsWith("{") ? new JSONTokener(server.trim()).nextValue() : IOUtils.downloadjson(server));
            this.port = this.server.getInt("port");
            this.ip = this.server.getString("ip");
        }
        catch (final JSONException e3) {
            throw new RuntimeException("Failed to parse server info", e3);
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
    
    public String getIp() {
        return this.ip;
    }
    
    public int getPort() {
        return this.port;
    }
    
    public JSONObject getServer() {
        return this.server;
    }
    
    public void flow(final PipeFlow... flows) {
        try (final Socket s = new Socket(this.ip, this.port)) {
            this.process(s, flows);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private void process(final Socket s, final PipeFlow... flows) throws IOException {
        final DataInputStream i = new DataInputStream(s.getInputStream());
        final DataOutputStream o = new DataOutputStream(s.getOutputStream());
        final PipeFlow flow = new PipeFlow();
        flow.event = "Channel";
        flow.data = this.channel.getBytes();
        final byte[] data = flow.serialize();
        o.writeInt(data.length);
        o.write(data);
        o.flush();
        if (!i.readBoolean()) {
            throw new IOException("Channel mismatch!");
        }
        o.writeShort(flows.length);
        for (short f = 0; f < flows.length; ++f) {
            final PipeFlow p = flows[f];
            final byte[] data2 = p.serialize();
            o.writeInt(data2.length);
            o.write(data2);
        }
        final List<PipeFlow> ps = new ArrayList<PipeFlow>();
        for (short packets = i.readShort(), f2 = 0; f2 < packets; ++f2) {
            final byte[] data3 = new byte[i.readInt()];
            i.read(data3);
            ps.addAll(new PipeFlow().deserialize(data3).perform(this.getListeners()));
        }
        o.close();
        i.close();
        s.close();
        if (!ps.isEmpty()) {
            this.flow((PipeFlow[])ps.toArray(new PipeFlow[ps.size()]));
        }
    }
    
    @Override
    public void close() {
        PipeFlow.ACCEPTOR.set(null);
    }
}
