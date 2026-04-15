// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.json;

import java.util.stream.Stream;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Set;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;

public class JSONObject
{
    private static final Double NEGATIVE_ZERO;
    public static final Object NULL;
    private final LinkedHashMap<String, Object> nameValuePairs;
    
    public JSONObject() {
        this.nameValuePairs = new LinkedHashMap<String, Object>();
    }
    
    public JSONObject(final Map<?, ?> copyFrom) {
        this();
        final Map<?, ?> contentsTyped = copyFrom;
        for (final Map.Entry<?, ?> entry : contentsTyped.entrySet()) {
            final String key = (String)entry.getKey();
            if (key == null) {
                throw new NullPointerException("key == null");
            }
            this.nameValuePairs.put(key, wrap(entry.getValue()));
        }
    }
    
    public JSONObject(final JSONTokener readFrom) throws JSONException {
        final Object object = readFrom.nextValue();
        if (object instanceof JSONObject) {
            this.nameValuePairs = ((JSONObject)object).nameValuePairs;
            return;
        }
        throw JSON.typeMismatch(object, "JSONObject");
    }
    
    public JSONObject(final String json) throws JSONException {
        this(new JSONTokener(json));
    }
    
    public JSONObject(final JSONObject copyFrom, final String[] names) throws JSONException {
        this();
        for (final String name : names) {
            final Object value = copyFrom.opt(name);
            if (value != null) {
                this.nameValuePairs.put(name, value);
            }
        }
    }
    
    public int length() {
        return this.nameValuePairs.size();
    }
    
    public JSONObject put(final String name, final boolean value) throws JSONException {
        this.nameValuePairs.put(this.checkName(name), value);
        return this;
    }
    
    public JSONObject put(final String name, final double value) throws JSONException {
        this.nameValuePairs.put(this.checkName(name), JSON.checkDouble(value));
        return this;
    }
    
    public JSONObject put(final String name, final int value) throws JSONException {
        this.nameValuePairs.put(this.checkName(name), value);
        return this;
    }
    
    public JSONObject put(final String name, final long value) throws JSONException {
        this.nameValuePairs.put(this.checkName(name), value);
        return this;
    }
    
    public JSONObject put(final String name, final Object value) throws JSONException {
        if (value == null) {
            this.nameValuePairs.remove(name);
            return this;
        }
        if (value instanceof Number) {
            JSON.checkDouble(((Number)value).doubleValue());
        }
        this.nameValuePairs.put(this.checkName(name), value);
        return this;
    }
    
    public JSONObject putOpt(final String name, final Object value) throws JSONException {
        if (name == null || value == null) {
            return this;
        }
        return this.put(name, value);
    }
    
    public JSONObject accumulate(final String name, final Object value) throws JSONException {
        final Object current = this.nameValuePairs.get(this.checkName(name));
        if (current == null) {
            return this.put(name, value);
        }
        if (current instanceof JSONArray) {
            final JSONArray array = (JSONArray)current;
            array.checkedPut(value);
        }
        else {
            final JSONArray array = new JSONArray();
            array.checkedPut(current);
            array.checkedPut(value);
            this.nameValuePairs.put(name, array);
        }
        return this;
    }
    
    public JSONObject append(final String name, final Object value) throws JSONException {
        final Object current = this.nameValuePairs.get(this.checkName(name));
        JSONArray array;
        if (current instanceof JSONArray) {
            array = (JSONArray)current;
        }
        else {
            if (current != null) {
                throw new JSONException("Key " + name + " is not a JSONArray");
            }
            final JSONArray newArray = new JSONArray();
            this.nameValuePairs.put(name, newArray);
            array = newArray;
        }
        array.checkedPut(value);
        return this;
    }
    
    String checkName(final String name) throws JSONException {
        if (name == null) {
            throw new JSONException("Names must be non-null");
        }
        return name;
    }
    
    public Object remove(final String name) {
        return this.nameValuePairs.remove(name);
    }
    
    public boolean isNull(final String name) {
        final Object value = this.nameValuePairs.get(name);
        return value == null || value == JSONObject.NULL;
    }
    
    public boolean has(final String name) {
        return this.nameValuePairs.containsKey(name);
    }
    
    public Object get(final String name) throws JSONException {
        final Object result = this.nameValuePairs.get(name);
        if (result == null) {
            throw new JSONException("No value for " + name);
        }
        return result;
    }
    
    public Object opt(final String name) {
        return this.nameValuePairs.get(name);
    }
    
    public boolean getBoolean(final String name) throws JSONException {
        final Object object = this.get(name);
        final Boolean result = JSON.toBoolean(object);
        if (result == null) {
            throw JSON.typeMismatch(name, object, "boolean");
        }
        return result;
    }
    
    public boolean optBoolean(final String name) {
        return this.optBoolean(name, false);
    }
    
    public boolean optBoolean(final String name, final boolean fallback) {
        final Object object = this.opt(name);
        final Boolean result = JSON.toBoolean(object);
        return (result != null) ? result : fallback;
    }
    
    public double getDouble(final String name) throws JSONException {
        final Object object = this.get(name);
        final Double result = JSON.toDouble(object);
        if (result == null) {
            throw JSON.typeMismatch(name, object, "double");
        }
        return result;
    }
    
    public double optDouble(final String name) {
        return this.optDouble(name, Double.NaN);
    }
    
    public double optDouble(final String name, final double fallback) {
        final Object object = this.opt(name);
        final Double result = JSON.toDouble(object);
        return (result != null) ? result : fallback;
    }
    
    public int getInt(final String name) throws JSONException {
        final Object object = this.get(name);
        final Integer result = JSON.toInteger(object);
        if (result == null) {
            throw JSON.typeMismatch(name, object, "int");
        }
        return result;
    }
    
    public int optInt(final String name) {
        return this.optInt(name, 0);
    }
    
    public int optInt(final String name, final int fallback) {
        final Object object = this.opt(name);
        final Integer result = JSON.toInteger(object);
        return (result != null) ? result : fallback;
    }
    
    public long getLong(final String name) throws JSONException {
        final Object object = this.get(name);
        final Long result = JSON.toLong(object);
        if (result == null) {
            throw JSON.typeMismatch(name, object, "long");
        }
        return result;
    }
    
    public long optLong(final String name) {
        return this.optLong(name, 0L);
    }
    
    public long optLong(final String name, final long fallback) {
        final Object object = this.opt(name);
        final Long result = JSON.toLong(object);
        return (result != null) ? result : fallback;
    }
    
    public String getString(final String name) throws JSONException {
        final Object object = this.get(name);
        final String result = JSON.toString(object);
        if (result == null) {
            throw JSON.typeMismatch(name, object, "String");
        }
        return result;
    }
    
    public String optString(final String name) {
        return this.optString(name, "");
    }
    
    public String optString(final String name, final String fallback) {
        final Object object = this.opt(name);
        final String result = JSON.toString(object);
        return (result != null) ? result : fallback;
    }
    
    public JSONArray getJSONArray(final String name) throws JSONException {
        final Object object = this.get(name);
        if (object instanceof JSONArray) {
            return (JSONArray)object;
        }
        throw JSON.typeMismatch(name, object, "JSONArray");
    }
    
    public JSONArray optJSONArray(final String name) {
        final Object object = this.opt(name);
        return (object instanceof JSONArray) ? ((JSONArray)object) : null;
    }
    
    public JSONObject getJSONObject(final String name) throws JSONException {
        final Object object = this.get(name);
        if (object instanceof JSONObject) {
            return (JSONObject)object;
        }
        throw JSON.typeMismatch(name, object, "JSONObject");
    }
    
    public JSONObject optJSONObject(final String name) {
        final Object object = this.opt(name);
        return (object instanceof JSONObject) ? ((JSONObject)object) : null;
    }
    
    public JSONArray toJSONArray(final JSONArray names) throws JSONException {
        final JSONArray result = new JSONArray();
        if (names == null) {
            return null;
        }
        final int length = names.length();
        if (length == 0) {
            return null;
        }
        for (int i = 0; i < length; ++i) {
            final String name = JSON.toString(names.opt(i));
            result.put(this.opt(name));
        }
        return result;
    }
    
    public Iterator<String> keys() {
        return this.nameValuePairs.keySet().iterator();
    }
    
    public Set<String> keySet() {
        return this.nameValuePairs.keySet();
    }
    
    public JSONArray names() {
        return this.nameValuePairs.isEmpty() ? null : new JSONArray(new ArrayList<Object>(this.nameValuePairs.keySet()));
    }
    
    @Override
    public String toString() {
        try {
            final JSONStringer stringer = new JSONStringer();
            this.writeTo(stringer);
            return stringer.toString();
        }
        catch (final JSONException e) {
            return null;
        }
    }
    
    public String toString(final int indentSpaces) throws JSONException {
        final JSONStringer stringer = new JSONStringer(indentSpaces);
        this.writeTo(stringer);
        return stringer.toString();
    }
    
    void writeTo(final JSONStringer stringer) throws JSONException {
        stringer.object();
        for (final Map.Entry<String, Object> entry : this.nameValuePairs.entrySet()) {
            stringer.key(entry.getKey()).value(entry.getValue());
        }
        stringer.endObject();
    }
    
    public static String numberToString(final Number number) throws JSONException {
        if (number == null) {
            throw new JSONException("Number must be non-null");
        }
        final double doubleValue = number.doubleValue();
        JSON.checkDouble(doubleValue);
        if (number.equals(JSONObject.NEGATIVE_ZERO)) {
            return "-0";
        }
        final long longValue = number.longValue();
        if (doubleValue == longValue) {
            return Long.toString(longValue);
        }
        return number.toString();
    }
    
    public static String quote(final String data) {
        if (data == null) {
            return "\"\"";
        }
        try {
            final JSONStringer stringer = new JSONStringer();
            stringer.open(JSONStringer.Scope.NULL, "");
            stringer.value(data);
            stringer.close(JSONStringer.Scope.NULL, JSONStringer.Scope.NULL, "");
            return stringer.toString();
        }
        catch (final JSONException e) {
            throw new AssertionError();
        }
    }
    
    public static Object wrap(final Object o) {
        if (o == null) {
            return JSONObject.NULL;
        }
        if (o instanceof JSONArray || o instanceof JSONObject) {
            return o;
        }
        if (o.equals(JSONObject.NULL)) {
            return o;
        }
        try {
            if (o instanceof Collection) {
                return new JSONArray((Collection<?>)o);
            }
            if (o.getClass().isArray()) {
                return new JSONArray(o);
            }
            if (o instanceof Map) {
                return new JSONObject((Map<?, ?>)o);
            }
            if (o instanceof Boolean || o instanceof Byte || o instanceof Character || o instanceof Double || o instanceof Float || o instanceof Integer || o instanceof Long || o instanceof Short || o instanceof String) {
                return o;
            }
            if (o.getClass().getPackage().getName().startsWith("java.")) {
                return o.toString();
            }
        }
        catch (final Exception ex) {}
        return null;
    }
    
    public Stream<String> keyStream() {
        return this.keySet().stream();
    }
    
    static {
        NEGATIVE_ZERO = -0.0;
        NULL = new Object() {
            @Override
            public boolean equals(final Object o) {
                return o == this || o == null;
            }
            
            @Override
            public String toString() {
                return "null";
            }
        };
    }
}
