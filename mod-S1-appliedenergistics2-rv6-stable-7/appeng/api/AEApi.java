// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api;

import java.lang.reflect.Field;
import appeng.api.exceptions.CoreInaccessibleException;

public enum AEApi
{
    private static final String CORE_API_FQN = "appeng.core.Api";
    private static final String CORE_API_FIELD = "INSTANCE";
    private static final IAppEngApi HELD_API;
    
    public static IAppEngApi instance() {
        return AEApi.HELD_API;
    }
    
    static {
        try {
            final Class<?> apiClass = Class.forName("appeng.core.Api");
            final Field apiField = apiClass.getField("INSTANCE");
            HELD_API = (IAppEngApi)apiField.get(apiClass);
        }
        catch (final ClassNotFoundException e) {
            throw new CoreInaccessibleException("AE2 API tried to access the appeng.core.Api class, without it being declared.");
        }
        catch (final NoSuchFieldException e2) {
            throw new CoreInaccessibleException("AE2 API tried to access the INSTANCE field in appeng.core.Api without it being declared.");
        }
        catch (final IllegalAccessException e3) {
            throw new CoreInaccessibleException("AE2 API tried to access the INSTANCE field in appeng.core.Api without enough access permissions.");
        }
    }
}
