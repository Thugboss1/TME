// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.common.world.GeneratorRegistry;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.generation.IGenerator;
import java.util.HashMap;
import biomesoplenty.api.generation.BOPGeneratorBase;

public class GeneratorWeighted extends BOPGeneratorBase
{
    private HashMap<String, IGenerator> generators;
    private HashMap<IGenerator, Integer> weights;
    
    public GeneratorWeighted() {
        this(1.0f);
    }
    
    public GeneratorWeighted(final float amountPerChunk) {
        super(amountPerChunk);
        this.generators = new HashMap<String, IGenerator>();
        this.weights = new HashMap<IGenerator, Integer>();
    }
    
    public void add(final String name, final int weight, final IGenerator entry) {
        if (this.generators.containsKey(name)) {
            throw new RuntimeException("A generator with name " + name + " already exists!");
        }
        if (weight < 1) {
            throw new IllegalArgumentException("Generator weight must be positive");
        }
        entry.setStage(GeneratorStage.PARENT);
        this.generators.put(name, entry);
        this.weights.put(entry, weight);
    }
    
    public void clear() {
        this.generators.clear();
        this.weights.clear();
    }
    
    public IGenerator getGenerator(final String name) {
        return this.generators.get(name);
    }
    
    public void removeGenerator(final String name) {
        final IGenerator generator = this.generators.get(name);
        if (generator != null) {
            this.generators.remove(name);
            this.weights.remove(generator);
        }
    }
    
    public IGenerator getRandomGenerator(final Random random) {
        if (this.weights.isEmpty()) {
            throw new RuntimeException("GeneratorWeighted has no child generators");
        }
        int totalWeight = 0;
        for (final int weight : this.weights.values()) {
            totalWeight += weight;
        }
        int j = random.nextInt(totalWeight);
        for (final Map.Entry<IGenerator, Integer> entry : this.weights.entrySet()) {
            j -= entry.getValue();
            if (j < 0) {
                return entry.getKey();
            }
        }
        throw new RuntimeException("Shouldn't ever get here");
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return null;
    }
    
    @Override
    public void scatter(final World world, final Random random, final BlockPos pos) {
        for (int amount = this.getAmountToScatter(random), i = 0; i < amount; ++i) {
            this.getRandomGenerator(random).scatter(world, random, pos);
        }
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        return this.getRandomGenerator(random).generate(world, random, pos);
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        final IConfigObj confGenerators = conf.getObject("generators");
        if (confGenerators != null) {
            for (final String name : confGenerators.getKeys()) {
                final IConfigObj confCurrentGen = confGenerators.getObject(name);
                if (this.generators.containsKey(name)) {
                    final IGenerator generator = this.getGenerator(name);
                    final Integer weight = confCurrentGen.getInt("weight", this.weights.get(generator));
                    if (weight < 1) {
                        this.removeGenerator(name);
                    }
                    else {
                        this.weights.put(generator, weight);
                        generator.configure(confCurrentGen);
                    }
                }
                else {
                    final Integer weight2 = confCurrentGen.getInt("weight", null);
                    final IGenerator generator2 = GeneratorRegistry.createGenerator(confCurrentGen);
                    if (weight2 == null || generator2 == null) {
                        continue;
                    }
                    this.add(name, weight2, generator2);
                }
            }
        }
    }
    
    public static class Builder implements IGenerator.IGeneratorBuilder<GeneratorWeighted>
    {
        protected float amountPerChunk;
        
        public Builder() {
            this.amountPerChunk = 1.0f;
        }
        
        public Builder amountPerChunk(final float a) {
            this.amountPerChunk = a;
            return this;
        }
        
        @Override
        public GeneratorWeighted create() {
            return new GeneratorWeighted(this.amountPerChunk);
        }
    }
}
