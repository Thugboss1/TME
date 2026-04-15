// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;

public interface IWorldGen
{
    void disableWorldGenForProviderID(final WorldGenType p0, final Class<? extends WorldProvider> p1);
    
    void enableWorldGenForDimension(final WorldGenType p0, final int p1);
    
    void disableWorldGenForDimension(final WorldGenType p0, final int p1);
    
    boolean isWorldGenEnabled(final WorldGenType p0, final World p1);
    
    public enum WorldGenType
    {
        CERTUS_QUARTZ, 
        CHARGED_CERTUS_QUARTZ, 
        METEORITES;
    }
}
