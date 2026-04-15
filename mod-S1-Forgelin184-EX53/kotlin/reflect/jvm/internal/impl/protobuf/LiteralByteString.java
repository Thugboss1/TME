// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.io.UnsupportedEncodingException;
import java.io.IOException;
import java.io.OutputStream;

class LiteralByteString extends ByteString
{
    protected final byte[] bytes;
    private int hash;
    
    LiteralByteString(final byte[] bytes) {
        this.hash = 0;
        this.bytes = bytes;
    }
    
    public byte byteAt(final int index) {
        return this.bytes[index];
    }
    
    @Override
    public int size() {
        return this.bytes.length;
    }
    
    @Override
    protected void copyToInternal(final byte[] target, final int sourceOffset, final int targetOffset, final int numberToCopy) {
        System.arraycopy(this.bytes, sourceOffset, target, targetOffset, numberToCopy);
    }
    
    @Override
    void writeToInternal(final OutputStream outputStream, final int sourceOffset, final int numberToWrite) throws IOException {
        outputStream.write(this.bytes, this.getOffsetIntoBytes() + sourceOffset, numberToWrite);
    }
    
    @Override
    public String toString(final String charsetName) throws UnsupportedEncodingException {
        return new String(this.bytes, this.getOffsetIntoBytes(), this.size(), charsetName);
    }
    
    @Override
    public boolean isValidUtf8() {
        final int offset = this.getOffsetIntoBytes();
        return Utf8.isValidUtf8(this.bytes, offset, offset + this.size());
    }
    
    @Override
    protected int partialIsValidUtf8(final int state, final int offset, final int length) {
        final int index = this.getOffsetIntoBytes() + offset;
        return Utf8.partialIsValidUtf8(state, this.bytes, index, index + length);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ByteString)) {
            return false;
        }
        if (this.size() != ((ByteString)other).size()) {
            return false;
        }
        if (this.size() == 0) {
            return true;
        }
        if (other instanceof LiteralByteString) {
            return this.equalsRange((LiteralByteString)other, 0, this.size());
        }
        if (other instanceof RopeByteString) {
            return other.equals(this);
        }
        final String value = String.valueOf(String.valueOf(other.getClass()));
        throw new IllegalArgumentException(new StringBuilder(49 + value.length()).append("Has a new type of ByteString been created? Found ").append(value).toString());
    }
    
    boolean equalsRange(final LiteralByteString other, final int offset, final int length) {
        if (length > other.size()) {
            throw new IllegalArgumentException(new StringBuilder(40).append("Length too large: ").append(length).append(this.size()).toString());
        }
        if (offset + length > other.size()) {
            throw new IllegalArgumentException(new StringBuilder(59).append("Ran off end of other: ").append(offset).append(", ").append(length).append(", ").append(other.size()).toString());
        }
        final byte[] thisBytes = this.bytes;
        final byte[] otherBytes = other.bytes;
        for (int thisLimit = this.getOffsetIntoBytes() + length, thisIndex = this.getOffsetIntoBytes(), otherIndex = other.getOffsetIntoBytes() + offset; thisIndex < thisLimit; ++thisIndex, ++otherIndex) {
            if (thisBytes[thisIndex] != otherBytes[otherIndex]) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int h = this.hash;
        if (h == 0) {
            final int size = this.size();
            h = this.partialHash(size, 0, size);
            if (h == 0) {
                h = 1;
            }
            this.hash = h;
        }
        return h;
    }
    
    @Override
    protected int peekCachedHashCode() {
        return this.hash;
    }
    
    @Override
    protected int partialHash(final int h, final int offset, final int length) {
        return hashCode(h, this.bytes, this.getOffsetIntoBytes() + offset, length);
    }
    
    static int hashCode(int h, final byte[] bytes, final int offset, final int length) {
        for (int i = offset; i < offset + length; ++i) {
            h = h * 31 + bytes[i];
        }
        return h;
    }
    
    @Override
    public CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance(this);
    }
    
    @Override
    public ByteIterator iterator() {
        return new LiteralByteIterator();
    }
    
    @Override
    protected int getTreeDepth() {
        return 0;
    }
    
    @Override
    protected boolean isBalanced() {
        return true;
    }
    
    protected int getOffsetIntoBytes() {
        return 0;
    }
    
    private class LiteralByteIterator implements ByteIterator
    {
        private int position;
        private final int limit;
        
        private LiteralByteIterator() {
            this.position = 0;
            this.limit = LiteralByteString.this.size();
        }
        
        @Override
        public boolean hasNext() {
            return this.position < this.limit;
        }
        
        @Override
        public Byte next() {
            return this.nextByte();
        }
        
        @Override
        public byte nextByte() {
            try {
                return LiteralByteString.this.bytes[this.position++];
            }
            catch (final ArrayIndexOutOfBoundsException e) {
                throw new NoSuchElementException(e.getMessage());
            }
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
