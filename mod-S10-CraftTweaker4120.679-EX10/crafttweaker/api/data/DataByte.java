// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Map;
import java.util.List;

public class DataByte implements IData
{
    private final byte value;
    
    public DataByte(final byte value) {
        this.value = value;
    }
    
    @Override
    public boolean asBool() {
        return this.value == 1;
    }
    
    @Override
    public byte asByte() {
        return this.value;
    }
    
    @Override
    public short asShort() {
        return this.value;
    }
    
    @Override
    public int asInt() {
        return this.value;
    }
    
    @Override
    public long asLong() {
        return this.value;
    }
    
    @Override
    public float asFloat() {
        return this.value;
    }
    
    @Override
    public double asDouble() {
        return this.value;
    }
    
    @Override
    public String asString() {
        return Byte.toString(this.value);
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
        throw new UnsupportedOperationException("A byte is not indexable");
    }
    
    @Override
    public void setAt(final int i, final IData value) {
        throw new UnsupportedOperationException("A byte is not indexable");
    }
    
    @Override
    public IData memberGet(final String name) {
        throw new UnsupportedOperationException("A byte is not indexable");
    }
    
    @Override
    public void memberSet(final String name, final IData data) {
        throw new UnsupportedOperationException("A byte is not indexable");
    }
    
    @Override
    public int length() {
        return 0;
    }
    
    @Override
    public boolean contains(final IData data) {
        return data.asByte() == this.value;
    }
    
    @Override
    public boolean equals(final IData data) {
        return this.value == data.asByte();
    }
    
    @Override
    public int compareTo(final IData data) {
        return Byte.compare(this.value, data.asByte());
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
        return converter.fromByte(this.value);
    }
    
    @Override
    public IData add(final IData other) {
        return new DataByte((byte)(this.value + other.asByte()));
    }
    
    @Override
    public IData sub(final IData other) {
        return new DataByte((byte)(this.value - other.asByte()));
    }
    
    @Override
    public IData mul(final IData other) {
        return new DataByte((byte)(this.value * other.asByte()));
    }
    
    @Override
    public IData div(final IData other) {
        return new DataByte((byte)(this.value / other.asByte()));
    }
    
    @Override
    public IData mod(final IData other) {
        return new DataByte((byte)(this.value % other.asByte()));
    }
    
    @Override
    public IData and(final IData other) {
        return new DataByte((byte)(this.value & other.asByte()));
    }
    
    @Override
    public IData or(final IData other) {
        return new DataByte((byte)(this.value | other.asByte()));
    }
    
    @Override
    public IData xor(final IData other) {
        return new DataByte((byte)(this.value ^ other.asByte()));
    }
    
    @Override
    public IData neg() {
        return new DataByte((byte)(-this.value));
    }
    
    @Override
    public IData not() {
        return new DataByte((byte)~this.value);
    }
    
    @Override
    public String toString() {
        return this.asString() + " as byte";
    }
}
