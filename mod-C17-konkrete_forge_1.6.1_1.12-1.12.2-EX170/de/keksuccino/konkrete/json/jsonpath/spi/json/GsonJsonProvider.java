// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.json;

import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import java.io.UnsupportedEncodingException;
import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.InputStream;
import de.keksuccino.konkrete.json.jsonpath.InvalidJsonException;
import java.math.BigInteger;
import java.math.BigDecimal;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonElement;
import com.google.gson.Gson;
import com.google.gson.JsonParser;

public class GsonJsonProvider extends AbstractJsonProvider
{
    private static final JsonParser PARSER;
    private final Gson gson;
    
    public GsonJsonProvider() {
        this(new Gson());
    }
    
    public GsonJsonProvider(final Gson gson) {
        this.gson = gson;
    }
    
    @Override
    public Object unwrap(final Object o) {
        if (o == null) {
            return null;
        }
        if (!(o instanceof JsonElement)) {
            return o;
        }
        final JsonElement e = (JsonElement)o;
        if (e.isJsonNull()) {
            return null;
        }
        if (e.isJsonPrimitive()) {
            final JsonPrimitive p = e.getAsJsonPrimitive();
            if (p.isString()) {
                return p.getAsString();
            }
            if (p.isBoolean()) {
                return p.getAsBoolean();
            }
            if (p.isNumber()) {
                return unwrapNumber(p.getAsNumber());
            }
        }
        return o;
    }
    
    private static boolean isPrimitiveNumber(final Number n) {
        return n instanceof Integer || n instanceof Float || n instanceof Double || n instanceof Long || n instanceof BigDecimal || n instanceof BigInteger;
    }
    
    private static Number unwrapNumber(final Number n) {
        Number unwrapped;
        if (!isPrimitiveNumber(n)) {
            final BigDecimal bigDecimal = new BigDecimal(n.toString());
            if (bigDecimal.scale() <= 0) {
                if (bigDecimal.abs().compareTo(new BigDecimal(Integer.MAX_VALUE)) <= 0) {
                    unwrapped = bigDecimal.intValue();
                }
                else if (bigDecimal.abs().compareTo(new BigDecimal(Long.MAX_VALUE)) <= 0) {
                    unwrapped = bigDecimal.longValue();
                }
                else {
                    unwrapped = bigDecimal;
                }
            }
            else {
                final double doubleValue = bigDecimal.doubleValue();
                if (BigDecimal.valueOf(doubleValue).compareTo(bigDecimal) != 0) {
                    unwrapped = bigDecimal;
                }
                else {
                    unwrapped = doubleValue;
                }
            }
        }
        else {
            unwrapped = n;
        }
        return unwrapped;
    }
    
    @Override
    public Object parse(final String json) throws InvalidJsonException {
        return GsonJsonProvider.PARSER.parse(json);
    }
    
    @Override
    public Object parse(final InputStream jsonStream, final String charset) throws InvalidJsonException {
        try {
            return GsonJsonProvider.PARSER.parse((Reader)new InputStreamReader(jsonStream, charset));
        }
        catch (final UnsupportedEncodingException e) {
            throw new JsonPathException(e);
        }
    }
    
    @Override
    public String toJson(final Object obj) {
        return this.gson.toJson(obj);
    }
    
    @Override
    public Object createArray() {
        return new JsonArray();
    }
    
    @Override
    public Object createMap() {
        return new JsonObject();
    }
    
    @Override
    public boolean isArray(final Object obj) {
        return obj instanceof JsonArray || obj instanceof List;
    }
    
    @Override
    public Object getArrayIndex(final Object obj, final int idx) {
        return this.toJsonArray(obj).get(idx);
    }
    
    @Override
    public void setArrayIndex(final Object array, final int index, final Object newValue) {
        if (!this.isArray(array)) {
            throw new UnsupportedOperationException();
        }
        final JsonArray arr = this.toJsonArray(array);
        if (index == arr.size()) {
            arr.add(this.createJsonElement(newValue));
        }
        else {
            arr.set(index, this.createJsonElement(newValue));
        }
    }
    
    @Override
    public Object getMapValue(final Object obj, final String key) {
        final JsonObject jsonObject = this.toJsonObject(obj);
        final Object o = jsonObject.get(key);
        if (!jsonObject.has(key)) {
            return GsonJsonProvider.UNDEFINED;
        }
        return this.unwrap(o);
    }
    
    @Override
    public void setProperty(final Object obj, final Object key, final Object value) {
        if (this.isMap(obj)) {
            this.toJsonObject(obj).add(key.toString(), this.createJsonElement(value));
        }
        else {
            final JsonArray array = this.toJsonArray(obj);
            int index;
            if (key != null) {
                index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
            }
            else {
                index = array.size();
            }
            if (index == array.size()) {
                array.add(this.createJsonElement(value));
            }
            else {
                array.set(index, this.createJsonElement(value));
            }
        }
    }
    
    @Override
    public void removeProperty(final Object obj, final Object key) {
        if (this.isMap(obj)) {
            this.toJsonObject(obj).remove(key.toString());
        }
        else {
            final JsonArray array = this.toJsonArray(obj);
            final int index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
            array.remove(index);
        }
    }
    
    @Override
    public boolean isMap(final Object obj) {
        return obj instanceof JsonObject;
    }
    
    @Override
    public Collection<String> getPropertyKeys(final Object obj) {
        final List<String> keys = new ArrayList<String>();
        for (final Map.Entry<String, JsonElement> entry : this.toJsonObject(obj).entrySet()) {
            keys.add(entry.getKey());
        }
        return keys;
    }
    
    @Override
    public int length(final Object obj) {
        if (this.isArray(obj)) {
            return this.toJsonArray(obj).size();
        }
        if (this.isMap(obj)) {
            return this.toJsonObject(obj).entrySet().size();
        }
        if (obj instanceof JsonElement) {
            final JsonElement element = this.toJsonElement(obj);
            if (element.isJsonPrimitive()) {
                return element.toString().length();
            }
        }
        throw new JsonPathException("length operation can not applied to " + ((obj != null) ? obj.getClass().getName() : "null"));
    }
    
    @Override
    public Iterable<?> toIterable(final Object obj) {
        final JsonArray arr = this.toJsonArray(obj);
        final List<Object> values = new ArrayList<Object>(arr.size());
        for (final Object o : arr) {
            values.add(this.unwrap(o));
        }
        return values;
    }
    
    private JsonElement createJsonElement(final Object o) {
        return this.gson.toJsonTree(o);
    }
    
    private JsonArray toJsonArray(final Object o) {
        return (JsonArray)o;
    }
    
    private JsonObject toJsonObject(final Object o) {
        return (JsonObject)o;
    }
    
    private JsonElement toJsonElement(final Object o) {
        return (JsonElement)o;
    }
    
    static {
        PARSER = new JsonParser();
    }
}
