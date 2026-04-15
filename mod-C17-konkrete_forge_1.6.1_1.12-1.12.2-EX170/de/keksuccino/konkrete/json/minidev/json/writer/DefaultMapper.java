// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.minidev.json.writer;

import de.keksuccino.konkrete.json.minidev.json.JSONArray;
import de.keksuccino.konkrete.json.minidev.json.JSONObject;
import de.keksuccino.konkrete.json.minidev.json.JSONAwareEx;

public class DefaultMapper<T> extends JsonReaderI<T>
{
    protected DefaultMapper(final JsonReader base) {
        super(base);
    }
    
    @Override
    public JsonReaderI<JSONAwareEx> startObject(final String key) {
        return this.base.DEFAULT;
    }
    
    @Override
    public JsonReaderI<JSONAwareEx> startArray(final String key) {
        return this.base.DEFAULT;
    }
    
    @Override
    public Object createObject() {
        return new JSONObject();
    }
    
    @Override
    public Object createArray() {
        return new JSONArray();
    }
    
    @Override
    public void setValue(final Object current, final String key, final Object value) {
        ((JSONObject)current).put(key, value);
    }
    
    @Override
    public void addValue(final Object current, final Object value) {
        ((JSONArray)current).add(value);
    }
}
