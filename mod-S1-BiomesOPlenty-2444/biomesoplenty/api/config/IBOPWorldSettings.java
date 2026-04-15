// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.config;

public interface IBOPWorldSettings
{
    boolean isEnabled(final GeneratorType p0);
    
    public enum GeneratorType
    {
        GEMS, 
        POISON_IVY, 
        BERRY_BUSHES, 
        THORNS, 
        QUICKSAND, 
        LIQUID_POISON, 
        HOT_SPRINGS, 
        NETHER_HIVES, 
        END_FEATURES;
    }
}
