// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.biome;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import thaumcraft.common.entities.monster.tainted.EntityTaintSeed;
import thaumcraft.common.entities.monster.tainted.EntityTaintSeedPrime;
import net.minecraft.entity.monster.EntityMob;
import thaumcraft.common.lib.utils.EntityUtils;
import thaumcraft.common.entities.monster.boss.EntityTaintacleGiant;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import java.util.Random;
import net.minecraft.world.World;

public class BiomeDecoratorTaintedLands extends BiomeDecoratorEmptinessBase
{
    private void generateEntities(final World world, final Random rand, final Biome biome, final BlockPos pos) {
        final BlockPos p = world.func_175645_m(pos.func_177982_a(8 + rand.nextInt(16), 0, 8 + rand.nextInt(16)));
        if (!world.func_175623_d(p.func_177977_b()) && world.func_180495_p(p.func_177977_b()).func_185915_l()) {
            EntityLiving thingToSpawn = null;
            final int result = rand.nextInt(500);
            if (result == 0) {
                thingToSpawn = (EntityLiving)new EntityTaintacleGiant(world);
                EntityUtils.makeChampion((EntityMob)thingToSpawn, true);
            }
            else if (result < 51) {
                thingToSpawn = (EntityLiving)new EntityTaintSeedPrime(world);
                ((EntityTaintSeedPrime)thingToSpawn).boost = 1200;
            }
            else if (result < 151) {
                thingToSpawn = (EntityLiving)new EntityTaintSeed(world);
                ((EntityTaintSeed)thingToSpawn).boost = 200;
            }
            if (thingToSpawn != null) {
                thingToSpawn.func_70012_b(p.func_177958_n() + 0.5, (double)p.func_177956_o(), p.func_177952_p() + 0.5, (float)rand.nextInt(360), 0.0f);
                if (thingToSpawn.func_70601_bi() && !thingToSpawn.func_70094_T()) {
                    thingToSpawn.func_110163_bv();
                    world.func_72838_d((Entity)thingToSpawn);
                }
            }
        }
    }
    
    private void generateFeatures(final World world, final Random rand, final Biome biome, final BlockPos pos) {
        for (int i = 0; i < 2; ++i) {
            final int x = rand.nextInt(16) + 8;
            final int z = rand.nextInt(16) + 8;
            final BlockPos gen = world.func_175672_r(pos.func_177982_a(x, 0, z));
            if (!world.func_175623_d(gen.func_177977_b()) && world.func_175623_d(gen)) {
                biome.func_76730_b(rand).func_180709_b(world, rand, gen);
            }
        }
    }
    
    @Override
    public void func_180292_a(final World world, final Random rand, final Biome biome, final BlockPos pos) {
        super.func_180292_a(world, rand, biome, pos);
        this.generateFeatures(world, rand, biome, pos);
        this.generateEntities(world, rand, biome, pos);
    }
}
