// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io.pipelib;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;

public class PipeFlow
{
    public static final ThreadLocal<FlowSide> ACCEPTOR;
    public String event;
    public byte[] data;
    
    public PipeFlow(final String evt, final byte[] data) {
        this();
        this.event = evt;
        this.data = data;
    }
    
    PipeFlow() {
    }
    
    public List<PipeFlow> perform(final Collection<IFlowListener> listeners) {
        final List<PipeFlow> response = new ArrayList<PipeFlow>();
        listeners.stream().filter(l -> l != null).forEach(l -> response.add(l.onFlow(PipeFlow.ACCEPTOR.get(), this)));
        response.removeIf(l -> l == null);
        return response;
    }
    
    public byte[] serialize() {
        final byte[] evt = this.event.getBytes();
        final ByteBuffer buf = ByteBuffer.allocate(evt.length + this.data.length + 8);
        buf.putInt(evt.length);
        buf.put(evt);
        buf.putInt(this.data.length);
        buf.put(this.data);
        buf.flip();
        return buf.array();
    }
    
    public PipeFlow deserialize(final byte[] data) {
        final ByteBuffer buf = ByteBuffer.wrap(data);
        int heap = buf.getInt();
        if (heap > 1000000) {
            return this;
        }
        final byte[] evt = new byte[heap];
        buf.get(evt, 0, evt.length);
        this.event = new String(evt);
        heap = buf.getInt();
        if (heap > 1000000) {
            return this;
        }
        buf.get(this.data = new byte[heap], 0, this.data.length);
        return this;
    }
    
    static {
        ACCEPTOR = ThreadLocal.withInitial(() -> null);
    }
}
