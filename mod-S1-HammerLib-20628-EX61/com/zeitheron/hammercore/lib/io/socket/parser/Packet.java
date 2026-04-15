// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.parser;

public class Packet<T>
{
    public int type;
    public int id;
    public String nsp;
    public T data;
    public int attachments;
    public String query;
    
    public Packet() {
        this.type = -1;
        this.id = -1;
    }
    
    public Packet(final int type) {
        this.type = -1;
        this.id = -1;
        this.type = type;
    }
    
    public Packet(final int type, final T data) {
        this.type = -1;
        this.id = -1;
        this.type = type;
        this.data = data;
    }
}
