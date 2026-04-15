// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class DataByteArray implements IData
{
    private final byte[] data;
    private final boolean immutable;
    
    public DataByteArray(final byte[] data, final boolean immutable) {
        this.data = data;
        this.immutable = immutable;
    }
    
    @Override
    public IData add(final IData other) {
        final byte[] otherData = other.asByteArray();
        final byte[] result = Arrays.copyOf(this.data, this.data.length + otherData.length);
        System.arraycopy(otherData, 0, result, this.data.length, otherData.length);
        return new DataByteArray(result, this.immutable);
    }
    
    @Override
    public IData sub(final IData other) {
        throw new UnsupportedOperationException("Cannot subtract from a byte array");
    }
    
    @Override
    public IData mul(final IData other) {
        throw new UnsupportedOperationException("Cannot multiply with an array");
    }
    
    @Override
    public IData div(final IData other) {
        throw new UnsupportedOperationException("Cannot divide an array");
    }
    
    @Override
    public IData mod(final IData other) {
        throw new UnsupportedOperationException("Cannot perform modulo on an array");
    }
    
    @Override
    public IData and(final IData other) {
        throw new UnsupportedOperationException("Arrays don't support bitwise operations");
    }
    
    @Override
    public IData or(final IData other) {
        throw new UnsupportedOperationException("Arrays don't support bitwise operations");
    }
    
    @Override
    public IData xor(final IData other) {
        throw new UnsupportedOperationException("Arrays don't support bitwise operations");
    }
    
    @Override
    public IData neg() {
        throw new UnsupportedOperationException("Cannot negate arrays");
    }
    
    @Override
    public IData not() {
        throw new UnsupportedOperationException("Arrays don't support bitwise operations");
    }
    
    @Override
    public boolean asBool() {
        throw new IllegalDataException("Cannot cast an array to bool");
    }
    
    @Override
    public byte asByte() {
        throw new IllegalDataException("Cannot cast an array to byte");
    }
    
    @Override
    public short asShort() {
        throw new IllegalDataException("Cannot cast an array to short");
    }
    
    @Override
    public int asInt() {
        throw new IllegalDataException("Cannot cast an array to int");
    }
    
    @Override
    public long asLong() {
        throw new IllegalDataException("Cannot cast an array to long");
    }
    
    @Override
    public float asFloat() {
        throw new IllegalDataException("Cannot cast an array to float");
    }
    
    @Override
    public double asDouble() {
        throw new IllegalDataException("Cannot cast an array to double");
    }
    
    @Override
    public String asString() {
        final StringBuilder result = new StringBuilder();
        result.append("[");
        boolean first = true;
        for (final byte value : this.data) {
            if (first) {
                first = false;
            }
            else {
                result.append(", ");
            }
            result.append(value);
        }
        result.append("] as byte[]");
        return result.toString();
    }
    
    @Override
    public List<IData> asList() {
        final List<IData> result = new ArrayList<IData>();
        for (final byte value : this.data) {
            result.add(new DataByte(value));
        }
        return result;
    }
    
    @Override
    public Map<String, IData> asMap() {
        return null;
    }
    
    @Override
    public byte[] asByteArray() {
        return this.data;
    }
    
    @Override
    public int[] asIntArray() {
        final int[] result = new int[this.data.length];
        for (int i = 0; i < result.length; ++i) {
            result[i] = this.data[i];
        }
        return result;
    }
    
    @Override
    public IData getAt(final int i) {
        return new DataByte(this.data[i]);
    }
    
    @Override
    public void setAt(final int i, final IData value) {
        if (this.immutable) {
            throw new UnsupportedOperationException("Cannot modify this byte array");
        }
        this.data[i] = value.asByte();
    }
    
    @Override
    public IData memberGet(final String name) {
        throw new UnsupportedOperationException("byte[] doesn't have members");
    }
    
    @Override
    public void memberSet(final String name, final IData data) {
        throw new UnsupportedOperationException("cannot set byte[] members");
    }
    
    @Override
    public int length() {
        return this.data.length;
    }
    
    @Override
    public boolean contains(final IData data) {
        return this.equals(data);
    }
    
    @Override
    public int compareTo(final IData data) {
        throw new UnsupportedOperationException("Cannot compare arrays");
    }
    
    @Override
    public boolean equals(final IData data) {
        return Arrays.equals(this.data, data.asByteArray());
    }
    
    @Override
    public IData immutable() {
        if (this.immutable) {
            return this;
        }
        return new DataByteArray(Arrays.copyOf(this.data, this.data.length), true);
    }
    
    @Override
    public IData update(final IData data) {
        return data;
    }
    
    @Override
    public <T> T convert(final IDataConverter<T> converter) {
        return converter.fromByteArray(this.data);
    }
    
    @Override
    public String toString() {
        return this.asString() + " as byte[]";
    }
}
