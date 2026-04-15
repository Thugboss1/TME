// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Map;
import java.util.List;

public class DataDouble implements IData
{
    private final double value;
    
    public DataDouble(final double value) {
        this.value = value;
    }
    
    @Override
    public boolean asBool() {
        return this.value == 1.0;
    }
    
    @Override
    public byte asByte() {
        return (byte)this.value;
    }
    
    @Override
    public short asShort() {
        return (short)this.value;
    }
    
    @Override
    public int asInt() {
        return (int)this.value;
    }
    
    @Override
    public long asLong() {
        return (long)this.value;
    }
    
    @Override
    public float asFloat() {
        return (float)this.value;
    }
    
    @Override
    public double asDouble() {
        return this.value;
    }
    
    @Override
    public String asString() {
        return Double.toString(this.value);
    }
    
    @Override
    public List<IData> asList() {
        return null;
    }
    
    @Override
    public Map<String, IData> asMap() {
        return null;
    }
    
    @Override
    public byte[] asByteArray() {
        return null;
    }
    
    @Override
    public int[] asIntArray() {
        return null;
    }
    
    @Override
    public IData getAt(final int i) {
        throw new UnsupportedOperationException("A double is not indexable");
    }
    
    @Override
    public void setAt(final int i, final IData value) {
        throw new UnsupportedOperationException("A double is not indexable");
    }
    
    @Override
    public IData memberGet(final String name) {
        throw new UnsupportedOperationException("A double is not indexable");
    }
    
    @Override
    public void memberSet(final String name, final IData data) {
        throw new UnsupportedOperationException("A double is not indexable");
    }
    
    @Override
    public int length() {
        return 0;
    }
    
    @Override
    public boolean contains(final IData data) {
        return data.asDouble() == this.value;
    }
    
    @Override
    public boolean equals(final IData other) {
        return this.value == other.asDouble();
    }
    
    @Override
    public int compareTo(final IData other) {
        return Double.compare(this.value, other.asDouble());
    }
    
    @Override
    public IData immutable() {
        return this;
    }
    
    @Override
    public IData update(final IData data) {
        return data;
    }
    
    @Override
    public <T> T convert(final IDataConverter<T> converter) {
        return converter.fromDouble(this.value);
    }
    
    @Override
    public IData add(final IData other) {
        return new DataDouble(this.value + other.asDouble());
    }
    
    @Override
    public IData sub(final IData other) {
        return new DataDouble(this.value - other.asDouble());
    }
    
    @Override
    public IData mul(final IData other) {
        return new DataDouble(this.value * other.asDouble());
    }
    
    @Override
    public IData div(final IData other) {
        return new DataDouble(this.value / other.asDouble());
    }
    
    @Override
    public IData mod(final IData other) {
        return new DataDouble(this.value % other.asDouble());
    }
    
    @Override
    public IData and(final IData other) {
        throw new UnsupportedOperationException("Cannot perform bitwise operations on double");
    }
    
    @Override
    public IData or(final IData other) {
        throw new UnsupportedOperationException("Cannot perform bitwise operations on double");
    }
    
    @Override
    public IData xor(final IData other) {
        throw new UnsupportedOperationException("Cannot perform bitwise operations on double");
    }
    
    @Override
    public IData neg() {
        return new DataDouble(-this.value);
    }
    
    @Override
    public IData not() {
        throw new UnsupportedOperationException("Cannot perform bitwise operations on double");
    }
    
    @Override
    public String toString() {
        return this.asString();
    }
}
