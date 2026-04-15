// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.biome;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import java.util.Random;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.world.feature.WorldGenVoidStoneSpike;
import net.minecraft.world.biome.BiomeDecorator;

public abstract class BiomeDecoratorEmptinessBase extends BiomeDecorator
{
    protected WorldGenVoidStoneSpike spikeGen;
    
    public BiomeDecoratorEmptinessBase() {
        this.spikeGen = new WorldGenVoidStoneSpike();
    }
    
    public void func_180292_a(final World world, final Random random, final Biome biome, final BlockPos pos) {
        if (random.nextBoolean()) {
            this.spikeGen.func_180709_b(world, random, world.func_175645_m(pos.func_177982_a(8 + random.nextInt(8), 0, 8 + random.nextInt(8))));
        }
    }
}
