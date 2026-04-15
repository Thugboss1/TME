// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.NoSuchElementException;
import java.util.Iterator;

class BoundedByteString extends LiteralByteString
{
    private final int bytesOffset;
    private final int bytesLength;
    
    BoundedByteString(final byte[] bytes, final int offset, final int length) {
        super(bytes);
        if (offset < 0) {
            throw new IllegalArgumentException(new StringBuilder(29).append("Offset too small: ").append(offset).toString());
        }
        if (length < 0) {
            throw new IllegalArgumentException(new StringBuilder(29).append("Length too small: ").append(offset).toString());
        }
        if (offset + (long)length > bytes.length) {
            throw new IllegalArgumentException(new StringBuilder(48).append("Offset+Length too large: ").append(offset).append("+").append(length).toString());
        }
        this.bytesOffset = offset;
        this.bytesLength = length;
    }
    
    @Override
    public byte byteAt(final int index) {
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException(new StringBuilder(28).append("Index too small: ").append(index).toString());
        }
        if (index >= this.size()) {
            throw new ArrayIndexOutOfBoundsException(new StringBuilder(41).append("Index too large: ").append(index).append(", ").append(this.size()).toString());
        }
        return this.bytes[this.bytesOffset + index];
    }
    
    @Override
    public int size() {
        return this.bytesLength;
    }
    
    @Override
    protected int getOffsetIntoBytes() {
        return this.bytesOffset;
    }
    
    @Override
    protected void copyToInternal(final byte[] target, final int sourceOffset, final int targetOffset, final int numberToCopy) {
        System.arraycopy(this.bytes, this.getOffsetIntoBytes() + sourceOffset, target, targetOffset, numberToCopy);
    }
    
    @Override
    public ByteIterator iterator() {
        return new BoundedByteIterator();
    }
    
    private class BoundedByteIterator implements ByteIterator
    {
        private int position;
        private final int limit;
        
        private BoundedByteIterator() {
            this.position = BoundedByteString.this.getOffsetIntoBytes();
            this.limit = this.position + BoundedByteString.this.size();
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
            if (this.position >= this.limit) {
                throw new NoSuchElementException();
            }
            return BoundedByteString.this.bytes[this.position++];
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
