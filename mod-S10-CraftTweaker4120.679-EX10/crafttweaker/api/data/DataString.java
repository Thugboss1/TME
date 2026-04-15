// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Collections;
import java.util.Map;
import java.util.List;
import crafttweaker.CraftTweakerAPI;

public class DataString implements IData
{
    private final String value;
    
    public DataString(final String value) {
        this.value = value;
    }
    
    @Override
    public boolean asBool() {
        return Boolean.parseBoolean(this.value);
    }
    
    @Override
    public byte asByte() {
        try {
            return Byte.parseByte(this.value);
        }
        catch (final NumberFormatException ignored) {
            CraftTweakerAPI.logError("DataString " + this.value + " cannot be parsed to Byte, substituting 0!");
            return 0;
        }
    }
    
    @Override
    public short asShort() {
        try {
            return Short.parseShort(this.value);
        }
        catch (final NumberFormatException ignored) {
            CraftTweakerAPI.logError("DataString " + this.value + " cannot be parsed to Short, substituting 0!");
            return 0;
        }
    }
    
    @Override
    public int asInt() {
        try {
            return Integer.parseInt(this.value);
        }
        catch (final NumberFormatException ignored) {
            CraftTweakerAPI.logError("DataString " + this.value + " cannot be parsed to Int, substituting 0!");
            return 0;
        }
    }
    
    @Override
    public long asLong() {
        try {
            return Long.parseLong(this.value);
        }
        catch (final NumberFormatException ignored) {
            CraftTweakerAPI.logError("DataString " + this.value + " cannot be parsed to Long, substituting 0!");
            return 0L;
        }
    }
    
    @Override
    public float asFloat() {
        try {
            return Float.parseFloat(this.value);
        }
        catch (final NumberFormatException ignored) {
            CraftTweakerAPI.logError("DataString " + this.value + " cannot be parsed to Float, substituting 0!");
            return 0.0f;
        }
    }
    
    @Override
    public double asDouble() {
        try {
            return Double.parseDouble(this.value);
        }
        catch (final NumberFormatException ignored) {
            CraftTweakerAPI.logError("DataString " + this.value + " cannot be parsed to Double, substituting 0!");
            return 0.0;
        }
    }
    
    @Override
    public String asString() {
        return this.value;
    }
    
    @Override
    public List<IData> asList() {
        return null;
    }
    
    @Override
    public Map<String, IData> asMap() {
        return (Map<String, IData>)Collections.singletonMap(this.value, this);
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
        return new DataString(this.value.substring(i, i + 1));
    }
    
    @Override
    public void setAt(final int i, final IData value) {
        throw new UnsupportedOperationException("Strings are immutable");
    }
    
    @Override
    public IData memberGet(final String name) {
        if (name.equals("length")) {
            return new DataInt(this.value.length());
        }
        throw new UnsupportedOperationException("no such member: " + name);
    }
    
    @Override
    public void memberSet(final String name, final IData data) {
        throw new UnsupportedOperationException("Strings are immutable");
    }
    
    @Override
    public int length() {
        return this.value.length();
    }
    
    @Override
    public boolean contains(final IData data) {
        return data.asString().equals(this.value);
    }
    
    @Override
    public boolean equals(final IData data) {
        return this.value.equals(data.asString());
    }
    
    @Override
    public int compareTo(final IData data) {
        return this.value.compareTo(data.asString());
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
        return converter.fromString(this.value);
    }
    
    @Override
    public IData add(final IData other) {
        return new DataString(this.value + other.asString());
    }
    
    @Override
    public IData sub(final IData other) {
        throw new UnsupportedOperationException("Cannot subtract from a string");
    }
    
    @Override
    public IData mul(final IData other) {
        throw new UnsupportedOperationException("Cannot multiply a string");
    }
    
    @Override
    public IData div(final IData other) {
        throw new UnsupportedOperationException("Cannot divide a string");
    }
    
    @Override
    public IData mod(final IData other) {
        throw new UnsupportedOperationException("Cannot perform modulo on a string");
    }
    
    @Override
    public IData and(final IData other) {
        throw new UnsupportedOperationException("Cannot perform bitwise arithmetic on a string");
    }
    
    @Override
    public IData or(final IData other) {
        throw new UnsupportedOperationException("Cannot perform bitwise arithmetic on a string");
    }
    
    @Override
    public IData xor(final IData other) {
        throw new UnsupportedOperationException("Cannot perform bitwise arithmetic on a string");
    }
    
    @Override
    public IData neg() {
        throw new UnsupportedOperationException("Cannot negate a string");
    }
    
    @Override
    public IData not() {
        throw new UnsupportedOperationException("Cannot perform bitwise arithmetic on a string");
    }
    
    @Override
    public String toString() {
        return quoteAndEscape(this.value);
    }
    
    public static String quoteAndEscape(final String p_193588_0_) {
        final StringBuilder stringbuilder = new StringBuilder("\"");
        for (int i = 0; i < p_193588_0_.length(); ++i) {
            final char c0 = p_193588_0_.charAt(i);
            if (c0 == '\\' || c0 == '\"') {
                stringbuilder.append('\\');
            }
            stringbuilder.append(c0);
        }
        return stringbuilder.append('\"').toString();
    }
}
