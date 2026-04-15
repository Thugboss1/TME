// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.generation;

import biomesoplenty.api.config.IConfigObj;
import com.google.common.collect.ImmutableCollection;

public interface IGenerationManager
{
    void addGenerator(final String p0, final GeneratorStage p1, final IGenerator p2);
    
    ImmutableCollection<IGenerator> getGeneratorsForStage(final GeneratorStage p0);
    
    void removeGenerator(final String p0);
    
    IGenerator getGenerator(final String p0);
    
    void configure(final IConfigObj p0);
}
