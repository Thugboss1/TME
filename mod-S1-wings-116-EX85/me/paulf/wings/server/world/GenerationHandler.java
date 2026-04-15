// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.world;

import me.paulf.wings.server.block.WingsBlocks;
import me.paulf.wings.server.config.WingsOreConfig;
import me.paulf.wings.server.world.feature.FeatureRange;
import me.paulf.wings.server.world.feature.FeatureVein;
import net.minecraft.block.state.IBlockState;
import java.util.function.Supplier;
import me.paulf.wings.server.config.VeinSettings;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wings")
public final class GenerationHandler
{
    private static final WorldGenerator FAIRY_DUST_ORE_GENERATOR;
    private static final WorldGenerator AMETHYST_ORE_GENERATOR;
    
    private GenerationHandler() {
    }
    
    @SubscribeEvent
    public static void onDecorateBiome(final DecorateBiomeEvent.Pre event) {
        final World world = event.getWorld();
        final Random rng = event.getRand();
        final BlockPos pos = event.getChunkPos().func_180331_a(8, 0, 8);
        GenerationHandler.FAIRY_DUST_ORE_GENERATOR.func_180709_b(world, rng, pos);
        GenerationHandler.AMETHYST_ORE_GENERATOR.func_180709_b(world, rng, pos);
    }
    
    private static WorldGenerator newVeinFeature(final VeinSettings settings, final Supplier<IBlockState> block) {
        return new FeatureRange(new FeatureVein(block, settings.getSize()), settings.getCount(), settings.getMinHeight(), settings.getMaxHeight());
    }
    
    static {
        FAIRY_DUST_ORE_GENERATOR = newVeinFeature(WingsOreConfig.FAIRY_DUST, WingsBlocks.FAIRY_DUST_ORE::func_176223_P);
        AMETHYST_ORE_GENERATOR = newVeinFeature(WingsOreConfig.AMETHYST, WingsBlocks.AMETHYST_ORE::func_176223_P);
    }
}
