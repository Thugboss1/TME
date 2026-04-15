// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.generation;

import biomesoplenty.api.config.IConfigObj;

public interface IGeneratorRegistry
{
     <T extends IGenerator> void registerGenerator(final String p0, final Class<T> p1, final IGenerator.IGeneratorBuilder<T> p2);
    
    String getIdentifier(final Class<? extends IGenerator> p0);
    
    Class<? extends IGenerator> getGeneratorClass(final String p0);
    
    IGenerator.IGeneratorBuilder<?> getGeneratorBuilder(final String p0);
    
    boolean generatorExists(final String p0);
    
    IGenerator createGenerator(final IConfigObj p0);
}
