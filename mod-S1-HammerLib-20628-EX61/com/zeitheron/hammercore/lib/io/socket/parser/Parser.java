// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.parser;

public interface Parser
{
    public static final int CONNECT = 0;
    public static final int DISCONNECT = 1;
    public static final int EVENT = 2;
    public static final int ACK = 3;
    public static final int ERROR = 4;
    public static final int BINARY_EVENT = 5;
    public static final int BINARY_ACK = 6;
    public static final int protocol = 4;
    public static final String[] types = { "CONNECT", "DISCONNECT", "EVENT", "ACK", "ERROR", "BINARY_EVENT", "BINARY_ACK" };
    
    public interface Decoder
    {
        void add(final String p0);
        
        void add(final byte[] p0);
        
        void destroy();
        
        void onDecoded(final Callback p0);
        
        public interface Callback
        {
            void call(final Packet p0);
        }
    }
    
    public interface Encoder
    {
        void encode(final Packet p0, final Callback p1);
        
        public interface Callback
        {
            void call(final Object[] p0);
        }
    }
}
