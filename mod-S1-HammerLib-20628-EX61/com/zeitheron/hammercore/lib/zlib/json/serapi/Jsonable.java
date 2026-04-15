// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.json.serapi;

import com.zeitheron.hammercore.HammerCore;
import java.util.ArrayList;
import com.zeitheron.hammercore.lib.zlib.error.NoVariableFoundInJSONException;
import java.lang.reflect.Constructor;
import com.zeitheron.hammercore.lib.zlib.error.NoDefaultConstructorsExceptions;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.HashSet;
import java.util.stream.Stream;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import com.zeitheron.hammercore.lib.zlib.json.JSONTokener;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.lang.reflect.Modifier;
import java.io.NotSerializableException;
import com.zeitheron.hammercore.lib.zlib.error.Errors;
import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import java.util.Map;
import com.zeitheron.hammercore.utils.ClassLoaderWrapper;

public interface Jsonable
{
    public static final ClassLoaderWrapper clsWrapper = new ClassLoaderWrapper(HammerCore.class.getClassLoader());
    
    default SerializationContext serializationContext() {
        return null;
    }
    
    default String serialize() {
        final SerializationContext ctx = this.serializationContext();
        StringBuilder b = new StringBuilder();
        b.append("{");
        if (ctx != null) {
            for (final Map.Entry<String, Object> kvpair : ctx.objects.entrySet()) {
                final String name = formatInsideString(kvpair.getKey());
                final Object val = kvpair.getValue();
                b.append("\"" + name + "\":");
                if (val instanceof CharSequence) {
                    b.append("\"" + formatInsideString(val + "") + "\"");
                }
                else if (val instanceof JSONObject) {
                    b.append(val.toString());
                }
                else if (val instanceof JSONArray) {
                    b.append(val.toString());
                }
                else if (val instanceof Jsonable) {
                    b.append(((Jsonable)val).serialize());
                }
                else if (val instanceof Iterable) {
                    try {
                        b.append(serializeIterable((Iterable<?>)val));
                    }
                    catch (final NotSerializableException e) {
                        Errors.propagate(e);
                    }
                }
                else {
                    b.append(val.toString());
                }
                b.append(",");
            }
        }
        for (final Field f : this.getClass().getDeclaredFields()) {
            f.setAccessible(true);
            if (f.getAnnotation(IgnoreSerialization.class) == null) {
                if (!Modifier.isStatic(f.getModifiers())) {
                    String name2 = f.getName();
                    final SerializedName aname = f.getAnnotation(SerializedName.class);
                    if (aname != null) {
                        name2 = aname.value();
                    }
                    name2 = formatInsideString(name2);
                    try {
                        if (f.getType().isPrimitive() || CharSequence.class.isAssignableFrom(f.getType()) || Jsonable.class.isAssignableFrom(f.getType()) || Collection.class.isAssignableFrom(f.getType())) {
                            final Object val2 = f.get(this);
                            String $ = formatInsideString(val2 + "");
                            if (val2 instanceof Jsonable) {
                                $ = ((Jsonable)val2).serialize();
                            }
                            if (val2 instanceof CharSequence) {
                                $ = "\"" + formatInsideString(val2 + "") + "\"";
                            }
                            if (val2 instanceof Collection) {
                                $ = serializeIterable((Iterable<?>)val2);
                            }
                            b.append("\"" + name2 + "\":" + $ + ",");
                        }
                        else {
                            if (!List.class.isAssignableFrom(f.getType())) {
                                throw new NotSerializableException("Field " + f.getName() + " could not be serialized! Please insert @com.pengu.code.json.serapi.IgnoreSerialization !");
                            }
                            b.append("\"" + name2 + "\":");
                        }
                    }
                    catch (final Throwable err) {
                        Errors.propagate(err);
                    }
                }
            }
        }
        if (b.charAt(b.length() - 1) == ',') {
            b = b.deleteCharAt(b.length() - 1);
        }
        return b.append("}").toString();
    }
    
    default String formatInsideString(final String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }
    
    default <T extends Jsonable> T deserialize(final String json, final Class<T> type) throws JSONException {
        return deserialize((JSONObject)new JSONTokener(json).nextValue(), type);
    }
    
    default Object deserialize(final String json) throws JSONException {
        final Object o = new JSONTokener(json).nextValue();
        if (o instanceof JSONObject) {
            try {
                return deserialize((JSONObject)o);
            }
            catch (final ClassNotFoundException e) {
                Errors.propagate(e);
                return null;
            }
            return deserialize((JSONArray)o);
        }
        return deserialize((JSONArray)o);
    }
    
    default <T extends Jsonable> T deserialize(final String json, final T type) throws JSONException {
        return deserialize((JSONObject)new JSONTokener(json).nextValue(), type);
    }
    
    default String serializeStream(final Stream<?> list) throws NotSerializableException {
        final Set<NotSerializableException> err = new HashSet<NotSerializableException>();
        final StringBuilder s = new StringBuilder();
        s.append("[");
        for (final Object js : list.collect(Collectors.toList())) {
            if (js instanceof Jsonable) {
                final String l = ((Jsonable)js).serialize();
                s.append(l.substring(0, l.length() - 1) + ",\"__type\":\"" + Jsonable.clsWrapper.getName(js.getClass()) + "\"},");
            }
            else if (js instanceof Iterable) {
                s.append(serializeIterable((Iterable<?>)js) + ",");
            }
            else {
                err.add(new NotSerializableException(js.getClass().getName()));
            }
        }
        if (!err.isEmpty()) {
            throw (NotSerializableException)err.stream().findFirst().get();
        }
        String ss = s.toString();
        if (ss.endsWith(",")) {
            ss = s.substring(0, s.length() - 1);
        }
        return ss + "]";
    }
    
    default String serializeIterable(final Iterable<?> list) throws NotSerializableException {
        final Set<NotSerializableException> err = new HashSet<NotSerializableException>();
        final StringBuilder s = new StringBuilder();
        s.append("[");
        for (final Object js : list) {
            if (js instanceof Jsonable) {
                final String l = ((Jsonable)js).serialize();
                s.append(l.substring(0, l.length() - 1) + ",\"__type\":\"" + Jsonable.clsWrapper.getName(js.getClass()) + "\"},");
            }
            else if (js instanceof Iterable) {
                s.append(serializeIterable((Iterable<?>)js) + ",");
            }
            else {
                err.add(new NotSerializableException(js.getClass().getName()));
            }
        }
        if (!err.isEmpty()) {
            throw (NotSerializableException)err.stream().findFirst().get();
        }
        String ss = s.toString();
        if (ss.endsWith(",")) {
            ss = s.substring(0, s.length() - 1);
        }
        return ss + "]";
    }
    
    default <T extends Jsonable> T deserialize(final JSONObject js, final Class<T> type) throws JSONException {
        try {
            final Constructor<T> constr = type.getConstructor((Class<?>[])new Class[0]);
            constr.setAccessible(true);
            T i = null;
            try {
                i = constr.newInstance(new Object[0]);
            }
            catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                Errors.propagate(e);
            }
            return deserialize(js, i);
        }
        catch (final NoSuchMethodException e2) {
            throw new NoDefaultConstructorsExceptions(type, e2);
        }
    }
    
    default <T extends Jsonable> T deserialize(final JSONObject js) throws JSONException, ClassNotFoundException {
        return deserialize(js, (Class<T>)Jsonable.clsWrapper.forName(js.getString("__type")));
    }
    
    default void deserializeJson(final JSONObject json) throws JSONException {
    }
    
    default <T extends Jsonable> T deserialize(final JSONObject js, final T i) throws JSONException {
        try {
            i.deserializeJson(js);
            final Class<?> type = i.getClass();
            for (final Field f : type.getDeclaredFields()) {
                f.setAccessible(true);
                if (f.getAnnotation(IgnoreSerialization.class) == null) {
                    if (!Modifier.isStatic(f.getModifiers())) {
                        String name = f.getName();
                        final SerializedName aname = f.getAnnotation(SerializedName.class);
                        if (aname != null) {
                            name = aname.value();
                        }
                        if (!js.has(name)) {
                            throw new NoVariableFoundInJSONException("No key \"" + name + "\" found to be deserialized!");
                        }
                        final Object obj = js.get(name);
                        if (JSONObject.NULL.equals(obj)) {
                            f.set(i, null);
                        }
                        else if (obj instanceof JSONObject && Jsonable.class.isAssignableFrom(f.getType())) {
                            final Class<? extends Jsonable> test = (Class<? extends Jsonable>)f.getType();
                            f.set(i, deserialize((JSONObject)obj, (Class<Object>)test));
                        }
                        else if (obj instanceof JSONArray && Collection.class.isAssignableFrom(f.getType())) {
                            Collection<?> c = (Collection<?>)f.get(i);
                            if (c == null) {
                                f.set(i, c = (Collection<?>)(List.class.isAssignableFrom(f.getType()) ? new ArrayList<Object>() : new HashSet<Object>()));
                            }
                            c.clear();
                            c.addAll(deserialize((JSONArray)obj));
                        }
                        else {
                            f.set(i, obj);
                        }
                    }
                }
            }
            return i;
        }
        catch (final IllegalAccessException e) {
            Errors.propagate(e);
            return null;
        }
    }
    
    default List<?> deserialize(final JSONArray js) throws JSONException {
        final List data = new ArrayList();
        for (int i = 0; i < js.length(); ++i) {
            final Object obj = js.get(i);
            if (obj instanceof JSONArray) {
                data.add(deserialize((JSONArray)obj));
            }
            else if (obj instanceof JSONObject) {
                try {
                    data.add(deserialize((JSONObject)obj));
                }
                catch (final ClassNotFoundException e) {
                    Errors.propagate(e);
                }
            }
        }
        return data;
    }
}
