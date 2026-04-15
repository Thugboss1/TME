// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.monster.EntityPolarBear;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.init.Blocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenGlacier extends BOPOverworldBiome
{
    public BiomeGenGlacier() {
        super("glacier", new PropsBuilder("Glacier").withTemperature(-0.5f).withRainfall(0.2f).withGuiColour(11582425));
        this.terrainSettings.avgHeight(88.0).heightVariation(8.0, 10.0).octaves(0.0, 1.0, 1.0, 3.0, 1.0, 0.0);
        this.field_76752_A = Blocks.field_150432_aD.func_176223_P();
        this.field_76753_B = BOPBlocks.hard_ice.func_176223_P();
        this.avgDirtDepth = 16;
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.canGenerateRivers = false;
        this.hasBiomeEssence = false;
        this.field_76762_K.clear();
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityPolarBear.class, 1, 1, 2));
        this.clearWeights();
        this.addGenerator("tanzanite", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.TANZANITE).create());
    }
}
