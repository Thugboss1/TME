// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport;

import java.util.Arrays;
import com.zeitheron.hammercore.lib.zlib.utils.ByteHelper;
import org.apache.commons.lang3.ArrayUtils;
import java.util.UUID;

public class TransportSessionBuilder
{
    public final String sessionId;
    public Class<? extends ITransportAcceptor> acceptor;
    public byte[] data;
    
    public TransportSessionBuilder() {
        this.sessionId = UUID.randomUUID().toString();
        this.data = new byte[0];
    }
    
    public TransportSessionBuilder addData(final byte[] data) {
        this.data = ArrayUtils.addAll(this.data, data);
        return this;
    }
    
    public TransportSessionBuilder setAcceptor(final Class<? extends ITransportAcceptor> acceptor) {
        this.acceptor = acceptor;
        return this;
    }
    
    public TransportSession build() {
        return new TransportSession(this.sessionId, this.acceptor, Arrays.asList(ByteHelper.divide(16384, this.data)), null, this.data.length);
    }
}
