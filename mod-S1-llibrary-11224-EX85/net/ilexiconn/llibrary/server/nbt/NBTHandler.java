// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.nbt;

import net.ilexiconn.llibrary.LLibrary;
import net.ilexiconn.llibrary.server.nbt.parser.NBTParsers;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.annotation.Annotation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import java.util.HashMap;
import net.ilexiconn.llibrary.server.nbt.parser.INBTParser;
import java.util.Map;

public enum NBTHandler
{
    INSTANCE;
    
    private Map<Class<?>, INBTParser<?, ?>> nbtParserMap;
    
    private NBTHandler() {
        this.nbtParserMap = new HashMap<Class<?>, INBTParser<?, ?>>();
    }
    
    public <V, T extends NBTBase> void registerNBTParser(final Class<V> type, final INBTParser<V, T> nbtParser) {
        this.nbtParserMap.put(type, nbtParser);
    }
    
    public void loadNBTData(final Object object, final NBTTagCompound compound) {
        Class<?> clazz = object.getClass();
        do {
            final Field[] declaredFields;
            final Field[] fields = declaredFields = clazz.getDeclaredFields();
            for (final Field field : declaredFields) {
                if (field.isAnnotationPresent(NBTProperty.class)) {
                    field.setAccessible(true);
                    String name = field.getAnnotation(NBTProperty.class).name();
                    if (name.isEmpty()) {
                        name = field.getName();
                    }
                    this.readFromNBTToField(object, field, name, compound);
                }
                else if (field.isAnnotationPresent(NBTMutatorProperty.class)) {
                    final NBTMutatorProperty mutatorProperty = field.getAnnotation(NBTMutatorProperty.class);
                    String name2 = mutatorProperty.name();
                    if (name2.isEmpty()) {
                        name2 = field.getName();
                    }
                    final Class<?> type = mutatorProperty.type();
                    final Method setter = this.getSetter(clazz, name2, type, mutatorProperty.setter());
                    this.readFromNBTToSetter(object, setter, name2, compound);
                }
            }
        } while ((clazz = clazz.getSuperclass()) != null);
    }
    
    public void saveNBTData(final Object object, final NBTTagCompound compound) {
        Class<?> clazz = object.getClass();
        do {
            final Field[] declaredFields;
            final Field[] fields = declaredFields = clazz.getDeclaredFields();
            for (final Field field : declaredFields) {
                if (field.isAnnotationPresent(NBTProperty.class)) {
                    field.setAccessible(true);
                    String name = field.getAnnotation(NBTProperty.class).name();
                    if (name.isEmpty()) {
                        name = field.getName();
                    }
                    final NBTBase tag = this.writeFieldToNBT(object, field);
                    if (tag != null) {
                        compound.func_74782_a(name, tag);
                    }
                }
                else if (field.isAnnotationPresent(NBTMutatorProperty.class)) {
                    final NBTMutatorProperty mutatorProperty = field.getAnnotation(NBTMutatorProperty.class);
                    String name2 = mutatorProperty.name();
                    if (name2.isEmpty()) {
                        name2 = field.getName();
                    }
                    final Class<?> type = mutatorProperty.type();
                    final Method getter = this.getGetter(clazz, name2, type, mutatorProperty.getter());
                    final NBTBase tag2 = this.writeGetterValueToNBT(object, getter);
                    if (tag2 != null) {
                        compound.func_74782_a(name2, tag2);
                    }
                }
            }
        } while ((clazz = clazz.getSuperclass()) != null);
    }
    
    public <V, T extends NBTBase> INBTParser<V, T> getParserForType(final Class<V> type) {
        final INBTParser<V, T> nbtParser = NBTParsers.getBuiltinParser(type);
        if (nbtParser != null) {
            return nbtParser;
        }
        if (this.nbtParserMap.containsKey(type)) {
            return (INBTParser)this.nbtParserMap.get(type);
        }
        return null;
    }
    
    private <V, T extends NBTBase> T writeFieldToNBT(final V object, final Field field) {
        V value;
        try {
            value = (V)field.get(object);
        }
        catch (final Exception e) {
            LLibrary.LOGGER.fatal((Object)e);
            return null;
        }
        return this.writeToNBT(field.getType(), value);
    }
    
    private <V, T extends NBTBase> T writeGetterValueToNBT(final V object, final Method getter) {
        V value;
        try {
            value = (V)getter.invoke(object, new Object[0]);
        }
        catch (final Exception e) {
            LLibrary.LOGGER.fatal((Object)e);
            return null;
        }
        return this.writeToNBT(getter.getReturnType(), value);
    }
    
    private <V, T extends NBTBase> T writeToNBT(final Class<V> type, final V value) {
        if (value == null) {
            return null;
        }
        final INBTParser<V, T> nbtParser = this.getParserForType(type);
        if (nbtParser != null) {
            return nbtParser.parseValue(value);
        }
        final NBTTagCompound compound = new NBTTagCompound();
        this.saveNBTData(value, compound);
        return (T)compound;
    }
    
    private void readFromNBTToField(final Object object, final Field field, final String name, final NBTTagCompound compound) {
        final NBTBase valueNBT = compound.func_74781_a(name);
        if (valueNBT == null) {
            return;
        }
        final Object value = this.readFromNBT(field.getType(), valueNBT);
        try {
            field.set(object, value);
        }
        catch (final Exception e) {
            LLibrary.LOGGER.fatal((Object)e);
        }
    }
    
    private void readFromNBTToSetter(final Object object, final Method setter, final String name, final NBTTagCompound compound) {
        final NBTBase valueNBT = compound.func_74781_a(name);
        if (valueNBT == null) {
            return;
        }
        final Object value = this.readFromNBT(setter.getParameters()[0].getType(), valueNBT);
        try {
            setter.invoke(object, value);
        }
        catch (final Exception e) {
            LLibrary.LOGGER.fatal((Object)e);
        }
    }
    
    private <V, T extends NBTBase> V readFromNBT(final Class<V> type, final T tag) {
        final INBTParser<V, T> nbtParser = this.getParserForType(type);
        if (nbtParser != null) {
            return nbtParser.parseTag(tag);
        }
        return null;
    }
    
    private Method getSetter(final Class<?> clazz, final String name, final Class<?> type, final String setter) {
        final String setterName = this.getConventionalSetterName(name, setter);
        return this.resolveMutator(clazz, setterName, type);
    }
    
    private Method getGetter(final Class<?> clazz, final String name, final Class<?> type, final String getter) {
        final String getterName = this.getConventionalGetterName(name, type, getter);
        return this.resolveMutator(clazz, getterName, (Class<?>[])new Class[0]);
    }
    
    private Method resolveMutator(final Class<?> clazz, final String name, final Class<?>... param) {
        Method method = null;
        Class<?> methodClass = clazz;
        while (true) {
            try {
                method = methodClass.getDeclaredMethod(name, param);
            }
            catch (final NoSuchMethodException ex) {
                if ((methodClass = methodClass.getSuperclass()) != null) {
                    continue;
                }
            }
            break;
        }
        if (method == null) {
            final String message = clazz.getName() + "." + name + "(" + ((param.length == 0) ? "" : ((param[0] == null) ? "null" : param[0].getName())) + ")";
            LLibrary.LOGGER.fatal((Object)new RuntimeException(message));
            return null;
        }
        method.setAccessible(true);
        return method;
    }
    
    private String getConventionalSetterName(final String name, final String setter) {
        return this.getConventionalMutatorName("set", name, setter);
    }
    
    private String getConventionalGetterName(final String name, final Class<?> type, final String getter) {
        return this.getConventionalMutatorName((type == Boolean.class || type == Boolean.TYPE) ? "is" : "get", name, getter);
    }
    
    private String getConventionalMutatorName(final String verb, final String name, final String mutator) {
        if (mutator.isEmpty()) {
            return verb + Character.toUpperCase(name.charAt(0)) + name.substring(1);
        }
        return mutator;
    }
}
