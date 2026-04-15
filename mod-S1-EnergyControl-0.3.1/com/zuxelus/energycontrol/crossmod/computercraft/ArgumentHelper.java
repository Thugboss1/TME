// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.computercraft;

import java.lang.reflect.Method;

public class ArgumentHelper
{
    private static final String CCARG = "dan200.computercraft.core.apis.ArgumentHelper";
    private static final String CCTVARG = "dan200.computercraft.api.lua.ArgumentHelper";
    
    public static int getInt(final Object[] args, final int index) {
        Class<?> c = null;
        try {
            c = Class.forName("dan200.computercraft.core.apis.ArgumentHelper");
        }
        catch (final ClassNotFoundException ex) {}
        if (c == null) {
            try {
                c = Class.forName("dan200.computercraft.api.lua.ArgumentHelper");
            }
            catch (final ClassNotFoundException ex2) {}
        }
        if (c == null) {
            return -1;
        }
        try {
            final Method m = c.getDeclaredMethod("getInt", Object[].class, Integer.TYPE);
            return (int)m.invoke(c, args, index);
        }
        catch (final ReflectiveOperationException e) {
            return -1;
        }
    }
    
    public static String getString(final Object[] args, final int index) {
        Class<?> c = null;
        try {
            c = Class.forName("dan200.computercraft.core.apis.ArgumentHelper");
        }
        catch (final ClassNotFoundException ex) {}
        if (c == null) {
            try {
                c = Class.forName("dan200.computercraft.api.lua.ArgumentHelper");
            }
            catch (final ClassNotFoundException ex2) {}
        }
        if (c == null) {
            return null;
        }
        try {
            final Method m = c.getDeclaredMethod("getString", Object[].class, Integer.TYPE);
            return (String)m.invoke(c, args, index);
        }
        catch (final ReflectiveOperationException e) {
            return null;
        }
    }
}
