// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.biome;

import net.minecraft.block.BlockFlower;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.world.chunk.ChunkPrimer;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import thecodex6824.thaumicaugmentation.api.world.IPurgeBiomeSpawns;
import net.minecraft.world.biome.Biome;

public class BiomeEmptinessHighlands extends Biome implements IPurgeBiomeSpawns, IFluxBiome, IBiomeSpecificSpikeBlockProvider
{
    public BiomeEmptinessHighlands() {
        super(new Biome.BiomeProperties("Emptiness Highlands").func_185398_c(0.75f).func_185400_d(0.3f).func_185396_a().func_185410_a(0.25f).func_185402_a(11141290));
        this.purgeSpawns();
        this.flowers.clear();
        this.field_76752_A = TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_VOID);
        this.field_76753_B = TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_VOID);
    }
    
    public void purgeSpawns() {
        this.field_76762_K.clear();
        this.field_76761_J.clear();
        this.field_76755_L.clear();
        this.field_82914_M.clear();
    }
    
    public IBlockState getSpikeState(final World world, final BlockPos pos) {
        return this.field_76753_B;
    }
    
    public float getBaseFluxConcentration() {
        return 0.25f;
    }
    
    public boolean func_76738_d() {
        return false;
    }
    
    public int func_76731_a(final float currentTemperature) {
        return 0;
    }
    
    public void func_180622_a(final World world, final Random rand, final ChunkPrimer chunkPrimer, final int x, final int z, final double noiseVal) {
    }
    
    public BiomeDecorator func_76729_a() {
        return new BiomeDecoratorEmptiness();
    }
    
    public BlockFlower.EnumFlowerType func_180623_a(final Random rand, final BlockPos pos) {
        return BlockFlower.EnumFlowerType.ALLIUM;
    }
}
