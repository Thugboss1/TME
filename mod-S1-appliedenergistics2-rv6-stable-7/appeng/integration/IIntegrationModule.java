// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration;

public interface IIntegrationModule
{
    default boolean isEnabled() {
        return true;
    }
    
    default void preInit() throws Throwable {
    }
    
    default void init() throws Throwable {
    }
    
    default void postInit() {
    }
    
    public static class Stub implements IIntegrationModule
    {
        @Override
        public boolean isEnabled() {
            return false;
        }
    }
}
