// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import net.minecraft.init.Blocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenGravelBeach extends BOPOverworldBiome
{
    public BiomeGenGravelBeach() {
        super("gravel_beach", new PropsBuilder("Gravel Beach").withGuiColour(9472132).withTemperature(0.6f).withRainfall(0.5f));
        this.terrainSettings.avgHeight(64.0).heightVariation(3.0, 4.0);
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.hasBiomeEssence = false;
        this.field_76762_K.clear();
        this.field_76760_I.field_76804_C = 0;
        this.field_76760_I.field_76799_E = 0;
        this.field_76760_I.field_76800_F = 0;
        this.clearWeights();
        this.field_76752_A = Blocks.field_150351_n.func_176223_P();
        this.field_76753_B = Blocks.field_150351_n.func_176223_P();
    }
}
