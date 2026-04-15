// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.minidev.json.writer;

import java.lang.reflect.Type;
import java.io.IOException;
import de.keksuccino.konkrete.json.minidev.json.parser.ParseException;

public abstract class JsonReaderI<T>
{
    public final JsonReader base;
    private static String ERR_MSG;
    
    public JsonReaderI(final JsonReader base) {
        this.base = base;
    }
    
    public JsonReaderI<?> startObject(final String key) throws ParseException, IOException {
        throw new RuntimeException(JsonReaderI.ERR_MSG + " startObject(String key) in " + this.getClass() + " key=" + key);
    }
    
    public JsonReaderI<?> startArray(final String key) throws ParseException, IOException {
        throw new RuntimeException(JsonReaderI.ERR_MSG + " startArray in " + this.getClass() + " key=" + key);
    }
    
    public void setValue(final Object current, final String key, final Object value) throws ParseException, IOException {
        throw new RuntimeException(JsonReaderI.ERR_MSG + " setValue in " + this.getClass() + " key=" + key);
    }
    
    public Object getValue(final Object current, final String key) {
        throw new RuntimeException(JsonReaderI.ERR_MSG + " getValue(Object current, String key) in " + this.getClass() + " key=" + key);
    }
    
    public Type getType(final String key) {
        throw new RuntimeException(JsonReaderI.ERR_MSG + " getType(String key) in " + this.getClass() + " key=" + key);
    }
    
    public void addValue(final Object current, final Object value) throws ParseException, IOException {
        throw new RuntimeException(JsonReaderI.ERR_MSG + " addValue(Object current, Object value) in " + this.getClass());
    }
    
    public Object createObject() {
        throw new RuntimeException(JsonReaderI.ERR_MSG + " createObject() in " + this.getClass());
    }
    
    public Object createArray() {
        throw new RuntimeException(JsonReaderI.ERR_MSG + " createArray() in " + this.getClass());
    }
    
    public T convert(final Object current) {
        return (T)current;
    }
    
    static {
        JsonReaderI.ERR_MSG = "Invalid or non Implemented status";
    }
}
