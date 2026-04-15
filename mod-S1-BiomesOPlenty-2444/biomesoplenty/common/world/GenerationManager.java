// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import biomesoplenty.api.config.IConfigObj;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import com.google.common.collect.ImmutableCollection;
import biomesoplenty.api.generation.GeneratorStage;
import java.util.HashMap;
import biomesoplenty.api.generation.IGenerator;
import java.util.Map;
import biomesoplenty.api.generation.IGenerationManager;

public class GenerationManager implements IGenerationManager
{
    private Map<String, IGenerator> generators;
    
    public GenerationManager() {
        this.generators = new HashMap<String, IGenerator>();
    }
    
    @Override
    public void addGenerator(final String name, final GeneratorStage stage, final IGenerator generator) {
        if (this.generators.containsKey(name)) {
            throw new RuntimeException("A generator with name " + name + " already exists!");
        }
        generator.setName(name);
        generator.setStage(stage);
        this.generators.put(name, generator);
    }
    
    @Override
    public ImmutableCollection<IGenerator> getGeneratorsForStage(final GeneratorStage stage) {
        final ArrayList<IGenerator> out = new ArrayList<IGenerator>();
        for (final IGenerator generator : this.generators.values()) {
            if (generator.getStage() == stage) {
                out.add(generator);
            }
        }
        return (ImmutableCollection<IGenerator>)ImmutableList.copyOf((Collection)out);
    }
    
    @Override
    public void removeGenerator(final String name) {
        this.generators.remove(name);
    }
    
    @Override
    public IGenerator getGenerator(final String name) {
        return this.generators.get(name);
    }
    
    @Override
    public void configure(final IConfigObj generatorsObj) {
        final Iterator<String> genKeysItr = this.generators.keySet().iterator();
        while (genKeysItr.hasNext()) {
            final String name = genKeysItr.next();
            final IConfigObj currentObj = generatorsObj.getObject(name);
            if (currentObj.getBool("enable", true)) {
                this.generators.get(name).configure(currentObj);
            }
            else {
                genKeysItr.remove();
            }
        }
        for (final String name2 : generatorsObj.getKeys()) {
            if (generatorsObj.has(name2)) {
                final IConfigObj currentObj2 = generatorsObj.getObject(name2);
                final IGenerator generator = GeneratorRegistry.createGenerator(currentObj2);
                if (generator == null) {
                    continue;
                }
                this.generators.put(name2, generator);
            }
        }
    }
}
