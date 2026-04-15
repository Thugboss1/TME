// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.structure.io;

import net.minecraft.util.math.BlockPos;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.Closeable;

public class StructureInputStream implements Closeable, AutoCloseable
{
    public final DataInputStream in;
    private boolean hasMore;
    
    public StructureInputStream(final InputStream stream) throws IOException {
        this.hasMore = false;
        this.in = new DataInputStream(new GZIPInputStream(stream));
        this.hasMore = this.in.readBoolean();
    }
    
    public StructureElement read() throws IOException {
        if (!this.in.readBoolean()) {
            return null;
        }
        final String block = this.string();
        final byte meta = this.in.readByte();
        final String nbt = this.string();
        final String[] pos = this.string().split(" ");
        this.hasMore = this.in.readBoolean();
        return new StructureElement(block, meta, nbt, new BlockPos(Integer.parseInt(pos[0]), Integer.parseInt(pos[1]), Integer.parseInt(pos[2])));
    }
    
    public boolean hasMore() {
        return this.hasMore;
    }
    
    private String string() throws IOException {
        final byte[] buf = new byte[this.in.readInt()];
        this.in.read(buf);
        return new String(buf);
    }
    
    @Override
    public void close() throws IOException {
        this.in.close();
    }
}
