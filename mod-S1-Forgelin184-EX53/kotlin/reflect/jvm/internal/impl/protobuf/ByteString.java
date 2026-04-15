// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import java.io.UnsupportedEncodingException;

public abstract class ByteString implements Iterable<Byte>
{
    public static final ByteString EMPTY;
    
    ByteString() {
    }
    
    @Override
    public abstract ByteIterator iterator();
    
    public abstract int size();
    
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    public static ByteString copyFrom(final byte[] bytes, final int offset, final int size) {
        final byte[] copy = new byte[size];
        System.arraycopy(bytes, offset, copy, 0, size);
        return new LiteralByteString(copy);
    }
    
    public static ByteString copyFrom(final byte[] bytes) {
        return copyFrom(bytes, 0, bytes.length);
    }
    
    public static ByteString copyFromUtf8(final String text) {
        try {
            return new LiteralByteString(text.getBytes("UTF-8"));
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }
    
    public ByteString concat(final ByteString other) {
        final int thisSize = this.size();
        final int otherSize = other.size();
        if (thisSize + (long)otherSize >= 2147483647L) {
            throw new IllegalArgumentException(new StringBuilder(53).append("ByteString would be too long: ").append(thisSize).append("+").append(otherSize).toString());
        }
        return RopeByteString.concatenate(this, other);
    }
    
    public static ByteString copyFrom(final Iterable<ByteString> byteStrings) {
        Collection<ByteString> collection;
        if (!(byteStrings instanceof Collection)) {
            collection = new ArrayList<ByteString>();
            for (final ByteString byteString : byteStrings) {
                collection.add(byteString);
            }
        }
        else {
            collection = (Collection)byteStrings;
        }
        ByteString result;
        if (collection.isEmpty()) {
            result = ByteString.EMPTY;
        }
        else {
            result = balancedConcat(collection.iterator(), collection.size());
        }
        return result;
    }
    
    private static ByteString balancedConcat(final Iterator<ByteString> iterator, final int length) {
        assert length >= 1;
        ByteString result;
        if (length == 1) {
            result = iterator.next();
        }
        else {
            final int halfLength = length >>> 1;
            final ByteString left = balancedConcat(iterator, halfLength);
            final ByteString right = balancedConcat(iterator, length - halfLength);
            result = left.concat(right);
        }
        return result;
    }
    
    public void copyTo(final byte[] target, final int sourceOffset, final int targetOffset, final int numberToCopy) {
        if (sourceOffset < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(30).append("Source offset < 0: ").append(sourceOffset).toString());
        }
        if (targetOffset < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(30).append("Target offset < 0: ").append(targetOffset).toString());
        }
        if (numberToCopy < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(23).append("Length < 0: ").append(numberToCopy).toString());
        }
        if (sourceOffset + numberToCopy > this.size()) {
            throw new IndexOutOfBoundsException(new StringBuilder(34).append("Source end offset < 0: ").append(sourceOffset + numberToCopy).toString());
        }
        if (targetOffset + numberToCopy > target.length) {
            throw new IndexOutOfBoundsException(new StringBuilder(34).append("Target end offset < 0: ").append(targetOffset + numberToCopy).toString());
        }
        if (numberToCopy > 0) {
            this.copyToInternal(target, sourceOffset, targetOffset, numberToCopy);
        }
    }
    
    protected abstract void copyToInternal(final byte[] p0, final int p1, final int p2, final int p3);
    
    public byte[] toByteArray() {
        final int size = this.size();
        if (size == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
        }
        final byte[] result = new byte[size];
        this.copyToInternal(result, 0, 0, size);
        return result;
    }
    
    void writeTo(final OutputStream out, final int sourceOffset, final int numberToWrite) throws IOException {
        if (sourceOffset < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(30).append("Source offset < 0: ").append(sourceOffset).toString());
        }
        if (numberToWrite < 0) {
            throw new IndexOutOfBoundsException(new StringBuilder(23).append("Length < 0: ").append(numberToWrite).toString());
        }
        if (sourceOffset + numberToWrite > this.size()) {
            throw new IndexOutOfBoundsException(new StringBuilder(39).append("Source end offset exceeded: ").append(sourceOffset + numberToWrite).toString());
        }
        if (numberToWrite > 0) {
            this.writeToInternal(out, sourceOffset, numberToWrite);
        }
    }
    
    abstract void writeToInternal(final OutputStream p0, final int p1, final int p2) throws IOException;
    
    public abstract String toString(final String p0) throws UnsupportedEncodingException;
    
    public String toStringUtf8() {
        try {
            return this.toString("UTF-8");
        }
        catch (final UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }
    
    public abstract boolean isValidUtf8();
    
    protected abstract int partialIsValidUtf8(final int p0, final int p1, final int p2);
    
    public abstract CodedInputStream newCodedInput();
    
    public static Output newOutput() {
        return new Output(128);
    }
    
    protected abstract int getTreeDepth();
    
    protected abstract boolean isBalanced();
    
    protected abstract int peekCachedHashCode();
    
    protected abstract int partialHash(final int p0, final int p1, final int p2);
    
    @Override
    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
    }
    
    static {
        EMPTY = new LiteralByteString(new byte[0]);
    }
    
    public static final class Output extends OutputStream
    {
        private static final byte[] EMPTY_BYTE_ARRAY;
        private final int initialCapacity;
        private final ArrayList<ByteString> flushedBuffers;
        private int flushedBuffersTotalBytes;
        private byte[] buffer;
        private int bufferPos;
        
        Output(final int initialCapacity) {
            if (initialCapacity < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.initialCapacity = initialCapacity;
            this.flushedBuffers = new ArrayList<ByteString>();
            this.buffer = new byte[initialCapacity];
        }
        
        @Override
        public synchronized void write(final int b) {
            if (this.bufferPos == this.buffer.length) {
                this.flushFullBuffer(1);
            }
            this.buffer[this.bufferPos++] = (byte)b;
        }
        
        @Override
        public synchronized void write(final byte[] b, int offset, int length) {
            if (length <= this.buffer.length - this.bufferPos) {
                System.arraycopy(b, offset, this.buffer, this.bufferPos, length);
                this.bufferPos += length;
            }
            else {
                final int copySize = this.buffer.length - this.bufferPos;
                System.arraycopy(b, offset, this.buffer, this.bufferPos, copySize);
                offset += copySize;
                length -= copySize;
                this.flushFullBuffer(length);
                System.arraycopy(b, offset, this.buffer, 0, length);
                this.bufferPos = length;
            }
        }
        
        public synchronized ByteString toByteString() {
            this.flushLastBuffer();
            return ByteString.copyFrom(this.flushedBuffers);
        }
        
        private byte[] copyArray(final byte[] buffer, final int length) {
            final byte[] result = new byte[length];
            System.arraycopy(buffer, 0, result, 0, Math.min(buffer.length, length));
            return result;
        }
        
        public synchronized int size() {
            return this.flushedBuffersTotalBytes + this.bufferPos;
        }
        
        @Override
        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
        }
        
        private void flushFullBuffer(final int minSize) {
            this.flushedBuffers.add(new LiteralByteString(this.buffer));
            this.flushedBuffersTotalBytes += this.buffer.length;
            final int newSize = Math.max(this.initialCapacity, Math.max(minSize, this.flushedBuffersTotalBytes >>> 1));
            this.buffer = new byte[newSize];
            this.bufferPos = 0;
        }
        
        private void flushLastBuffer() {
            if (this.bufferPos < this.buffer.length) {
                if (this.bufferPos > 0) {
                    final byte[] bufferCopy = this.copyArray(this.buffer, this.bufferPos);
                    this.flushedBuffers.add(new LiteralByteString(bufferCopy));
                }
            }
            else {
                this.flushedBuffers.add(new LiteralByteString(this.buffer));
                this.buffer = Output.EMPTY_BYTE_ARRAY;
            }
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
        }
        
        static {
            EMPTY_BYTE_ARRAY = new byte[0];
        }
    }
    
    public interface ByteIterator extends Iterator<Byte>
    {
        byte nextByte();
    }
}
