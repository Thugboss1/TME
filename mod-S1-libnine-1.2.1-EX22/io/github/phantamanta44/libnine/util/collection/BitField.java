// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.collection;

public class BitField
{
    private final int length;
    private final byte[] field;
    
    public BitField(final int length) {
        this.length = length;
        this.field = new byte[(int)Math.ceil(length / 8.0f)];
    }
    
    public byte[] getBackingByteArray() {
        return this.field;
    }
    
    public boolean get(final int index) {
        this.checkIndex(index);
        return (this.field[index / 8] & 1 << index % 8) != 0x0;
    }
    
    public void set(final int index, final boolean value) {
        this.checkIndex(index);
        if (value) {
            final byte[] field = this.field;
            final int n = index / 8;
            field[n] |= (byte)(1 << index % 8);
        }
        else {
            final byte[] field2 = this.field;
            final int n2 = index / 8;
            field2[n2] &= (byte)~(1 << index % 8);
        }
    }
    
    public void flip(final int index) {
        this.checkIndex(index);
        final byte[] field = this.field;
        final int n = index / 8;
        field[n] ^= (byte)(1 << index % 8);
    }
    
    private void checkIndex(final int index) {
        if (index < 0 || index >= this.length) {
            throw new IndexOutOfBoundsException(String.format("Index %d outside bitfield length of %d!", index, this.length));
        }
    }
}
