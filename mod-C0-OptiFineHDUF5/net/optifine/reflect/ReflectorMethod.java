// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.reflect;

import java.util.List;
import java.util.ArrayList;
import java.lang.reflect.Method;

public class ReflectorMethod
{
    private ReflectorClass reflectorClass;
    private String targetMethodName;
    private Class[] targetMethodParameterTypes;
    private boolean checked;
    private Method targetMethod;
    
    public ReflectorMethod(final ReflectorClass reflectorClass, final String targetMethodName) {
        this(reflectorClass, targetMethodName, null, false);
    }
    
    public ReflectorMethod(final ReflectorClass reflectorClass, final String targetMethodName, final Class[] targetMethodParameterTypes) {
        this(reflectorClass, targetMethodName, targetMethodParameterTypes, false);
    }
    
    public ReflectorMethod(final ReflectorClass reflectorClass, final String targetMethodName, final Class[] targetMethodParameterTypes, final boolean lazyResolve) {
        this.reflectorClass = null;
        this.targetMethodName = null;
        this.targetMethodParameterTypes = null;
        this.checked = false;
        this.targetMethod = null;
        this.reflectorClass = reflectorClass;
        this.targetMethodName = targetMethodName;
        this.targetMethodParameterTypes = targetMethodParameterTypes;
        if (!lazyResolve) {
            this.getTargetMethod();
        }
    }
    
    public Method getTargetMethod() {
        if (this.checked) {
            return this.targetMethod;
        }
        this.checked = true;
        final Class cls = this.reflectorClass.getTargetClass();
        if (cls == null) {
            return null;
        }
        try {
            if (this.targetMethodParameterTypes == null) {
                final Method[] ms = getMethods(cls, this.targetMethodName);
                if (ms.length <= 0) {
                    Config.log("(Reflector) Method not present: " + cls.getName() + "." + this.targetMethodName);
                    return null;
                }
                if (ms.length > 1) {
                    Config.warn("(Reflector) More than one method found: " + cls.getName() + "." + this.targetMethodName);
                    for (int i = 0; i < ms.length; ++i) {
                        final Method m = ms[i];
                        Config.warn("(Reflector)  - " + m);
                    }
                    return null;
                }
                this.targetMethod = ms[0];
            }
            else {
                this.targetMethod = getMethod(cls, this.targetMethodName, this.targetMethodParameterTypes);
            }
            if (this.targetMethod == null) {
                Config.log("(Reflector) Method not present: " + cls.getName() + "." + this.targetMethodName);
                return null;
            }
            this.targetMethod.setAccessible(true);
            return this.targetMethod;
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public boolean exists() {
        if (this.checked) {
            return this.targetMethod != null;
        }
        return this.getTargetMethod() != null;
    }
    
    public Class getReturnType() {
        final Method tm = this.getTargetMethod();
        if (tm == null) {
            return null;
        }
        return tm.getReturnType();
    }
    
    public void deactivate() {
        this.checked = true;
        this.targetMethod = null;
    }
    
    public static Method getMethod(final Class cls, final String methodName, final Class[] paramTypes) {
        final Method[] ms = cls.getDeclaredMethods();
        for (int i = 0; i < ms.length; ++i) {
            final Method m = ms[i];
            if (m.getName().equals(methodName)) {
                final Class[] types = m.getParameterTypes();
                if (Reflector.matchesTypes(paramTypes, types)) {
                    return m;
                }
            }
        }
        return null;
    }
    
    public static Method[] getMethods(final Class cls, final String methodName) {
        final List listMethods = new ArrayList();
        final Method[] ms = cls.getDeclaredMethods();
        for (int i = 0; i < ms.length; ++i) {
            final Method m = ms[i];
            if (m.getName().equals(methodName)) {
                listMethods.add(m);
            }
        }
        final Method[] methods = listMethods.toArray(new Method[listMethods.size()]);
        return methods;
    }
}
