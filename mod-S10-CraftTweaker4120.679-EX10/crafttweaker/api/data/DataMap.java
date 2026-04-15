// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

public class DataMap implements IData
{
    public static final DataMap EMPTY;
    private final Map<String, IData> data;
    private final boolean immutable;
    
    public DataMap(final Map<String, IData> data, final boolean immutable) {
        this.data = data;
        this.immutable = immutable;
    }
    
    @Override
    public IData add(final IData other) {
        final Map<String, IData> result = new HashMap<String, IData>();
        final Map<String, IData> otherMap = other.asMap();
        for (final Map.Entry<String, IData> entry : this.data.entrySet()) {
            result.put(entry.getKey(), entry.getValue());
        }
        for (final Map.Entry<String, IData> entry : otherMap.entrySet()) {
            if (result.containsKey(entry.getKey()) && entry.getValue() instanceof DataMap && result.get(entry.getKey()) instanceof DataMap) {
                result.put(entry.getKey(), result.get(entry.getKey()).add(entry.getValue()));
            }
            else if (result.containsKey(entry.getKey()) && entry.getValue() instanceof DataList && result.get(entry.getKey()) instanceof DataList) {
                result.put(entry.getKey(), result.get(entry.getKey()).add(entry.getValue()));
            }
            else {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return new DataMap(result, this.immutable);
    }
    
    @Override
    public IData sub(final IData other) {
        final Map<String, IData> result = new HashMap<String, IData>();
        final Map<String, IData> otherMap = other.asMap();
        for (final Map.Entry<String, IData> entry : this.data.entrySet()) {
            result.put(entry.getKey(), entry.getValue());
        }
        for (final Map.Entry<String, IData> entry : otherMap.entrySet()) {
            if (entry.getValue() instanceof DataMap && result.get(entry.getKey()) instanceof DataMap) {
                result.put(entry.getKey(), result.get(entry.getKey()).sub(entry.getValue()));
            }
            else {
                result.remove(entry.getKey());
            }
        }
        return new DataMap(result, this.immutable);
    }
    
    @Override
    public IData mul(final IData other) {
        throw new UnsupportedOperationException("Cannot multiply maps");
    }
    
    @Override
    public IData div(final IData other) {
        throw new UnsupportedOperationException("Cannot divide maps");
    }
    
    @Override
    public IData mod(final IData other) {
        throw new UnsupportedOperationException("Cannot perform modulo with maps");
    }
    
    @Override
    public IData and(final IData other) {
        throw new UnsupportedOperationException("Maps do not support bitwise operations");
    }
    
    @Override
    public IData or(final IData other) {
        throw new UnsupportedOperationException("Maps do not support bitwise operations");
    }
    
    @Override
    public IData xor(final IData other) {
        throw new UnsupportedOperationException("Maps do not support bitwise operations");
    }
    
    @Override
    public IData neg() {
        throw new UnsupportedOperationException("Cannot negate maps.");
    }
    
    @Override
    public IData not() {
        throw new UnsupportedOperationException("Maps do not support bitwise operations");
    }
    
    @Override
    public boolean asBool() {
        throw new UnsupportedOperationException("Cannot cast map to bool");
    }
    
    @Override
    public byte asByte() {
        throw new UnsupportedOperationException("Cannot cast map to byte");
    }
    
    @Override
    public short asShort() {
        throw new UnsupportedOperationException("Cannot cast map to short");
    }
    
    @Override
    public int asInt() {
        throw new UnsupportedOperationException("Cannot cast map to int");
    }
    
    @Override
    public long asLong() {
        throw new UnsupportedOperationException("Cannot cast map to long");
    }
    
    @Override
    public float asFloat() {
        throw new UnsupportedOperationException("Cannot cast map to float");
    }
    
    @Override
    public double asDouble() {
        throw new UnsupportedOperationException("Cannot cast map to double");
    }
    
    @Override
    public String asString() {
        final StringBuilder result = new StringBuilder();
        result.append('{');
        boolean first = true;
        for (final Map.Entry<String, IData> entry : this.data.entrySet()) {
            if (first) {
                first = false;
            }
            else {
                result.append(", ");
            }
            if (this.isValidIdentifier(entry.getKey())) {
                result.append(entry.getKey());
            }
            else {
                result.append("\"").append(entry.getKey()).append("\"");
            }
            result.append(": ");
            result.append(entry.getValue().toString());
        }
        result.append('}');
        return result.toString();
    }
    
    @Override
    public List<IData> asList() {
        return null;
    }
    
    @Override
    public Map<String, IData> asMap() {
        if (this.immutable) {
            return Collections.unmodifiableMap((Map<? extends String, ? extends IData>)this.data);
        }
        return this.data;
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
        return this.memberGet(Integer.toString(i));
    }
    
    @Override
    public void setAt(final int i, final IData value) {
        this.memberSet(Integer.toString(i), value);
    }
    
    @Override
    public IData memberGet(final String name) {
        return this.data.get(name);
    }
    
    @Override
    public void memberSet(final String name, final IData data) {
        if (this.immutable) {
            throw new UnsupportedOperationException("this map is not modifiable");
        }
        this.data.put(name, data);
    }
    
    @Override
    public int length() {
        return this.data.size();
    }
    
    @Override
    public boolean contains(final IData data) {
        if (data instanceof DataString) {
            return this.data.containsKey(data.asString());
        }
        final Map<String, IData> dataMap = data.asMap();
        if (dataMap == null) {
            return false;
        }
        for (final Map.Entry<String, IData> dataEntry : dataMap.entrySet()) {
            if (!this.data.containsKey(dataEntry.getKey())) {
                return false;
            }
            if (!this.data.get(dataEntry.getKey()).contains(dataEntry.getValue())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int compareTo(final IData data) {
        throw new UnsupportedOperationException("Cannot compare maps");
    }
    
    @Override
    public boolean equals(final IData data) {
        if (this == data) {
            return true;
        }
        final Map<String, IData> dataMap = data.asMap();
        if (dataMap.size() != this.data.size()) {
            return false;
        }
        for (final Map.Entry<String, IData> dataEntry : this.data.entrySet()) {
            if (!dataMap.containsKey(dataEntry.getKey())) {
                return false;
            }
            if (!dataMap.get(dataEntry.getKey()).equals(dataEntry.getValue())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public IData immutable() {
        if (this.immutable) {
            return this;
        }
        final Map<String, IData> result = new HashMap<String, IData>();
        for (final Map.Entry<String, IData> entry : this.data.entrySet()) {
            result.put(entry.getKey(), entry.getValue().immutable());
        }
        return new DataMap(result, true);
    }
    
    @Override
    public IData update(IData data) {
        if (this.immutable) {
            data = data.immutable();
        }
        final Map<String, IData> result = new HashMap<String, IData>();
        for (final Map.Entry<String, IData> entry : this.data.entrySet()) {
            result.put(entry.getKey(), entry.getValue());
        }
        for (final Map.Entry<String, IData> entry : data.asMap().entrySet()) {
            result.put(entry.getKey(), entry.getValue());
        }
        return new DataMap(result, this.immutable);
    }
    
    @Override
    public <T> T convert(final IDataConverter<T> converter) {
        return converter.fromMap(this.data);
    }
    
    @Override
    public String toString() {
        return this.asString();
    }
    
    private boolean isValidIdentifier(final String str) {
        if (!Character.isJavaIdentifierStart(str.charAt(0))) {
            return false;
        }
        for (int i = 1; i < str.length(); ++i) {
            if (!Character.isJavaIdentifierPart(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    static {
        EMPTY = new DataMap(new HashMap<String, IData>(), true);
    }
}
