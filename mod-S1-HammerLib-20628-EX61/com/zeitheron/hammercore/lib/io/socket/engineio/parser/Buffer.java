// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.parser;

import java.nio.ByteBuffer;

class Buffer
{
    private Buffer() {
    }
    
    public static byte[] concat(final byte[][] list) {
        int length = 0;
        for (final byte[] buf : list) {
            length += buf.length;
        }
        return concat(list, length);
    }
    
    public static byte[] concat(final byte[][] list, final int length) {
        if (list.length == 0) {
            return new byte[0];
        }
        if (list.length == 1) {
            return list[0];
        }
        final ByteBuffer buffer = ByteBuffer.allocate(length);
        for (final byte[] buf : list) {
            buffer.put(buf);
        }
        return buffer.array();
    }
}
