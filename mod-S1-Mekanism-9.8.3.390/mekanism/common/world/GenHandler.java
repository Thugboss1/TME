// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.world;

import com.google.common.base.Predicate;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.block.state.pattern.BlockMatcher;
import net.minecraft.init.Blocks;
import mekanism.common.MekanismBlocks;
import net.minecraft.util.math.BlockPos;
import mekanism.common.config.MekanismConfig;
import net.minecraft.world.gen.ChunkGeneratorEnd;
import net.minecraft.world.gen.ChunkGeneratorHell;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.fml.common.IWorldGenerator;

public class GenHandler implements IWorldGenerator
{
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        if (!(chunkGenerator instanceof ChunkGeneratorHell) && !(chunkGenerator instanceof ChunkGeneratorEnd)) {
            for (int i = 0; i < MekanismConfig.current().general.osmiumPerChunk.val(); ++i) {
                final BlockPos pos = new BlockPos(chunkX * 16 + random.nextInt(16), random.nextInt(60), chunkZ * 16 + random.nextInt(16));
                new WorldGenMinable(MekanismBlocks.OreBlock.func_176203_a(0), MekanismConfig.current().general.osmiumMaxVeinSize.val(), (Predicate)BlockMatcher.func_177642_a(Blocks.field_150348_b)).func_180709_b(world, random, pos);
            }
            for (int i = 0; i < MekanismConfig.current().general.copperPerChunk.val(); ++i) {
                final BlockPos pos = new BlockPos(chunkX * 16 + random.nextInt(16), random.nextInt(60), chunkZ * 16 + random.nextInt(16));
                new WorldGenMinable(MekanismBlocks.OreBlock.func_176203_a(1), MekanismConfig.current().general.copperMaxVeinSize.val(), (Predicate)BlockMatcher.func_177642_a(Blocks.field_150348_b)).func_180709_b(world, random, pos);
            }
            for (int i = 0; i < MekanismConfig.current().general.tinPerChunk.val(); ++i) {
                final BlockPos pos = new BlockPos(chunkX * 16 + random.nextInt(16), random.nextInt(60), chunkZ * 16 + random.nextInt(16));
                new WorldGenMinable(MekanismBlocks.OreBlock.func_176203_a(2), MekanismConfig.current().general.tinMaxVeinSize.val(), (Predicate)BlockMatcher.func_177642_a(Blocks.field_150348_b)).func_180709_b(world, random, pos);
            }
            for (int i = 0; i < MekanismConfig.current().general.saltPerChunk.val(); ++i) {
                final int randPosX = chunkX * 16 + random.nextInt(16) + 8;
                final int randPosZ = chunkZ * 16 + random.nextInt(16) + 8;
                final BlockPos pos2 = world.func_175672_r(new BlockPos(randPosX, 60, randPosZ));
                new WorldGenSalt(MekanismConfig.current().general.saltMaxVeinSize.val()).func_180709_b(world, random, pos2);
            }
        }
    }
}
