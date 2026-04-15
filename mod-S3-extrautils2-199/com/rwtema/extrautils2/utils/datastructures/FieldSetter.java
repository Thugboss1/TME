// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.lang.reflect.Constructor;
import org.apache.logging.log4j.Level;
import net.minecraftforge.fml.common.FMLLog;
import java.lang.reflect.InvocationTargetException;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class FieldSetter<C, V>
{
    private static Object reflectionFactory;
    private static Method newConstructorAccessor;
    private static Method newInstance;
    private static Method newFieldAccessor;
    private static Method fieldAccessorSet;
    private final Object fieldAccessor;
    private Field field;
    
    public FieldSetter(final Class<C> clazz, final String... fieldNames) {
        (this.field = ReflectionHelper.findField((Class)clazz, fieldNames)).setAccessible(true);
        try {
            final Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(this.field, this.field.getModifiers() & 0xFFFFFFEF);
            this.fieldAccessor = FieldSetter.newFieldAccessor.invoke(FieldSetter.reflectionFactory, this.field, false);
        }
        catch (final NoSuchFieldException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void apply(final C owner, final V object) {
        try {
            FieldSetter.fieldAccessorSet.invoke(this.fieldAccessor, owner, object);
        }
        catch (final Exception e) {
            FMLLog.getLogger().log(Level.WARN, "Unable to set {} with value {}", (Object)this.field, (Object)object);
        }
    }
    
    static {
        try {
            final Method getReflectionFactory = Class.forName("sun.reflect.ReflectionFactory").getDeclaredMethod("getReflectionFactory", (Class<?>[])new Class[0]);
            FieldSetter.reflectionFactory = getReflectionFactory.invoke(null, new Object[0]);
            FieldSetter.newConstructorAccessor = Class.forName("sun.reflect.ReflectionFactory").getDeclaredMethod("newConstructorAccessor", Constructor.class);
            FieldSetter.newInstance = Class.forName("sun.reflect.ConstructorAccessor").getDeclaredMethod("newInstance", Object[].class);
            FieldSetter.newFieldAccessor = Class.forName("sun.reflect.ReflectionFactory").getDeclaredMethod("newFieldAccessor", Field.class, Boolean.TYPE);
            FieldSetter.fieldAccessorSet = Class.forName("sun.reflect.FieldAccessor").getDeclaredMethod("set", Object.class, Object.class);
        }
        catch (final IllegalAccessException | InvocationTargetException | ClassNotFoundException | NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
}
