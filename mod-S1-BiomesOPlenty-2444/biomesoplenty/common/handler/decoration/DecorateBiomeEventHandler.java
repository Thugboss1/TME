// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler.decoration;

import com.google.common.collect.UnmodifiableIterator;
import biomesoplenty.api.generation.IGenerationManager;
import biomesoplenty.api.biome.IExtendedBiome;
import net.minecraft.world.biome.Biome;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraftforge.event.terraingen.OreGenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.biome.BOPBiomes;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;

public class DecorateBiomeEventHandler
{
    @SubscribeEvent
    public void onPreBiomeDecorate(final DecorateBiomeEvent.Pre event) {
        if (BOPBiomes.excludedDecoratedWorldTypes.contains(event.getWorld().func_175624_G())) {
            return;
        }
        runGeneratorStage(event.getWorld(), event.getRand(), event.getPos(), GeneratorStage.PRE);
    }
    
    @SubscribeEvent
    public void onBiomeDecorate(final DecorateBiomeEvent.Decorate event) {
        if (BOPBiomes.excludedDecoratedWorldTypes.contains(event.getWorld().func_175624_G())) {
            return;
        }
        if (event.getType() != DecorateBiomeEvent.Decorate.EventType.CUSTOM) {
            runGeneratorStage(event.getWorld(), event.getRand(), event.getPos(), GeneratorStage.mapDecorateType(event.getType()));
        }
    }
    
    @SubscribeEvent
    public void onPostBiomeDecorate(final DecorateBiomeEvent.Post event) {
        if (BOPBiomes.excludedDecoratedWorldTypes.contains(event.getWorld().func_175624_G())) {
            return;
        }
        runGeneratorStage(event.getWorld(), event.getRand(), event.getPos(), GeneratorStage.POST);
    }
    
    @SubscribeEvent
    public void onPreGenerateOres(final OreGenEvent.Pre event) {
        if (BOPBiomes.excludedDecoratedWorldTypes.contains(event.getWorld().func_175624_G())) {
            return;
        }
        runGeneratorStage(event.getWorld(), event.getRand(), event.getPos(), GeneratorStage.ORE_PRE);
    }
    
    @SubscribeEvent
    public void onPostGenerateOres(final OreGenEvent.Post event) {
        if (BOPBiomes.excludedDecoratedWorldTypes.contains(event.getWorld().func_175624_G())) {
            return;
        }
        runGeneratorStage(event.getWorld(), event.getRand(), event.getPos(), GeneratorStage.ORE_POST);
    }
    
    private static boolean runGeneratorStage(final World world, final Random random, final BlockPos pos, final GeneratorStage stage) {
        final Biome biome = world.func_180494_b(pos.func_177982_a(16, 0, 16));
        final IExtendedBiome extendedBiome = BOPBiomes.REG_INSTANCE.getExtendedBiome(biome);
        if (extendedBiome != null) {
            final IGenerationManager generationManager = extendedBiome.getGenerationManager();
            for (final IGenerator generator : generationManager.getGeneratorsForStage(stage)) {
                generator.scatter(world, random, pos);
            }
        }
        return true;
    }
}
