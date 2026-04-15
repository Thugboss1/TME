// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.generation;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public abstract class BOPGeneratorBase extends WorldGenerator implements IGenerator
{
    protected final String identifier;
    protected String name;
    protected GeneratorStage stage;
    protected float amountPerChunk;
    
    protected BOPGeneratorBase(final float amountPerChunk) {
        this.identifier = Generators.registry.getIdentifier(this.getClass());
        if (this.identifier == null) {
            throw new RuntimeException("The identifier for " + this.getClass().getCanonicalName() + " cannot be null!");
        }
        this.amountPerChunk = amountPerChunk;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setStage(final GeneratorStage stage) {
        this.stage = stage;
    }
    
    public String getName() {
        return this.name;
    }
    
    public GeneratorStage getStage() {
        return this.stage;
    }
    
    public final String getIdentifier() {
        return this.identifier;
    }
    
    public abstract BlockPos getScatterY(final World p0, final Random p1, final int p2, final int p3);
    
    public int getAmountToScatter(final Random random) {
        int amount = MathHelper.func_76141_d(this.amountPerChunk);
        final float remainder = this.amountPerChunk - amount;
        if (random.nextFloat() < remainder) {
            ++amount;
        }
        return amount;
    }
    
    public void scatter(final World world, final Random random, final BlockPos pos) {
        for (int amount = this.getAmountToScatter(random), i = 0; i < amount; ++i) {
            final int x = pos.func_177958_n() + random.nextInt(16) + 8;
            final int z = pos.func_177952_p() + random.nextInt(16) + 8;
            this.func_180709_b(world, random, this.getScatterY(world, random, x, z));
        }
    }
    
    protected abstract static class InnerBuilder<T extends InnerBuilder<T, G>, G extends BOPGeneratorBase>
    {
        protected float amountPerChunk;
        
        protected T self() {
            return (T)this;
        }
        
        public T amountPerChunk(final float amountPerChunk) {
            this.amountPerChunk = amountPerChunk;
            return this.self();
        }
        
        public abstract G create();
    }
}
