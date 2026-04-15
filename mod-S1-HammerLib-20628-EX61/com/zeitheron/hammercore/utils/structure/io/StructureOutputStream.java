// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.structure.io;

import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.Flushable;
import java.io.Closeable;

public class StructureOutputStream implements Closeable, AutoCloseable, Flushable
{
    public final DataOutputStream out;
    
    public StructureOutputStream(final OutputStream stream) throws IOException {
        this.out = new DataOutputStream(new GZIPOutputStream(stream));
    }
    
    public void write(final StructureElement... es) throws IOException {
        for (final StructureElement e : es) {
            this.write(e);
        }
    }
    
    public void write(final StructureElement e) throws IOException {
        this.out.writeBoolean(true);
        this.out.writeBoolean(e != null);
        if (e == null) {
            return;
        }
        this.string(e.block);
        this.out.writeByte(e.meta);
        this.string((e.nbt == null) ? "" : e.nbt.toString());
        this.string(e.relativePos.func_177958_n() + " " + e.relativePos.func_177956_o() + " " + e.relativePos.func_177952_p());
    }
    
    @Override
    public void close() throws IOException {
        this.out.writeBoolean(false);
        this.out.close();
    }
    
    @Override
    public void flush() throws IOException {
        this.out.flush();
    }
    
    private void string(final String str) throws IOException {
        final byte[] bb = str.getBytes();
        this.out.writeInt(bb.length);
        this.out.write(bb);
    }
}
