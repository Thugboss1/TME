// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.api.module;

public interface IMagicBeesModule
{
    default void preInit() {
    }
    
    default void registerConfig(final IConfigRegistry registry) {
    }
    
    void init(final IMagicBeesInitialisationEvent p0);
    
    default void postInit() {
    }
}
