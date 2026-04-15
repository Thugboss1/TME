// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.integration;

public interface IIntegrationHolder
{
    void preInit();
    
    void init();
    
    void postInit();
    
    default boolean registerEventBus() {
        return false;
    }
}
