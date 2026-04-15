// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.biome;

import net.minecraft.block.BlockFlower;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntityEnderman;
import thaumcraft.common.entities.monster.tainted.EntityTaintacle;
import thaumcraft.common.entities.monster.tainted.EntityTaintacleSmall;
import thaumcraft.common.entities.monster.tainted.EntityTaintCrawler;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import java.util.Random;
import thecodex6824.thaumicaugmentation.common.world.feature.WorldGenTaintFlower;
import thecodex6824.thaumicaugmentation.api.world.IPurgeBiomeSpawns;
import net.minecraft.world.biome.Biome;

public class BiomeTaintedLands extends Biome implements IPurgeBiomeSpawns, IFluxBiome, IBiomeSpecificSpikeBlockProvider
{
    protected static final WorldGenTaintFlower FLOWER_GENERATOR;
    protected static final Random POS_RNG;
    
    public BiomeTaintedLands() {
        super(new Biome.BiomeProperties("Tainted Lands").func_185398_c(-1.8f).func_185400_d(0.15f).func_185396_a().func_185410_a(0.25f).func_185402_a(16711935));
        this.purgeSpawns();
        this.flowers.clear();
        this.field_76752_A = TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.SOIL_STONE_TAINT_NODECAY);
        this.field_76753_B = TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_VOID);
    }
    
    public void purgeSpawns() {
        this.field_76762_K.clear();
        this.field_76761_J.clear();
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityTaintCrawler.class, 100, 3, 5));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityTaintacleSmall.class, 75, 1, 2));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityTaintacle.class, 50, 1, 1));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityEnderman.class, 1, 2, 2));
        this.field_76755_L.clear();
        this.field_82914_M.clear();
    }
    
    public IBlockState getSpikeState(final World world, final BlockPos pos) {
        return TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_TAINT_NODECAY);
    }
    
    public float getBaseFluxConcentration() {
        return 0.5f;
    }
    
    public boolean func_76738_d() {
        return false;
    }
    
    public int func_76731_a(final float currentTemperature) {
        return 0;
    }
    
    public void func_180622_a(final World world, final Random rand, final ChunkPrimer primer, final int x, final int z, final double noiseVal) {
        final int cX = x & 0xF;
        final int cZ = z & 0xF;
        for (int y = Math.min(world.func_72940_L(), 255); y >= 0; --y) {
            final IBlockState current = primer.func_177856_a(cZ, y, cX);
            if (!current.func_177230_c().isAir(current, (IBlockAccess)world, new BlockPos(x, y, z))) {
                primer.func_177855_a(cZ, y, cX, primer.func_177856_a(cZ, y + 1, cX).func_185915_l() ? this.field_76753_B : this.field_76752_A);
            }
        }
    }
    
    public WorldGenerator func_76730_b(final Random rand) {
        return BiomeTaintedLands.FLOWER_GENERATOR;
    }
    
    public BiomeDecorator func_76729_a() {
        return new BiomeDecoratorTaintedLands();
    }
    
    public BlockFlower.EnumFlowerType func_180623_a(final Random rand, final BlockPos pos) {
        return BlockFlower.EnumFlowerType.ALLIUM;
    }
    
    public int func_180625_c(final BlockPos pos) {
        BiomeTaintedLands.POS_RNG.setSeed(pos.func_177958_n() + pos.func_177952_p() * Long.MAX_VALUE);
        final int colorMod = BiomeTaintedLands.POS_RNG.nextInt(64) - BiomeTaintedLands.POS_RNG.nextInt(64);
        return this.getModdedBiomeFoliageColor((102 + colorMod << 16) + 102 + colorMod);
    }
    
    public int func_180627_b(final BlockPos pos) {
        BiomeTaintedLands.POS_RNG.setSeed(pos.func_177958_n() + pos.func_177952_p() * Long.MAX_VALUE);
        final int colorMod = BiomeTaintedLands.POS_RNG.nextInt(64) - BiomeTaintedLands.POS_RNG.nextInt(64);
        return this.getModdedBiomeGrassColor((102 + colorMod << 16) + 102 + colorMod);
    }
    
    static {
        FLOWER_GENERATOR = new WorldGenTaintFlower();
        POS_RNG = new Random();
    }
}
