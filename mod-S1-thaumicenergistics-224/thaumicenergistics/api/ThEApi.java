// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.api;

import java.lang.reflect.Method;

public class ThEApi
{
    private static IThEApi API;
    
    public static IThEApi instance() {
        if (ThEApi.API == null) {
            try {
                final Class clazz = Class.forName("thaumicenergistics.ThaumicEnergisticsApi");
                final Method instanceAccessor = clazz.getMethod("instance", (Class[])new Class[0]);
                ThEApi.API = (IThEApi)instanceAccessor.invoke(null, new Object[0]);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return ThEApi.API;
    }
}
