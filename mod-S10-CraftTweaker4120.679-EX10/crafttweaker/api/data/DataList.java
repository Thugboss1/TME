// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Collections;
import java.util.List;

public class DataList implements IData
{
    private final List<IData> values;
    private final boolean immutable;
    
    public DataList(final List<IData> values, final boolean immutable) {
        this.values = values;
        this.immutable = immutable;
    }
    
    @Override
    public boolean asBool() {
        throw new IllegalDataException("Cannot convert a list to a bool");
    }
    
    @Override
    public byte asByte() {
        throw new IllegalDataException("Cannot convert a list to a byte");
    }
    
    @Override
    public short asShort() {
        throw new IllegalDataException("Cannot convert a list to a short");
    }
    
    @Override
    public int asInt() {
        throw new IllegalDataException("Cannot convert a list to an int");
    }
    
    @Override
    public long asLong() {
        throw new IllegalDataException("Cannot convert a list to a long");
    }
    
    @Override
    public float asFloat() {
        throw new IllegalDataException("Cannot convert a list to a float");
    }
    
    @Override
    public double asDouble() {
        throw new IllegalDataException("Cannot convert a list to a double");
    }
    
    @Override
    public List<IData> asList() {
        if (this.immutable) {
            return Collections.unmodifiableList((List<? extends IData>)this.values);
        }
        return this.values;
    }
    
    @Override
    public Map<String, IData> asMap() {
        return null;
    }
    
    @Override
    public String asString() {
        final StringBuilder output = new StringBuilder();
        output.append('[');
        boolean first = true;
        for (final IData value : this.values) {
            if (first) {
                first = false;
            }
            else {
                output.append(", ");
            }
            output.append(value.toString());
        }
        output.append(']');
        return output.toString();
    }
    
    @Override
    public byte[] asByteArray() {
        try {
            final byte[] result = new byte[this.values.size()];
            for (int i = 0; i < this.values.size(); ++i) {
                result[i] = this.values.get(i).asByte();
            }
            return result;
        }
        catch (final IllegalDataException ex) {
            return null;
        }
    }
    
    @Override
    public int[] asIntArray() {
        try {
            final int[] result = new int[this.values.size()];
            for (int i = 0; i < this.values.size(); ++i) {
                result[i] = this.values.get(i).asInt();
            }
            return result;
        }
        catch (final IllegalDataException ex) {
            return null;
        }
    }
    
    @Override
    public IData getAt(final int i) {
        return this.values.get(i);
    }
    
    @Override
    public void setAt(final int i, final IData value) {
        if (this.immutable) {
            throw new UnsupportedOperationException("this list is immutable");
        }
        this.values.set(i, value);
    }
    
    @Override
    public IData memberGet(final String name) {
        throw new UnsupportedOperationException("Lists don't have members");
    }
    
    @Override
    public void memberSet(final String name, final IData data) {
        throw new UnsupportedOperationException("Lists don't have members");
    }
    
    @Override
    public int length() {
        return this.values.size();
    }
    
    @Override
    public boolean contains(final IData data) {
        final List<IData> dataValues = data.asList();
        if (dataValues != null && this.containsList(dataValues)) {
            return true;
        }
        for (final IData value : this.values) {
            if (value.contains(data)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean containsList(final List<IData> dataValues) {
    Label_0007:
        for (final IData dataValue : dataValues) {
            for (final IData value : this.values) {
                if (value.contains(dataValue)) {
                    continue Label_0007;
                }
            }
            return false;
        }
        return true;
    }
    
    @Override
    public boolean equals(final IData data) {
        final List<IData> otherValues = data.asList();
        if (otherValues.size() != this.values.size()) {
            return false;
        }
        for (int i = 0; i < this.values.size(); ++i) {
            if (!this.values.get(i).equals(otherValues.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int compareTo(final IData data) {
        throw new UnsupportedOperationException("Cannot compare with a list");
    }
    
    @Override
    public IData immutable() {
        if (this.immutable) {
            return this;
        }
        final List<IData> copy = new ArrayList<IData>();
        for (final IData value : this.values) {
            copy.add(value.immutable());
        }
        return new DataList(copy, true);
    }
    
    @Override
    public IData update(IData data) {
        if (this.immutable) {
            data = data.immutable();
        }
        final List<IData> result = new ArrayList<IData>();
        result.addAll(this.values);
        result.addAll(data.asList());
        return new DataList(result, this.immutable);
    }
    
    @Override
    public <T> T convert(final IDataConverter<T> converter) {
        return converter.fromList(this.values);
    }
    
    @Override
    public IData add(final IData other) {
        return this.update(other);
    }
    
    @Override
    public IData sub(final IData other) {
        throw new UnsupportedOperationException("Cannot subtract from a list");
    }
    
    @Override
    public IData mul(final IData other) {
        throw new UnsupportedOperationException("Cannot multiply a list");
    }
    
    @Override
    public IData div(final IData other) {
        throw new UnsupportedOperationException("Cannot divide a list");
    }
    
    @Override
    public IData mod(final IData other) {
        throw new UnsupportedOperationException("Cannot perform modulo on a list");
    }
    
    @Override
    public IData and(final IData other) {
        throw new UnsupportedOperationException("Lists don't support bitwise operators");
    }
    
    @Override
    public IData or(final IData other) {
        throw new UnsupportedOperationException("Lists don't support bitwise operators");
    }
    
    @Override
    public IData xor(final IData other) {
        throw new UnsupportedOperationException("Lists don't support bitwise operators");
    }
    
    @Override
    public IData neg() {
        throw new UnsupportedOperationException("Cannot negate a list");
    }
    
    @Override
    public IData not() {
        throw new UnsupportedOperationException("Lists don't support bitwise operators");
    }
    
    @Override
    public String toString() {
        return this.asString();
    }
}
