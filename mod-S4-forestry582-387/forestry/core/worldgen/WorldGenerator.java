// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.worldgen;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.properties.IProperty;
import forestry.core.blocks.EnumResourceType;
import forestry.core.blocks.BlockResourceOre;
import forestry.core.ModuleCore;
import forestry.core.config.Config;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import forestry.modules.ModuleManager;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.common.MinecraftForge;
import javax.annotation.Nullable;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;

public class WorldGenerator implements IWorldGenerator
{
    @Nullable
    private WorldGenMinable apatiteGenerator;
    @Nullable
    private WorldGenMinable copperGenerator;
    @Nullable
    private WorldGenMinable tinGenerator;
    
    public WorldGenerator() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        this.generateWorld(random, chunkX, chunkZ, world);
    }
    
    @SubscribeEvent
    public void populateChunk(final PopulateChunkEvent.Post event) {
        ModuleManager.getInternalHandler().populateChunk(event.getGen(), event.getWorld(), event.getRand(), event.getChunkX(), event.getChunkZ(), event.isHasVillageGenerated());
    }
    
    @SubscribeEvent
    public void decorateBiome(final DecorateBiomeEvent.Post event) {
        ModuleManager.getInternalHandler().decorateBiome(event.getWorld(), event.getRand(), event.getPos());
    }
    
    public void retroGen(final Random random, final int chunkX, final int chunkZ, final World world) {
        this.generateWorld(random, chunkX, chunkZ, world);
        ModuleManager.getInternalHandler().populateChunkRetroGen(world, random, chunkX, chunkZ);
        world.func_72964_e(chunkX, chunkZ).func_76630_e();
    }
    
    private void generateWorld(final Random random, final int chunkX, final int chunkZ, final World world) {
        if (!Config.isValidOreDim(world.field_73011_w.getDimension())) {
            return;
        }
        if (this.apatiteGenerator == null || this.copperGenerator == null || this.tinGenerator == null) {
            final BlockResourceOre resourcesBlock = ModuleCore.getBlocks().resources;
            final IBlockState apatiteBlockState = resourcesBlock.func_176223_P().func_177226_a((IProperty)BlockResourceOre.ORE_RESOURCES, (Comparable)EnumResourceType.APATITE);
            final IBlockState copperBlockState = resourcesBlock.func_176223_P().func_177226_a((IProperty)BlockResourceOre.ORE_RESOURCES, (Comparable)EnumResourceType.COPPER);
            final IBlockState tinBlockState = resourcesBlock.func_176223_P().func_177226_a((IProperty)BlockResourceOre.ORE_RESOURCES, (Comparable)EnumResourceType.TIN);
            this.apatiteGenerator = new WorldGenMinable(apatiteBlockState, 36);
            this.copperGenerator = new WorldGenMinable(copperBlockState, 6);
            this.tinGenerator = new WorldGenMinable(tinBlockState, 6);
        }
        final int x = chunkX << 4;
        final int y = chunkZ << 4;
        if (Config.generateApatiteOre) {
            final int lowest = Math.round(world.func_72940_L() * 0.22f);
            final int range = Math.round(world.func_72940_L() * 0.72f);
            if (random.nextFloat() < 0.8f) {
                final int randPosX = x + random.nextInt(16);
                final int randPosY = random.nextInt(range) + lowest;
                final int randPosZ = y + random.nextInt(16);
                this.apatiteGenerator.func_180709_b(world, random, new BlockPos(randPosX, randPosY, randPosZ));
            }
        }
        if (Config.generateCopperOre) {
            for (int i = 0; i < 20; ++i) {
                final int lowest2 = Math.round(world.func_72940_L() / 8.0f);
                final int range2 = Math.round(world.func_72940_L() * 0.297f);
                final int randPosX2 = x + random.nextInt(16);
                final int randPosY2 = random.nextInt(range2) + lowest2;
                final int randPosZ2 = y + random.nextInt(16);
                this.copperGenerator.func_180709_b(world, random, new BlockPos(randPosX2, randPosY2, randPosZ2));
            }
        }
        if (Config.generateTinOre) {
            for (int i = 0; i < 18; ++i) {
                final int lowest2 = Math.round(world.func_72940_L() / 16.0f);
                final int range2 = Math.round(world.func_72940_L() * 0.297f);
                final int randPosX2 = x + random.nextInt(16);
                final int randPosY2 = random.nextInt(range2) + lowest2;
                final int randPosZ2 = y + random.nextInt(16);
                this.tinGenerator.func_180709_b(world, random, new BlockPos(randPosX2, randPosY2, randPosZ2));
            }
        }
    }
}
