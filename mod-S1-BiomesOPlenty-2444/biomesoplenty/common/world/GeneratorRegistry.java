// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import biomesoplenty.api.generation.IGeneratorRegistry;
import biomesoplenty.api.generation.Generators;
import java.util.HashMap;
import com.google.common.collect.HashBiMap;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.config.IConfigObj;
import java.util.Map;
import biomesoplenty.api.generation.IGenerator;
import com.google.common.collect.BiMap;

public class GeneratorRegistry
{
    private static BiMap<String, Class<? extends IGenerator>> generatorClasses;
    private static Map<String, IGenerator.IGeneratorBuilder> generatorBuilders;
    
    public static <T extends IGenerator> void registerGenerator(final String identifier, final Class<T> generatorClass, final IGenerator.IGeneratorBuilder<T> builder) {
        GeneratorRegistry.generatorClasses.put((Object)identifier, (Object)generatorClass);
        GeneratorRegistry.generatorBuilders.put(identifier, builder);
    }
    
    public static String getIdentifier(final Class<? extends IGenerator> generatorClass) {
        return (String)GeneratorRegistry.generatorClasses.inverse().get((Object)generatorClass);
    }
    
    public static Class<? extends IGenerator> getGeneratorClass(final String identifier) {
        return (Class)GeneratorRegistry.generatorClasses.get((Object)identifier);
    }
    
    public static IGenerator.IGeneratorBuilder getGeneratorBuilder(final String identifier) {
        return GeneratorRegistry.generatorBuilders.get(identifier);
    }
    
    public static boolean generatorExists(final String identifier) {
        return GeneratorRegistry.generatorClasses.containsValue((Object)identifier);
    }
    
    public static IGenerator createGenerator(final IConfigObj conf) {
        final GeneratorStage stage = conf.getEnum("stage", GeneratorStage.class);
        final String identifier = conf.getString("type");
        if (stage == null || identifier == null) {
            return null;
        }
        final IGenerator.IGeneratorBuilder builder = getGeneratorBuilder(identifier);
        if (builder == null) {
            conf.addMessage("No generator is registered with type name " + identifier);
            return null;
        }
        final IGenerator generator = builder.create();
        generator.setStage(stage);
        generator.configure(conf);
        return generator;
    }
    
    static {
        GeneratorRegistry.generatorClasses = (BiMap<String, Class<? extends IGenerator>>)HashBiMap.create();
        GeneratorRegistry.generatorBuilders = new HashMap<String, IGenerator.IGeneratorBuilder>();
        Generators.registry = new GeneratorRegistryImpl();
    }
    
    public static class GeneratorRegistryImpl implements IGeneratorRegistry
    {
        @Override
        public <T extends IGenerator> void registerGenerator(final String identifier, final Class<T> generatorClass, final IGenerator.IGeneratorBuilder<T> builder) {
            GeneratorRegistry.registerGenerator(identifier, generatorClass, builder);
        }
        
        @Override
        public String getIdentifier(final Class<? extends IGenerator> generatorClass) {
            return GeneratorRegistry.getIdentifier(generatorClass);
        }
        
        @Override
        public Class<? extends IGenerator> getGeneratorClass(final String identifier) {
            return GeneratorRegistry.getGeneratorClass(identifier);
        }
        
        @Override
        public IGenerator.IGeneratorBuilder<?> getGeneratorBuilder(final String identifier) {
            return GeneratorRegistry.getGeneratorBuilder(identifier);
        }
        
        @Override
        public boolean generatorExists(final String identifier) {
            return GeneratorRegistry.generatorExists(identifier);
        }
        
        @Override
        public IGenerator createGenerator(final IConfigObj conf) {
            return GeneratorRegistry.createGenerator(conf);
        }
    }
}
