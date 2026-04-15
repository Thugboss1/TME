// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.block.BlockSand;
import net.minecraft.block.material.Material;
import net.minecraft.world.chunk.ChunkPrimer;
import java.util.Random;
import net.minecraft.world.World;
import java.util.Iterator;
import biomesoplenty.common.init.ModBiomes;
import biomesoplenty.core.BiomesOPlenty;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.api.config.IBOPWorldSettings;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPMushroom;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.api.enums.BOPFlowers;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.common.util.biome.BiomeUtils;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.TerrainSettings;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.biome.BOPBiome;

public class BOPOverworldBiome extends BOPBiome
{
    public IBlockState seaFloorBlock;
    public boolean canSpawnInBiome;
    public boolean canGenerateVillages;
    public boolean canGenerateRivers;
    public ResourceLocation beachBiomeLocation;
    public TerrainSettings terrainSettings;
    public boolean noNeighborTerrainInfuence;
    public int avgDirtDepth;
    
    public BOPOverworldBiome(final String idName, final PropsBuilder defaultBuilder) {
        super(idName, defaultBuilder);
        this.seaFloorBlock = Blocks.field_150346_d.func_176223_P();
        this.canSpawnInBiome = true;
        this.canGenerateVillages = true;
        this.canGenerateRivers = true;
        this.beachBiomeLocation = BiomeUtils.getLocForBiome(Biomes.field_76787_r);
        this.terrainSettings = new TerrainSettings();
        this.noNeighborTerrainInfuence = false;
        this.avgDirtDepth = 3;
        this.terrainSettings.setDefaults();
        this.addGenerator("roots", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(4.0f)).with(BOPPlants.ROOT).create());
        final IBlockPosQuery suitableStonePosition = BlockQuery.buildAnd().withAltitudeBetween(0, 55).blocks(Blocks.field_150348_b).create();
        this.addGenerator("miners_delight", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.25f)).generationAttempts(64)).with(BOPFlowers.MINERS_DELIGHT)).placeOn(suitableStonePosition)).scatterYMethod(GeneratorUtils.ScatterYMethod.BELOW_GROUND).create());
        this.addGenerator("glowshrooms", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.5f)).generationAttempts(64)).placeOn(suitableStonePosition)).with(BOPBlocks.mushroom.func_176223_P().func_177226_a((IProperty)BlockBOPMushroom.VARIANT, (Comparable)BlockBOPMushroom.MushroomType.GLOWSHROOM))).scatterYMethod(GeneratorUtils.ScatterYMethod.BELOW_GROUND).create());
    }
    
    @Override
    public void applySettings(final IBOPWorldSettings settings) {
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.GEMS)) {
            this.removeGenerator("ruby");
            this.removeGenerator("topaz");
            this.removeGenerator("amber");
            this.removeGenerator("peridot");
            this.removeGenerator("malachite");
            this.removeGenerator("sapphire");
            this.removeGenerator("tanzanite");
            this.removeGenerator("amethyst");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.POISON_IVY)) {
            this.removeGenerator("poison_ivy");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.BERRY_BUSHES)) {
            this.removeGenerator("berry_bushes");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.NETHER_HIVES)) {
            this.removeGenerator("hive");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.THORNS)) {
            this.removeGenerator("thorns");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.QUICKSAND)) {
            this.removeGenerator("quicksand");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.HOT_SPRINGS)) {
            this.removeGenerator("hot_springs");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.LIQUID_POISON)) {
            this.removeGenerator("poison_lakes");
        }
    }
    
    @Override
    public void configure(final IConfigObj conf) {
        super.configure(conf);
        this.seaFloorBlock = conf.getBlockState("seaFloorBlock", this.seaFloorBlock);
        this.terrainSettings.avgHeight = conf.getFloat("averageHeight", (float)this.terrainSettings.avgHeight);
        this.terrainSettings.variationBelow = conf.getFloat("variationBelow", (float)this.terrainSettings.variationBelow);
        this.terrainSettings.variationAbove = conf.getFloat("variationAbove", (float)this.terrainSettings.variationAbove);
        this.canSpawnInBiome = conf.getBool("canSpawnInBiome", this.canSpawnInBiome);
        this.canGenerateVillages = conf.getBool("canGenerateVillages", this.canGenerateVillages);
        this.canGenerateRivers = conf.getBool("canGenerateRivers", this.canGenerateRivers);
        this.beachBiomeLocation = conf.getResourceLocation("beachBiomeLocation", this.beachBiomeLocation);
        for (final String msg : conf.flushMessages()) {
            BiomesOPlenty.logger.info(msg);
        }
        ModBiomes.writeDefaultConfigFile(ModBiomes.BOP_DEFAULTS_DIR, this.getResourceLocation().func_110623_a(), conf);
    }
    
    public void func_180622_a(final World world, final Random rand, final ChunkPrimer primer, final int x, final int z, final double stoneNoiseVal) {
        final IBlockState topBlock = this.field_76752_A;
        IBlockState fillerBlock = this.field_76753_B;
        final IBlockState seaFloorBlock = this.seaFloorBlock;
        boolean hitFloorYet = false;
        int topBlocksToFill = 0;
        int dirtBlocksToFill = 0;
        int seaFloorBlocksToFill = 0;
        final int dirtDepth = Math.max(0, (int)(stoneNoiseVal / 3.0 + this.avgDirtDepth + rand.nextDouble() * 0.25));
        final int seaFloorDepth = 1 + rand.nextInt(2);
        final int localX = x & 0xF;
        final int localZ = z & 0xF;
        for (int y = 255; y >= 0; --y) {
            final IBlockState state = primer.func_177856_a(localZ, y, localX);
            if (y <= rand.nextInt(5)) {
                primer.func_177855_a(localZ, y, localX, Blocks.field_150357_h.func_176223_P());
            }
            else if (state.func_185904_a() == Material.field_151579_a) {
                topBlocksToFill = ((topBlock != null) ? 1 : 0);
                dirtBlocksToFill = dirtDepth;
            }
            else {
                if (!hitFloorYet && state.func_185904_a() == Material.field_151586_h) {
                    seaFloorBlocksToFill = seaFloorDepth;
                }
                if (state.func_177230_c() == Blocks.field_150348_b) {
                    hitFloorYet = true;
                    if (topBlocksToFill > 0) {
                        if (y >= 62) {
                            primer.func_177855_a(localZ, y, localX, topBlock);
                        }
                        else if (y >= 56 - dirtDepth) {
                            primer.func_177855_a(localZ, y, localX, fillerBlock);
                        }
                        else {
                            primer.func_177855_a(localZ, y, localX, Blocks.field_150351_n.func_176223_P());
                            dirtBlocksToFill = 0;
                        }
                        --topBlocksToFill;
                    }
                    else if (seaFloorBlocksToFill > 0) {
                        primer.func_177855_a(localZ, y, localX, seaFloorBlock);
                        --seaFloorBlocksToFill;
                    }
                    else if (dirtBlocksToFill > 0) {
                        primer.func_177855_a(localZ, y, localX, fillerBlock);
                        if (--dirtBlocksToFill == 0 && fillerBlock.func_177230_c() == Blocks.field_150354_m) {
                            dirtBlocksToFill = rand.nextInt(4) + Math.max(0, y - 63);
                            fillerBlock = ((fillerBlock.func_177229_b((IProperty)BlockSand.field_176504_a) == BlockSand.EnumType.RED_SAND) ? Blocks.field_180395_cM.func_176223_P() : Blocks.field_150322_A.func_176223_P());
                        }
                        if (dirtBlocksToFill == 0 && fillerBlock.func_177230_c() == BOPBlocks.white_sand) {
                            dirtBlocksToFill = rand.nextInt(4) + Math.max(0, y - 63);
                            fillerBlock = BOPBlocks.white_sandstone.func_176223_P();
                        }
                    }
                }
            }
        }
    }
    
    public ResourceLocation getBeachLocation() {
        return this.beachBiomeLocation;
    }
    
    public float func_185355_j() {
        return ((float)this.terrainSettings.avgHeight - 65.0f) / 17.0f;
    }
    
    public float func_185360_m() {
        return Math.abs((((float)this.terrainSettings.variationAbove - 7.0f) / 80.0f + ((float)this.terrainSettings.variationBelow - 4.0f) / 20.0f) / 2.0f);
    }
}
