// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.vanilla;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.config.IBOPWorldSettings;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.world.generator.GeneratorCrystals;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.init.Biomes;

public class BiomeExtEnd extends ExtendedBiomeWrapper
{
    public BiomeExtEnd() {
        super(Biomes.field_76779_k);
        final IBlockPosQuery emptyEndstone = BlockQuery.buildAnd().withAltitudeBetween(0, 50).withAirBelow().states(Blocks.field_150377_bs.func_176223_P()).create();
        this.addGenerator("crystals", GeneratorStage.ORE_PRE, ((GeneratorReplacing.InnerBuilder<GeneratorCrystals.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorCrystals.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorCrystals.Builder, G>)new GeneratorCrystals.Builder()).amountPerChunk(12.0f)).placeOn(emptyEndstone)).with(BOPBlocks.crystal.func_176223_P()).create());
        this.addGenerator("amethyst", GeneratorStage.ORE_PRE, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder().replace(Blocks.field_150377_bs.func_176223_P())).amountPerChunk(24.0f)).with(BOPGems.AMETHYST).create());
        this.addGenerator("biome_essence", GeneratorStage.ORE_PRE, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder().replace(Blocks.field_150377_bs.func_176223_P())).amountPerChunk(24.0f)).with(BOPBlocks.biome_block.func_176223_P()).create());
    }
    
    @Override
    public void applySettings(final IBOPWorldSettings settings) {
        this.removeGenerator("glowshrooms");
        this.removeGenerator("miners_delight");
        this.removeGenerator("roots");
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.END_FEATURES)) {
            this.removeGenerator("crystals");
            this.removeGenerator("biome_essence");
        }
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
}
