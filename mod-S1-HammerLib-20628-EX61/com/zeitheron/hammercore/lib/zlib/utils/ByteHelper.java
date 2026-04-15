// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.DataInputStream;
import java.util.List;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

public class ByteHelper
{
    public static byte[][] divide(final int max, final byte[] data) {
        final List<byte[]> ld = new ArrayList<byte[]>();
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        for (final byte element : data) {
            baos.write(element);
            if (baos.size() >= max) {
                ld.add(wrapAndReset(baos));
            }
        }
        if (baos.size() >= 0) {
            ld.add(wrapAndReset(baos));
        }
        return ld.toArray(new byte[ld.size()][]);
    }
    
    public static byte[] wrapAndReset(final ByteArrayOutputStream baos) {
        final byte[] da = baos.toByteArray().clone();
        baos.reset();
        return da;
    }
    
    public static byte[] read(final DataInputStream in) throws IOException {
        final byte[] data = new byte[in.readInt()];
        in.readFully(data, 0, data.length);
        return data;
    }
    
    public static void write(final DataOutputStream out, final byte[] data) throws IOException {
        out.writeInt(data.length);
        out.write(data);
    }
}
