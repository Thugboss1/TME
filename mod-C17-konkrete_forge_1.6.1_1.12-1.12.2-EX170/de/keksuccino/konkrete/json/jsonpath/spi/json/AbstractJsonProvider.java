// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.json;

import java.util.Collection;
import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import java.util.Map;
import java.util.List;

public abstract class AbstractJsonProvider implements JsonProvider
{
    @Override
    public boolean isArray(final Object obj) {
        return obj instanceof List;
    }
    
    @Override
    public Object getArrayIndex(final Object obj, final int idx) {
        return ((List)obj).get(idx);
    }
    
    @Deprecated
    @Override
    public final Object getArrayIndex(final Object obj, final int idx, final boolean unwrap) {
        return this.getArrayIndex(obj, idx);
    }
    
    @Override
    public void setArrayIndex(final Object array, final int index, final Object newValue) {
        if (!this.isArray(array)) {
            throw new UnsupportedOperationException();
        }
        final List l = (List)array;
        if (index == l.size()) {
            l.add(newValue);
        }
        else {
            l.set(index, newValue);
        }
    }
    
    @Override
    public Object getMapValue(final Object obj, final String key) {
        final Map m = (Map)obj;
        if (!m.containsKey(key)) {
            return JsonProvider.UNDEFINED;
        }
        return m.get(key);
    }
    
    @Override
    public void setProperty(final Object obj, final Object key, final Object value) {
        if (this.isMap(obj)) {
            ((Map)obj).put(key.toString(), value);
            return;
        }
        throw new JsonPathException(("setProperty operation cannot be used with " + obj != null) ? obj.getClass().getName() : "null");
    }
    
    @Override
    public void removeProperty(final Object obj, final Object key) {
        if (this.isMap(obj)) {
            ((Map)obj).remove(key.toString());
        }
        else {
            final List list = (List)obj;
            final int index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
            list.remove(index);
        }
    }
    
    @Override
    public boolean isMap(final Object obj) {
        return obj instanceof Map;
    }
    
    @Override
    public Collection<String> getPropertyKeys(final Object obj) {
        if (this.isArray(obj)) {
            throw new UnsupportedOperationException();
        }
        return ((Map)obj).keySet();
    }
    
    @Override
    public int length(final Object obj) {
        if (this.isArray(obj)) {
            return ((List)obj).size();
        }
        if (this.isMap(obj)) {
            return this.getPropertyKeys(obj).size();
        }
        if (obj instanceof String) {
            return ((String)obj).length();
        }
        throw new JsonPathException("length operation cannot be applied to " + ((obj != null) ? obj.getClass().getName() : "null"));
    }
    
    @Override
    public Iterable<?> toIterable(final Object obj) {
        if (this.isArray(obj)) {
            return (Iterable)obj;
        }
        throw new JsonPathException(("Cannot iterate over " + obj != null) ? obj.getClass().getName() : "null");
    }
    
    @Override
    public Object unwrap(final Object obj) {
        return obj;
    }
}
