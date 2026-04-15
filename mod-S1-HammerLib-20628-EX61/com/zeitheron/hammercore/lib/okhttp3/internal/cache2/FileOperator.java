// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.cache2;

import java.nio.channels.WritableByteChannel;
import java.io.IOException;
import java.nio.channels.ReadableByteChannel;
import com.zeitheron.hammercore.lib.okio.Buffer;
import java.nio.channels.FileChannel;

final class FileOperator
{
    private final FileChannel fileChannel;
    
    FileOperator(final FileChannel fileChannel) {
        this.fileChannel = fileChannel;
    }
    
    public void write(long pos, final Buffer source, long byteCount) throws IOException {
        if (byteCount < 0L || byteCount > source.size()) {
            throw new IndexOutOfBoundsException();
        }
        while (byteCount > 0L) {
            final long bytesWritten = this.fileChannel.transferFrom(source, pos, byteCount);
            pos += bytesWritten;
            byteCount -= bytesWritten;
        }
    }
    
    public void read(long pos, final Buffer sink, long byteCount) throws IOException {
        if (byteCount < 0L) {
            throw new IndexOutOfBoundsException();
        }
        while (byteCount > 0L) {
            final long bytesRead = this.fileChannel.transferTo(pos, byteCount, sink);
            pos += bytesRead;
            byteCount -= bytesRead;
        }
    }
}
