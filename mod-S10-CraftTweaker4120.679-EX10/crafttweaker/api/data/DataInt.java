// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Map;
import java.util.List;

public class DataInt implements IData
{
    private final int value;
    
    public DataInt(final int value) {
        this.value = value;
    }
    
    @Override
    public boolean asBool() {
        return this.value == 1;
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
        return this.value;
    }
    
    @Override
    public long asLong() {
        return this.value;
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
        return Integer.toString(this.value);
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
        throw new RuntimeException("An int is not indexable");
    }
    
    @Override
    public void setAt(final int i, final IData value) {
        throw new RuntimeException("An int is not indexable");
    }
    
    @Override
    public IData memberGet(final String name) {
        throw new RuntimeException("An int is not indexable");
    }
    
    @Override
    public void memberSet(final String name, final IData data) {
        throw new RuntimeException("An int is not indexable");
    }
    
    @Override
    public int length() {
        return 0;
    }
    
    @Override
    public boolean contains(final IData data) {
        return data.asInt() == this.value;
    }
    
    @Override
    public boolean equals(final IData data) {
        return this.value == data.asInt();
    }
    
    @Override
    public int compareTo(final IData data) {
        return Integer.compare(this.value, data.asInt());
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
        return converter.fromInt(this.value);
    }
    
    @Override
    public IData add(final IData other) {
        return new DataInt(this.value + other.asInt());
    }
    
    @Override
    public IData sub(final IData other) {
        return new DataInt(this.value - other.asInt());
    }
    
    @Override
    public IData mul(final IData other) {
        return new DataInt(this.value * other.asInt());
    }
    
    @Override
    public IData div(final IData other) {
        return new DataInt(this.value / other.asInt());
    }
    
    @Override
    public IData mod(final IData other) {
        return new DataInt(this.value % other.asInt());
    }
    
    @Override
    public IData and(final IData other) {
        return new DataInt(this.value & other.asInt());
    }
    
    @Override
    public IData or(final IData other) {
        return new DataInt(this.value | other.asInt());
    }
    
    @Override
    public IData xor(final IData other) {
        return new DataInt(this.value ^ other.asInt());
    }
    
    @Override
    public IData neg() {
        return new DataInt(-this.value);
    }
    
    @Override
    public IData not() {
        return new DataInt(~this.value);
    }
    
    @Override
    public String toString() {
        return this.asString();
    }
}
