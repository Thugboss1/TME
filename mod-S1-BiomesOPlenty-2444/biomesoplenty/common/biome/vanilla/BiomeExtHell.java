// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.vanilla;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.world.generator.GeneratorHive;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.world.biome.BiomeDecorator;
import net.minecraft.init.Blocks;
import net.minecraft.init.Biomes;

public class BiomeExtHell extends ExtendedBiomeWrapper
{
    public BiomeExtHell() {
        super(Biomes.field_76778_j);
        Biomes.field_76778_j.field_76752_A = Blocks.field_150424_aL.func_176223_P();
        Biomes.field_76778_j.field_76753_B = Blocks.field_150424_aL.func_176223_P();
        Biomes.field_76778_j.field_76760_I = new BiomeDecorator();
        Biomes.field_76778_j.field_76760_I.field_76832_z = -999;
        Biomes.field_76778_j.field_76760_I.field_76802_A = -999;
        Biomes.field_76778_j.field_76760_I.field_76803_B = -999;
        Biomes.field_76778_j.field_76760_I.field_76801_G = -999;
        Biomes.field_76778_j.field_76760_I.field_76805_H = -999;
        this.addGenerator("hive", GeneratorStage.PRE, ((BOPGeneratorBase.InnerBuilder<GeneratorHive.Builder, G>)new GeneratorHive.Builder()).amountPerChunk(0.2f).create());
    }
}
