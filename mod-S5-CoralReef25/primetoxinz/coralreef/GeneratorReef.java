// 
// Decompiled by Procyon v0.6.0
// 

package primetoxinz.coralreef;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import net.minecraftforge.fml.common.IWorldGenerator;

public class GeneratorReef implements IWorldGenerator
{
    protected static final int OCTAVES = 2;
    protected static final double NOISE_SCALE = 0.03125;
    protected static final NoiseGeneratorOctaves CORAL_REEF_NOISE;
    public static final int CHUNK_SIZE = 16;
    private WorldGenerator genReef;
    private WorldGenerator genReefRock;
    private double[] noise;
    
    public GeneratorReef() {
        this.noise = new double[256];
        this.genReef = new WorldGenReef(CoralReef.REEF.func_176223_P().func_177226_a((IProperty)BlockReef.TYPES, (Comparable)0));
        this.genReefRock = new WorldGenRock(CoralReef.REEF.func_176223_P().func_177226_a((IProperty)BlockReef.TYPES, (Comparable)1));
    }
    
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        if (ArrayUtils.isEmpty(CoralReef.ConfigHandler.dimensions) || ArrayUtils.contains(CoralReef.ConfigHandler.dimensions, world.field_73011_w.getDimension())) {
            this.reef(world, random, chunkX, chunkZ);
            if (random.nextDouble() <= CoralReef.ConfigHandler.rock.chance) {
                this.rock(world, random, chunkX, chunkZ);
            }
        }
    }
    
    private void rock(final World world, final Random rand, final int chunkX, final int chunkZ) {
        final int x = chunkX * 16 + 8 + rand.nextInt(16);
        final int z = chunkZ * 16 + 8 + rand.nextInt(16);
        final BlockPos pos = getTop(world, x, z);
        this.genReefRock.func_180709_b(world, rand, pos.func_177984_a());
    }
    
    private boolean reefFromNoise(final int x, final int y, final int z, final Random rand) {
        double d = this.noise[x * 16 + z] / 2.0;
        final int seaLevel = 64;
        final double ybelow = Math.max(0, seaLevel - y);
        d *= 1.81E-4 * ybelow * ybelow - 0.1705 * ybelow + 4.0;
        d -= rand.nextDouble() * 0.1;
        d = Math.pow(d, 5.0);
        return d > 0.005;
    }
    
    private void reef(final World world, final Random rand, final int chunkX, final int chunkZ) {
        this.noise = GeneratorReef.CORAL_REEF_NOISE.func_76304_a(this.noise, chunkX * 16, 0, chunkZ * 16, 16, 1, 16, 0.03125, 1.0, 0.03125);
        for (int x = 0; x < 16; ++x) {
            for (int z = 0; z < 16; ++z) {
                final BlockPos pos = getTop(world, chunkX * 16 + x + 8, chunkZ * 16 + z + 8);
                if (this.reefFromNoise(x, pos.func_177956_o(), z, rand) && (ArrayUtils.isEmpty((Object[])CoralReef.ConfigHandler.biomes) || ArrayUtils.contains((Object[])CoralReef.ConfigHandler.biomes, (Object)world.func_180494_b(pos).getRegistryName().func_110623_a().toLowerCase()))) {
                    this.genReef.func_180709_b(world, rand, pos);
                }
            }
        }
    }
    
    public static BlockPos getTop(final World world, final int x, final int z) {
        final Chunk chunk = world.func_175726_f(new BlockPos(x, 0, z));
        final BlockPos.MutableBlockPos blockPos = new BlockPos.MutableBlockPos(world.func_175672_r(new BlockPos(x, 0, z)));
        while (blockPos.func_177956_o() >= 0) {
            final IBlockState state = chunk.func_177435_g((BlockPos)blockPos);
            if (state.func_185904_a().func_76230_c() && state.func_185904_a() != Material.field_151588_w && state.func_185904_a() != Material.field_151584_j && !state.func_177230_c().isFoliage((IBlockAccess)world, (BlockPos)blockPos)) {
                break;
            }
            blockPos.func_185336_p(blockPos.func_177956_o() - 1);
        }
        return (BlockPos)blockPos;
    }
    
    static {
        CORAL_REEF_NOISE = new NoiseGeneratorOctaves(new Random(3364L), 2);
    }
}
