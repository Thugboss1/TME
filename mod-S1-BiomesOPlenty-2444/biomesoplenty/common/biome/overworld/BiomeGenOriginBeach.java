// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import net.minecraft.util.math.BlockPos;
import biomesoplenty.api.config.IBOPWorldSettings;
import net.minecraft.init.Blocks;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.monster.EntitySpider;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenOriginBeach extends BOPOverworldBiome
{
    public BiomeGenOriginBeach() {
        super("origin_beach", new PropsBuilder("Origin Beach").withGuiColour(10341485).withTemperature(0.6f).withRainfall(0.6f));
        this.terrainSettings.avgHeight(64.0).heightVariation(1.0, 1.0);
        this.skyColor = 8441086;
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.hasBiomeEssence = false;
        this.canGenerateRivers = false;
        this.field_76755_L.clear();
        this.field_82914_M.clear();
        this.field_76761_J.clear();
        this.field_76762_K.clear();
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntitySpider.class, 100, 4, 4));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityZombie.class, 100, 4, 4));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntitySkeleton.class, 100, 4, 4));
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityCreeper.class, 100, 4, 4));
        this.field_76760_I.field_76832_z = -999;
        this.field_76760_I.field_76804_C = 0;
        this.field_76760_I.field_76799_E = 0;
        this.field_76760_I.field_76800_F = 0;
        this.clearWeights();
        this.field_76752_A = Blocks.field_150354_m.func_176223_P();
        this.field_76753_B = Blocks.field_150354_m.func_176223_P();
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
