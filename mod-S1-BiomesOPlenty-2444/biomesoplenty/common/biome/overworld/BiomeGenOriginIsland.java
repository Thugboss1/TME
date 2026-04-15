// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.util.math.BlockPos;
import biomesoplenty.api.config.IBOPWorldSettings;
import net.minecraft.block.BlockFlower;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.world.generator.tree.GeneratorBasicTree;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntitySheep;
import biomesoplenty.api.biome.BOPBiomes;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenOriginIsland extends BOPOverworldBiome
{
    public BiomeGenOriginIsland() {
        super("origin_island", new PropsBuilder("Origin Island").withGuiColour(10341485).withTemperature(0.6f).withRainfall(0.6f));
        this.terrainSettings.avgHeight(64.0).heightVariation(6.0, 25.0).sidewaysNoise(0.0);
        if (BOPBiomes.origin_beach.isPresent()) {
            this.beachBiomeLocation = ((BOPOverworldBiome)BOPBiomes.origin_beach.get()).getResourceLocation();
        }
        this.skyColor = 8441086;
        this.canSpawnInBiome = true;
        this.canGenerateVillages = false;
        this.canGenerateRivers = false;
        this.clearWeights();
        this.field_76755_L.clear();
        this.field_82914_M.clear();
        this.field_76761_J.clear();
        this.field_76762_K.clear();
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntitySheep.class, 12, 4, 4));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityPig.class, 10, 4, 4));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityChicken.class, 10, 4, 4));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityCow.class, 8, 4, 4));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntitySpider.class, 100, 4, 4));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityZombie.class, 100, 4, 4));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntitySkeleton.class, 100, 4, 4));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityCreeper.class, 100, 4, 4));
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.ORIGIN);
        this.addGenerator("trees", GeneratorStage.TREE, ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).amountPerChunk(5.0f)).minHeight(5)).maxHeight(8)).leaves(BOPTrees.ORIGIN).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(0.4f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("rose", 8, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BOPFlowers.ROSE).create());
        flowerGenerator.add("yellow_flower", 10, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.DANDELION).create());
    }
    
    @Override
    public void applySettings(final IBOPWorldSettings settings) {
        this.removeGenerator("roots");
        this.removeGenerator("glowshrooms");
        this.removeGenerator("miners_delight");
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
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(10682207);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(3866368);
    }
}
