// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Map;
import java.util.List;

public class DataBool implements IData
{
    private final boolean value;
    
    public DataBool(final boolean value) {
        this.value = value;
    }
    
    @Override
    public boolean asBool() {
        return this.value;
    }
    
    @Override
    public byte asByte() {
        return (byte)(this.value ? 1 : 0);
    }
    
    @Override
    public short asShort() {
        return (short)(this.value ? 1 : 0);
    }
    
    @Override
    public int asInt() {
        return this.value ? 1 : 0;
    }
    
    @Override
    public long asLong() {
        return this.value ? 1 : 0;
    }
    
    @Override
    public float asFloat() {
        return this.value ? 1.0f : 0.0f;
    }
    
    @Override
    public double asDouble() {
        return this.value ? 1.0 : 0.0;
    }
    
    @Override
    public String asString() {
        return Boolean.toString(this.value);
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
        throw new UnsupportedOperationException("a bool is not indexable");
    }
    
    @Override
    public void setAt(final int i, final IData value) {
        throw new UnsupportedOperationException("a bool is not indexable");
    }
    
    @Override
    public IData memberGet(final String name) {
        throw new UnsupportedOperationException("a bool is not indexable");
    }
    
    @Override
    public void memberSet(final String name, final IData data) {
        throw new UnsupportedOperationException("a bool is not indexable");
    }
    
    @Override
    public int length() {
        return 0;
    }
    
    @Override
    public boolean contains(final IData data) {
        return data.asBool() == this.value;
    }
    
    @Override
    public boolean equals(final IData other) {
        return this.value == other.asBool();
    }
    
    @Override
    public int compareTo(final IData other) {
        throw new UnsupportedOperationException("Cannot compare bool values");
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
        return converter.fromBool(this.value);
    }
    
    @Override
    public IData add(final IData other) {
        throw new UnsupportedOperationException("Cannot add bool values");
    }
    
    @Override
    public IData sub(final IData other) {
        throw new UnsupportedOperationException("Cannot subtract bool values");
    }
    
    @Override
    public IData mul(final IData other) {
        throw new UnsupportedOperationException("Cannot multiply bool values");
    }
    
    @Override
    public IData div(final IData other) {
        throw new UnsupportedOperationException("Cannot divide bool values");
    }
    
    @Override
    public IData mod(final IData other) {
        throw new UnsupportedOperationException("Cannot perform modulo on bool values");
    }
    
    @Override
    public IData and(final IData other) {
        return new DataBool(this.value & other.asBool());
    }
    
    @Override
    public IData or(final IData other) {
        return new DataBool(this.value | other.asBool());
    }
    
    @Override
    public IData xor(final IData other) {
        return new DataBool(this.value ^ other.asBool());
    }
    
    @Override
    public IData neg() {
        throw new UnsupportedOperationException("Cannot negate a bool value");
    }
    
    @Override
    public IData not() {
        return new DataBool(!this.value);
    }
    
    @Override
    public String toString() {
        return this.asString();
    }
}
