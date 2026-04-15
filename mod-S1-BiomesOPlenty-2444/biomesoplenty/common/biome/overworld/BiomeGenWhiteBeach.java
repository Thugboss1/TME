// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenWhiteBeach extends BOPOverworldBiome
{
    public BiomeGenWhiteBeach() {
        super("white_beach", new PropsBuilder("White Beach").withTemperature(1.0f).withRainfall(0.95f).withGuiColour(15987172));
        this.terrainSettings.avgHeight(64.0).heightVariation(1.0, 1.0);
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.hasBiomeEssence = false;
        this.field_76761_J.clear();
        this.field_76762_K.clear();
        this.field_76760_I.field_76832_z = -999;
        this.field_76760_I.field_76804_C = 0;
        this.field_76760_I.field_76799_E = 0;
        this.field_76760_I.field_76800_F = 0;
        this.skyColor = 507391;
        this.fogColor = 11925759;
        this.clearWeights();
        this.field_76752_A = BOPBlocks.white_sand.func_176223_P();
        this.field_76753_B = BOPBlocks.white_sand.func_176223_P();
    }
}
