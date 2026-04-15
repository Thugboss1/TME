// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.minidev.json.writer;

import java.lang.reflect.Type;
import de.keksuccino.konkrete.json.minidev.asm.FieldFilter;
import de.keksuccino.konkrete.json.minidev.json.JSONUtil;
import de.keksuccino.konkrete.json.minidev.asm.Accessor;
import java.util.HashMap;
import de.keksuccino.konkrete.json.minidev.asm.BeansAccess;
import de.keksuccino.konkrete.json.minidev.asm.ConvertDate;
import java.util.Date;

public abstract class BeansMapper<T> extends JsonReaderI<T>
{
    public static JsonReaderI<Date> MAPPER_DATE;
    
    public BeansMapper(final JsonReader base) {
        super(base);
    }
    
    @Override
    public abstract Object getValue(final Object p0, final String p1);
    
    static {
        BeansMapper.MAPPER_DATE = new ArraysMapper<Date>(null) {
            @Override
            public Date convert(final Object current) {
                return ConvertDate.convertToDate(current);
            }
        };
    }
    
    public static class Bean<T> extends JsonReaderI<T>
    {
        final Class<T> clz;
        final BeansAccess<T> ba;
        final HashMap<String, Accessor> index;
        
        public Bean(final JsonReader base, final Class<T> clz) {
            super(base);
            this.clz = clz;
            this.ba = BeansAccess.get(clz, JSONUtil.JSON_SMART_FIELD_FILTER);
            this.index = this.ba.getMap();
        }
        
        @Override
        public void setValue(final Object current, final String key, final Object value) {
            this.ba.set((T)current, key, value);
        }
        
        @Override
        public Object getValue(final Object current, final String key) {
            return this.ba.get((T)current, key);
        }
        
        @Override
        public Type getType(final String key) {
            final Accessor nfo = this.index.get(key);
            return nfo.getGenericType();
        }
        
        @Override
        public JsonReaderI<?> startArray(final String key) {
            final Accessor nfo = this.index.get(key);
            if (nfo == null) {
                throw new RuntimeException("Can not find Array '" + key + "' field in " + this.clz);
            }
            return this.base.getMapper(nfo.getGenericType());
        }
        
        @Override
        public JsonReaderI<?> startObject(final String key) {
            final Accessor f = this.index.get(key);
            if (f == null) {
                throw new RuntimeException("Can not find Object '" + key + "' field in " + this.clz);
            }
            return this.base.getMapper(f.getGenericType());
        }
        
        @Override
        public Object createObject() {
            return this.ba.newInstance();
        }
    }
    
    public static class BeanNoConv<T> extends JsonReaderI<T>
    {
        final Class<T> clz;
        final BeansAccess<T> ba;
        final HashMap<String, Accessor> index;
        
        public BeanNoConv(final JsonReader base, final Class<T> clz) {
            super(base);
            this.clz = clz;
            this.ba = BeansAccess.get(clz, JSONUtil.JSON_SMART_FIELD_FILTER);
            this.index = this.ba.getMap();
        }
        
        @Override
        public void setValue(final Object current, final String key, final Object value) {
            this.ba.set((T)current, key, value);
        }
        
        @Override
        public Object getValue(final Object current, final String key) {
            return this.ba.get((T)current, key);
        }
        
        @Override
        public Type getType(final String key) {
            final Accessor nfo = this.index.get(key);
            return nfo.getGenericType();
        }
        
        @Override
        public JsonReaderI<?> startArray(final String key) {
            final Accessor nfo = this.index.get(key);
            if (nfo == null) {
                throw new RuntimeException("Can not set " + key + " field in " + this.clz);
            }
            return this.base.getMapper(nfo.getGenericType());
        }
        
        @Override
        public JsonReaderI<?> startObject(final String key) {
            final Accessor f = this.index.get(key);
            if (f == null) {
                throw new RuntimeException("Can not set " + key + " field in " + this.clz);
            }
            return this.base.getMapper(f.getGenericType());
        }
        
        @Override
        public Object createObject() {
            return this.ba.newInstance();
        }
    }
}
